package com.srwasu.module.shopee.service.activity;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.shopee.dal.dataobject.product.ShopeeProductDO;
import com.srwasu.module.shopee.dal.mysql.activitygoods.ActivityGoodsMapper;
import com.srwasu.module.shopee.dal.mysql.product.ShopeeProductMapper;
import com.srwasu.module.shopee.utils.ShopeeUserUtil;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import com.srwasu.module.shopee.controller.admin.activity.vo.*;
import com.srwasu.module.shopee.dal.dataobject.shopeeactivity.ShopeeActivityDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.shopee.dal.mysql.activity.ShopeeActivityMapper;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;


/**
 * 折扣 Service 实现类
 *
 * @author 管理员账号
 */
@Service("shopeeActivity")
@Validated
public class ShopeeActivityServiceImpl implements ShopeeActivityService {

    @Autowired
    private ShopeeActivityMapper shopeeActivityMapper;

    @Autowired
    private ActivityGoodsMapper activityGoodsMapper;

    @Autowired
    private ShopeeProductMapper productMapper;

    @Autowired
    private ShopeeUserUtil userUtil;

    @Override
    public Long createActivity(ShopeeActivitySaveReqVO createReqVO) {
        // 插入
        ShopeeActivityDO shopeeActivityDO = BeanUtils.toBean(createReqVO, ShopeeActivityDO.class);
        shopeeActivityMapper.insert(shopeeActivityDO);

        // 返回
        return shopeeActivityDO.getId();
    }

    @Override
    public void updateActivity(List<ShopeeActivitySaveReqVO> updateReqVO) {

        // 更新
        if (!ObjectUtils.isEmpty(updateReqVO)){
            List<ShopeeActivityDO> updateList=new ArrayList<>();
            updateReqVO.forEach(f->{
                updateList.add(BeanUtils.toBean(f, ShopeeActivityDO.class));
            });
            shopeeActivityMapper.updateBatch(updateList);
        }
    }

    @Override
    public void deleteActivity(Integer id) {
        // 校验存在

        // 删除
        shopeeActivityMapper.deleteById(id);
    }

    private void validateActivityExists(Long id) {
        if (shopeeActivityMapper.selectById(id) == null) {
           // throw exception(ACTIVITY_NOT_EXISTS);
        }
    }

    @Override
    public ShopeeActivityDO getActivity(Integer ids) {
        ShopeeActivityDO shopeeActivityDO = shopeeActivityMapper.selectById(ids);
        if (!ObjectUtils.isEmpty(shopeeActivityDO)){
            if (!ObjectUtils.isEmpty(shopeeActivityDO.getId())){
                shopeeActivityDO.setGoods(activityGoodsMapper.selectList("activity_id",shopeeActivityDO.getId()));
                this.culStatus(shopeeActivityDO);
            }
        }
        return shopeeActivityDO;
    }

