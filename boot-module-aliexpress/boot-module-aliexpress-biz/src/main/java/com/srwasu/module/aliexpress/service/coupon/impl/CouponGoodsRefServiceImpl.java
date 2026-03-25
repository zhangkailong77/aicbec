package com.srwasu.module.aliexpress.service.coupon.impl;

import com.srwasu.module.aliexpress.service.coupon.CouponGoodsRefService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import com.srwasu.module.aliexpress.controller.admin.coupon.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.coupon.CouponGoodsRefDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.aliexpress.dal.mysql.coupon.CouponGoodsRefMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.aliexpress.enums.ErrorCodeConstants.*;

/**
 * 速卖通-优惠券-商品关联 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class CouponGoodsRefServiceImpl implements CouponGoodsRefService {

    @Resource
    private CouponGoodsRefMapper couponGoodsRefMapper;

    @Override
    public Long createCouponGoodsRef(CouponGoodsRefSaveReqVO createReqVO) {
        // 插入
        CouponGoodsRefDO couponGoodsRef = BeanUtils.toBean(createReqVO, CouponGoodsRefDO.class);
        couponGoodsRefMapper.insert(couponGoodsRef);
        // 返回
        return couponGoodsRef.getId();
    }

    @Override
    public void updateCouponGoodsRef(CouponGoodsRefSaveReqVO updateReqVO) {
        // 校验存在
        validateCouponGoodsRefExists(updateReqVO.getId());
        // 更新
        CouponGoodsRefDO updateObj = BeanUtils.toBean(updateReqVO, CouponGoodsRefDO.class);
        couponGoodsRefMapper.updateById(updateObj);
    }

    @Override
    public void deleteCouponGoodsRef(Long id) {
        // 校验存在
        validateCouponGoodsRefExists(id);
        // 删除
        couponGoodsRefMapper.deleteById(id);
    }

    private void validateCouponGoodsRefExists(Long id) {
        if (couponGoodsRefMapper.selectById(id) == null) {
            throw exception(COUPON_GOODS_REF_NOT_EXISTS);
        }
    }

    @Override
    public CouponGoodsRefDO getCouponGoodsRef(Long id) {
        return couponGoodsRefMapper.selectById(id);
    }

    @Override
    public PageResult<CouponGoodsRefDO> getCouponGoodsRefPage(CouponGoodsRefPageReqVO pageReqVO) {
        return couponGoodsRefMapper.selectPage(pageReqVO);
    }

}