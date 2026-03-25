package com.srwasu.module.lazada.service.coupon;

import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.lazada.dal.dataobject.activity.LazadaActivityDO;
import com.srwasu.module.lazada.dal.mysql.activitygoods.LazadaActivityGoodsMapper;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import com.srwasu.module.lazada.controller.admin.coupon.vo.*;
import com.srwasu.module.lazada.dal.dataobject.coupon.LazadaCouponDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.lazada.dal.mysql.coupon.LazadaCouponMapper;

import javax.annotation.Resource;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;


/**
 * lazada优惠券 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class LazadaCouponServiceImpl implements LazadaCouponService {

    @Resource
    private LazadaCouponMapper lazadaCouponMapper;

    @Autowired
    private LazadaActivityGoodsMapper goodsMapper;

    @Override
    public Long createCoupon(CouponSaveReqVO createReqVO) {
        // 插入
        LazadaCouponDO coupon = BeanUtils.toBean(createReqVO, LazadaCouponDO.class);
        lazadaCouponMapper.insert(coupon);
        // 返回
        return coupon.getId();
    }

    @Override
    public void updateCoupon(CouponSaveReqVO updateReqVO) {
        // 校验存在

        // 更新
        LazadaCouponDO updateObj = BeanUtils.toBean(updateReqVO, LazadaCouponDO.class);
        lazadaCouponMapper.updateById(updateObj);
    }

    @Override
    public void deleteCoupon(Long id) {
        // 校验存在

        // 删除
        lazadaCouponMapper.deleteById(id);
    }



    @Override
    public LazadaCouponDO getCoupon(Long id) {
        LazadaCouponDO shopeeCouponDO = lazadaCouponMapper.selectById(id);
        if (!ObjectUtils.isEmpty(shopeeCouponDO)){
            shopeeCouponDO.setGoods(goodsMapper.selectList("activity_id",shopeeCouponDO.getId()));
            this.culStatus(shopeeCouponDO);
        }
        return  shopeeCouponDO;

    }

    @Override
    public PageResult<LazadaCouponDO> getCouponPage(CouponPageReqVO reqVO) {
        LambdaQueryWrapperX<LazadaCouponDO> queryWrapperX = new LambdaQueryWrapperX<LazadaCouponDO>()
                .eqIfPresent(LazadaCouponDO::getSId, reqVO.getSId())
                .eqIfPresent(LazadaCouponDO::getType, reqVO.getType())
                .likeIfPresent(LazadaCouponDO::getName, reqVO.getName())
                .eqIfPresent(LazadaCouponDO::getCode, reqVO.getCode())
                .geIfPresent(LazadaCouponDO::getUseBeginTime, reqVO.getUseBeginTime())
                .leIfPresent(LazadaCouponDO::getUseEndTime, reqVO.getUseEndTime())
                .eqIfPresent(LazadaCouponDO::getRewardType, reqVO.getRewardType())
                .eqIfPresent(LazadaCouponDO::getReward, reqVO.getReward())
                .eqIfPresent(LazadaCouponDO::getRewardMoney, reqVO.getRewardMoney())
                .eqIfPresent(LazadaCouponDO::getLimitMax, reqVO.getLimitMax())
                .eqIfPresent(LazadaCouponDO::getLimitMin, reqVO.getLimitMin())
                .eqIfPresent(LazadaCouponDO::getCount, reqVO.getCount())
                .eqIfPresent(LazadaCouponDO::getQuota, reqVO.getQuota())
                .eqIfPresent(LazadaCouponDO::getShowType, reqVO.getShowType())
                .eqIfPresent(LazadaCouponDO::getCouponGoodsIds, reqVO.getCouponGoodsIds())
                .eqIfPresent(LazadaCouponDO::getShopParam, reqVO.getShopParam())
                .eqIfPresent(LazadaCouponDO::getEarlyFlag, reqVO.getEarlyFlag())
                .betweenIfPresent(LazadaCouponDO::getEarlyTime, reqVO.getEarlyTime())
                .orderByDesc(LazadaCouponDO::getCreateTime);
        if (!ObjectUtils.isEmpty(reqVO.getStatus())){
            if (reqVO.getStatus()==1){
                queryWrapperX.lt(LazadaCouponDO::getUseBeginTime, LocalDateTime.now());
                queryWrapperX.gt(LazadaCouponDO::getUseEndTime, LocalDateTime.now());
            }else if(reqVO.getStatus()==2){
                queryWrapperX.gt(LazadaCouponDO::getUseBeginTime, LocalDateTime.now());
            }else if(reqVO.getStatus()==3){
                queryWrapperX.lt(LazadaCouponDO::getUseEndTime, LocalDateTime.now());
            }
        }
        PageParam param=new PageParam();
        param.setPageSize(reqVO.getPageSize());
        param.setPageNo(reqVO.getPageNo());
        PageResult<LazadaCouponDO> shopeeCouponDOPageResult = lazadaCouponMapper.selectPage(param,queryWrapperX);
        if (!ObjectUtils.isEmpty(shopeeCouponDOPageResult)){
            List<LazadaCouponDO> list = shopeeCouponDOPageResult.getList();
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
    private void culStatus(LazadaCouponDO f) {
        if (f.getUseBeginTime() != null && f.getUseEndTime() != null) {
            LocalDateTime now = LocalDateTime.now();
            if (now.isBefore(f.getUseBeginTime())) {
                f.setStatus(2); // 未开始
            } else if (now.isAfter(f.getUseEndTime())) {
                f.setStatus(3); // 已结束
            } else if (now.isAfter(f.getUseBeginTime()) && now.isBefore(f.getUseEndTime())) {
                f.setStatus(1); // 进行中
            }
        }
    }
}