    @Override
    public PageResult<ShopeeActivityDO> getActivityPage(ShopeeActivityPageReqVO reqVO) {
        LambdaQueryWrapperX<ShopeeActivityDO> queryWrapperX = new LambdaQueryWrapperX<ShopeeActivityDO>()
                .eqIfPresent(ShopeeActivityDO::getSId, reqVO.getSId())
                .likeIfPresent(ShopeeActivityDO::getName, reqVO.getName())
                .eqIfPresent(ShopeeActivityDO::getType, reqVO.getType())
                .eqIfPresent(ShopeeActivityDO::getGoodsIds, reqVO.getGoodsIds())
                .eqIfPresent(ShopeeActivityDO::getDiscountType, reqVO.getDiscountType())
                .eqIfPresent(ShopeeActivityDO::getDiscountValue, reqVO.getDiscountValue())
                .eqIfPresent(ShopeeActivityDO::getLimited, reqVO.getLimited())
                .betweenIfPresent(ShopeeActivityDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(ShopeeActivityDO::getPromotion, reqVO.getPromotion())
                .eqIfPresent(ShopeeActivityDO::getPromotionValue, reqVO.getPromotionValue())
                .eqIfPresent(ShopeeActivityDO::getBatchDiscount, reqVO.getBatchDiscount())
                .eqIfPresent(ShopeeActivityDO::getBatchAmountFlag, reqVO.getBatchAmountFlag())
                .eqIfPresent(ShopeeActivityDO::getBatchBuy, reqVO.getBatchBuy())
                .eqIfPresent(ShopeeActivityDO::getBatchAmount, reqVO.getBatchAmount())
                .eqIfPresent(ShopeeActivityDO::getBatchBuyFlag, reqVO.getBatchBuyFlag());
        if (!ObjectUtils.isEmpty(reqVO.getStatus())){
            if (reqVO.getStatus()==1){
                queryWrapperX.lt(ShopeeActivityDO::getBeginTime, LocalDateTime.now());
                queryWrapperX.gt(ShopeeActivityDO::getEndTime, LocalDateTime.now());
            }else if(reqVO.getStatus()==2){
                queryWrapperX.gt(ShopeeActivityDO::getBeginTime, LocalDateTime.now());
            }else if(reqVO.getStatus()==3){
                queryWrapperX.lt(ShopeeActivityDO::getEndTime, LocalDateTime.now());
            }
        }
        if (!ObjectUtils.isEmpty(reqVO.getBeginTime())){
            queryWrapperX.ge(ShopeeActivityDO::getBeginTime, reqVO.getBeginTime());
        }
        if (!ObjectUtils.isEmpty(reqVO.getEndTime())){
            queryWrapperX.le(ShopeeActivityDO::getEndTime, reqVO.getEndTime());
        }
        if (!ObjectUtils.isEmpty(reqVO.getProductName()) || !ObjectUtils.isEmpty(reqVO.getProductCode()) ){
            QueryWrapper<ShopeeProductDO> productDOQueryWrapper = new QueryWrapper<>();
            productDOQueryWrapper.eq("deleted",0);
            if (!ObjectUtils.isEmpty(reqVO.getProductName())){
                productDOQueryWrapper.eq("product_name",reqVO.getProductName());
            }
            if (!ObjectUtils.isEmpty(reqVO.getProductCode())){
                productDOQueryWrapper.eq("id",reqVO.getProductCode());
            }
            List<ShopeeProductDO> productDOS = productMapper.selectList(productDOQueryWrapper);
            if (!ObjectUtils.isEmpty(productDOS)){
                queryWrapperX.apply("FIND_IN_SET({0}, goods_ids)", productDOS.stream().map(ShopeeProductDO::getId).collect(Collectors.toList()));
            }
        }

        queryWrapperX.orderByDesc(ShopeeActivityDO::getCreateTime);
        PageParam param=new PageParam();
        param.setPageSize(reqVO.getPageSize());
        param.setPageNo(reqVO.getPageNo());
        PageResult<ShopeeActivityDO> shopeeCouponDOPageResult = shopeeActivityMapper.selectPage(param,queryWrapperX);
        if (!ObjectUtils.isEmpty(shopeeCouponDOPageResult)){
            List<ShopeeActivityDO> list = shopeeCouponDOPageResult.getList();
            if (!ObjectUtils.isEmpty(list)){
                list.forEach(f->{
                    f.setGoods(activityGoodsMapper.selectList("activity_id",f.getId()));
                    this.culStatus(f);
                });
                shopeeCouponDOPageResult.setList(list);
            }
        }
        return shopeeCouponDOPageResult;
    }

    @Override
    public ShopeeActivityDO getShopeeActivity(int i,long sid) {
        List<ShopeeActivityDO> list = shopeeActivityMapper.selectList(new QueryWrapper<ShopeeActivityDO>().eq("s_id", sid)
                .eq("type",i).eq("deleted",0).orderByDesc("create_time").last(" limit 1 "));
        if (!ObjectUtils.isEmpty(list)){
            list.forEach(f->{
                f.setGoods(activityGoodsMapper.selectList("activity_id",f.getId()));
                this.culStatus(f);
            });
            return list.get(0);
        }
        return null;
    }

    private void culStatus(ShopeeActivityDO f) {
        if (!ObjectUtils.isEmpty(f.getBeginTime()) && !ObjectUtils.isEmpty(f.getEndTime())){
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            if (LocalDateTime.now().isBefore(LocalDateTime.parse(f.getBeginTime(),formatter))){
                f.setStatus(2);
            }
            if (LocalDateTime.now().isAfter(LocalDateTime.parse(f.getEndTime(),formatter))){
                f.setStatus(3);
            }else if(LocalDateTime.now().isAfter(LocalDateTime.parse(f.getBeginTime(),formatter)) &&
                    LocalDateTime.now().isBefore(LocalDateTime.parse(f.getEndTime(),formatter))){
                f.setStatus(1);
            }
        }
    }
}