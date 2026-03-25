package com.srwasu.module.shopee.service.coupon;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.shopee.dal.dataobject.activitygoods.ActivityGoodsDO;
import com.srwasu.module.shopee.dal.dataobject.product.ShopeeProductDO;
import com.srwasu.module.shopee.dal.mysql.activitygoods.ActivityGoodsMapper;
import com.srwasu.module.shopee.dal.mysql.product.ShopeeProductMapper;
import com.srwasu.module.shopee.utils.ShopeeUserUtil;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import com.srwasu.module.shopee.controller.admin.coupon.vo.*;
import com.srwasu.module.shopee.dal.dataobject.coupon.ShopeeCouponDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.shopee.dal.mysql.coupon.ShopeeCouponMapper;

import javax.annotation.Resource;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;


/**
 * 优惠券 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class ShopeeCouponServiceImpl implements ShopeeCouponService {

    @Autowired
    private ShopeeCouponMapper shopeeCouponMapper;
    @Autowired
    private ActivityGoodsMapper activityGoodsMapper;
    @Autowired
    private ShopeeProductMapper productMapper;
    @Autowired
    private ShopeeUserUtil util;

    @Override
    public Long createCoupon(CouponSaveReqVO createReqVO) {
        // 插入
        ShopeeCouponDO coupon = BeanUtils.toBean(createReqVO, ShopeeCouponDO.class);
        shopeeCouponMapper.insert(coupon);
        //选择商品则插入关联数据
//        if (!ObjectUtils.isEmpty(coupon.getCouponGoodsIds())){
//            String[] goodsIds = coupon.getCouponGoodsIds().split(",");
//            List<ShopeeProductDO> shopeeProductDOS = productMapper.selectBatchIds(Arrays.asList(goodsIds));
//            if (!ObjectUtils.isEmpty(shopeeProductDOS)){
//                List<ActivityGoodsDO> goodsDOList=new ArrayList<>();
//                shopeeProductDOS.forEach(f->{
//                    ActivityGoodsDO goodsDO=new ActivityGoodsDO();
//                    goodsDO.setActivityId(coupon.getId());
//                    goodsDO.setActualPrice(f.getPrice().toString());
//                    goodsDO.setAmount(f.getCommodityNum().toString());
//                    goodsDO.setImg(f.getProductImg());
//                    goodsDOList.add(goodsDO);
//                });
//                activityGoodsMapper.insertBatch(goodsDOList);
//            }
//        }
        // 返回
        return coupon.getId();
    }

    @Override
    public void updateCoupon(CouponSaveReqVO updateReqVO) {
        // 校验存在
        validateCouponExists(updateReqVO.getId());
        // 更新
        ShopeeCouponDO updateObj = BeanUtils.toBean(updateReqVO, ShopeeCouponDO.class);
        shopeeCouponMapper.updateById(updateObj);
    }

    @Override
    public void deleteCoupon(Long id) {
        // 校验存在
        validateCouponExists(id);
        // 删除
        shopeeCouponMapper.deleteById(id);
    }

    private void validateCouponExists(Long id) {
        if (shopeeCouponMapper.selectById(id) == null) {
            //throw exception(COUPON_NOT_EXISTS);
        }
    }

    @Override
    public ShopeeCouponDO getCoupon(Long id) {
        ShopeeCouponDO shopeeCouponDO = shopeeCouponMapper.selectById(id);
        if (!ObjectUtils.isEmpty(shopeeCouponDO)){
            shopeeCouponDO.setGoods(activityGoodsMapper.selectList("activity_id",shopeeCouponDO.getId()));
            this.culStatus(shopeeCouponDO);
        }
        return  shopeeCouponDO;
    }

    @Override
    public PageResult<ShopeeCouponDO> getCouponPage(CouponPageReqVO reqVO) {
        LambdaQueryWrapperX<ShopeeCouponDO> queryWrapperX = new LambdaQueryWrapperX<ShopeeCouponDO>()
                .eqIfPresent(ShopeeCouponDO::getSId, reqVO.getSId())
                .eqIfPresent(ShopeeCouponDO::getType, reqVO.getType())
                .likeIfPresent(ShopeeCouponDO::getName, reqVO.getName())
                .eqIfPresent(ShopeeCouponDO::getCode, reqVO.getCode())
                .geIfPresent(ShopeeCouponDO::getUseBeginTime, reqVO.getUseBeginTime())
                .leIfPresent(ShopeeCouponDO::getUseEndTime, reqVO.getUseEndTime())
                .eqIfPresent(ShopeeCouponDO::getRewardType, reqVO.getRewardType())
                .eqIfPresent(ShopeeCouponDO::getReward, reqVO.getReward())
                .eqIfPresent(ShopeeCouponDO::getRewardMoney, reqVO.getRewardMoney())
                .eqIfPresent(ShopeeCouponDO::getLimitMax, reqVO.getLimitMax())
                .eqIfPresent(ShopeeCouponDO::getLimitMin, reqVO.getLimitMin())
                .eqIfPresent(ShopeeCouponDO::getCount, reqVO.getCount())
                .eqIfPresent(ShopeeCouponDO::getQuota, reqVO.getQuota())
                .eqIfPresent(ShopeeCouponDO::getShowType, reqVO.getShowType())
                .eqIfPresent(ShopeeCouponDO::getCouponGoodsIds, reqVO.getCouponGoodsIds())
                .eqIfPresent(ShopeeCouponDO::getShopParam, reqVO.getShopParam())
                .eqIfPresent(ShopeeCouponDO::getEarlyFlag, reqVO.getEarlyFlag())
                .betweenIfPresent(ShopeeCouponDO::getEarlyTime, reqVO.getEarlyTime())
                .orderByDesc(ShopeeCouponDO::getCreateTime);
        if (!ObjectUtils.isEmpty(reqVO.getStatus())){
            if (reqVO.getStatus()==1){
                queryWrapperX.lt(ShopeeCouponDO::getUseBeginTime, LocalDateTime.now());
                queryWrapperX.gt(ShopeeCouponDO::getUseEndTime, LocalDateTime.now());
            }else if(reqVO.getStatus()==2){
                queryWrapperX.gt(ShopeeCouponDO::getUseBeginTime, LocalDateTime.now());
            }else if(reqVO.getStatus()==3){
                queryWrapperX.lt(ShopeeCouponDO::getUseEndTime, LocalDateTime.now());
            }
        }
        PageParam param=new PageParam();
        param.setPageSize(reqVO.getPageSize());
        param.setPageNo(reqVO.getPageNo());
        PageResult<ShopeeCouponDO> shopeeCouponDOPageResult = shopeeCouponMapper.selectPage(param,queryWrapperX);
        if (!ObjectUtils.isEmpty(shopeeCouponDOPageResult)){
            List<ShopeeCouponDO> list = shopeeCouponDOPageResult.getList();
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
    public List<ShopeeCouponDO> getShopeeCoupon() {
        List<ShopeeCouponDO> list = shopeeCouponMapper.selectList(new QueryWrapper<ShopeeCouponDO>().eq("s_id", util.getSid()).eq("deleted", 0));
        if (!ObjectUtils.isEmpty(list)){
            if (!ObjectUtils.isEmpty(list)){
                list.forEach(f->{
                    f.setGoods(activityGoodsMapper.selectList("activity_id",f.getId()));
                    this.culStatus(f);
                });
            }
        }
        return list;
    }

    @Override
    public ShopeeCouponDO getShopeeCouponByType(int i,long sid) {
        List<ShopeeCouponDO> list = shopeeCouponMapper.selectList(new QueryWrapper<ShopeeCouponDO>().eq("s_id", sid).eq("deleted", 0).eq("type",i).orderByDesc("create_time").last(" limit 1"));
        if (!ObjectUtils.isEmpty(list)){
            if (!ObjectUtils.isEmpty(list)){
                list.forEach(f->{
                    f.setGoods(activityGoodsMapper.selectList("activity_id",f.getId()));
                    this.culStatus(f);
                });
            }
            return list.get(0);
        }

        return null;
    }

    private void culStatus(ShopeeCouponDO f) {
        if (!ObjectUtils.isEmpty(f.getUseBeginTime()) && !ObjectUtils.isEmpty(f.getUseEndTime())){
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            if (LocalDateTime.now().isBefore(LocalDateTime.parse(f.getUseBeginTime(),formatter))){
                f.setStatus(2);
            }
            if (LocalDateTime.now().isAfter(LocalDateTime.parse(f.getUseEndTime(),formatter))){
                f.setStatus(3);
            }else if(LocalDateTime.now().isAfter(LocalDateTime.parse(f.getUseBeginTime(),formatter)) &&
                    LocalDateTime.now().isBefore(LocalDateTime.parse(f.getUseEndTime(),formatter))){
                f.setStatus(1);
            }
        }
    }

}