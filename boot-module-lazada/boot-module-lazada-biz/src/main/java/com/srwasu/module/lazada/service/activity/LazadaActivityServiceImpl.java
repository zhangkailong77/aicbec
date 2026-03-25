package com.srwasu.module.lazada.service.activity;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.lazada.dal.dataobject.product.LazadaProductDO;
import com.srwasu.module.lazada.dal.mysql.activitygoods.LazadaActivityGoodsMapper;
import com.srwasu.module.lazada.dal.mysql.product.LazadaProductMapper;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import com.srwasu.module.lazada.controller.admin.activity.vo.*;
import com.srwasu.module.lazada.dal.dataobject.activity.LazadaActivityDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.lazada.dal.mysql.activity.LazadaActivityMapper;

import javax.annotation.Resource;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;


/**
 * lazada折扣 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class LazadaActivityServiceImpl implements LazadaActivityService {

    @Resource
    private LazadaActivityMapper lazadaActivityMapper;

    @Autowired
    private LazadaActivityGoodsMapper goodsMapper;

    @Autowired
    private LazadaProductMapper productMapper;
    @Override
    public Long createActivity(ActivitySaveReqVO createReqVO) {
        // 插入
        LazadaActivityDO activity = BeanUtils.toBean(createReqVO, LazadaActivityDO.class);
        lazadaActivityMapper.insert(activity);
        // 返回
        return activity.getId();
    }

    @Override
    public void updateActivity(ActivitySaveReqVO updateReqVO) {
        // 校验存在

        // 更新
        LazadaActivityDO updateObj = BeanUtils.toBean(updateReqVO, LazadaActivityDO.class);
        lazadaActivityMapper.updateById(updateObj);
    }

    @Override
    public void deleteActivity(Long id) {
        // 校验存在

        // 删除
        lazadaActivityMapper.deleteById(id);
    }



    @Override
    public LazadaActivityDO getActivity(Long id) {
        LazadaActivityDO shopeeActivityDO = lazadaActivityMapper.selectById(id);
        if (!ObjectUtils.isEmpty(shopeeActivityDO)){
            if (!ObjectUtils.isEmpty(shopeeActivityDO.getId())){
                shopeeActivityDO.setGoods(goodsMapper.selectList("activity_id",shopeeActivityDO.getId()));
                this.culStatus(shopeeActivityDO);
            }
        }
        return shopeeActivityDO;
    }
    private void culStatus(LazadaActivityDO f) {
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
    @Override
    public PageResult<LazadaActivityDO> getActivityPage(ActivityPageReqVO reqVO) {
        LambdaQueryWrapperX<LazadaActivityDO> queryWrapperX = new LambdaQueryWrapperX<LazadaActivityDO>()
                .eqIfPresent(LazadaActivityDO::getSId, reqVO.getSId())
                .likeIfPresent(LazadaActivityDO::getName, reqVO.getName())
                .eqIfPresent(LazadaActivityDO::getType, reqVO.getType())
                .eqIfPresent(LazadaActivityDO::getGoodsIds, reqVO.getGoodsIds())
                .eqIfPresent(LazadaActivityDO::getDiscountType, reqVO.getDiscountType())
                .eqIfPresent(LazadaActivityDO::getDiscountValue, reqVO.getDiscountValue())
                .eqIfPresent(LazadaActivityDO::getLimited, reqVO.getLimited())
                .betweenIfPresent(LazadaActivityDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(LazadaActivityDO::getPromotion, reqVO.getPromotion())
                .eqIfPresent(LazadaActivityDO::getPromotionValue, reqVO.getPromotionValue())
                .eqIfPresent(LazadaActivityDO::getBatchDiscount, reqVO.getBatchDiscount())
                .eqIfPresent(LazadaActivityDO::getBatchAmountFlag, reqVO.getBatchAmountFlag())
                .eqIfPresent(LazadaActivityDO::getBatchBuy, reqVO.getBatchBuy())
                .eqIfPresent(LazadaActivityDO::getBatchAmount, reqVO.getBatchAmount())
                .eqIfPresent(LazadaActivityDO::getBatchBuyFlag, reqVO.getBatchBuyFlag());
        if (!ObjectUtils.isEmpty(reqVO.getStatus())){
            if (reqVO.getStatus()==1){
                queryWrapperX.lt(LazadaActivityDO::getBeginTime, LocalDateTime.now());
                queryWrapperX.gt(LazadaActivityDO::getEndTime, LocalDateTime.now());
            }else if(reqVO.getStatus()==2){
                queryWrapperX.gt(LazadaActivityDO::getBeginTime, LocalDateTime.now());
            }else if(reqVO.getStatus()==3){
                queryWrapperX.lt(LazadaActivityDO::getEndTime, LocalDateTime.now());
            }
        }
        if (!ObjectUtils.isEmpty(reqVO.getBeginTime())){
            queryWrapperX.ge(LazadaActivityDO::getBeginTime, reqVO.getBeginTime());
        }
        if (!ObjectUtils.isEmpty(reqVO.getEndTime())){
            queryWrapperX.le(LazadaActivityDO::getEndTime, reqVO.getEndTime());
        }
        if (!ObjectUtils.isEmpty(reqVO.getProductName()) || !ObjectUtils.isEmpty(reqVO.getProductCode()) ){
            QueryWrapper<LazadaProductDO> productDOQueryWrapper = new QueryWrapper<>();
            productDOQueryWrapper.eq("deleted",0);
            if (!ObjectUtils.isEmpty(reqVO.getProductName())){
                productDOQueryWrapper.eq("product_name",reqVO.getProductName());
            }
            if (!ObjectUtils.isEmpty(reqVO.getProductCode())){
                productDOQueryWrapper.eq("id",reqVO.getProductCode());
            }
            List<LazadaProductDO> productDOS = productMapper.selectList(productDOQueryWrapper);
            if (!ObjectUtils.isEmpty(productDOS)){
                queryWrapperX.apply("FIND_IN_SET({0}, goods_ids)", productDOS.stream().map(LazadaProductDO::getId).collect(Collectors.toList()));
            }
        }

        queryWrapperX.orderByDesc(LazadaActivityDO::getCreateTime);
        PageParam param=new PageParam();
        param.setPageSize(reqVO.getPageSize());
        param.setPageNo(reqVO.getPageNo());
        PageResult<LazadaActivityDO> shopeeCouponDOPageResult = lazadaActivityMapper.selectPage(param,queryWrapperX);
        if (!ObjectUtils.isEmpty(shopeeCouponDOPageResult)){
            List<LazadaActivityDO> list = shopeeCouponDOPageResult.getList();
            if (!ObjectUtils.isEmpty(list)){
                list.forEach(f->{
                    f.setGoods(goodsMapper.selectList("activity_id",f.getId()));
                    this.culStatus(f);
                });
                shopeeCouponDOPageResult.setList(list);
            }
        }
        return shopeeCouponDOPageResult;
    }

}