package com.srwasu.module.aliexpress.service.coupon.impl;

import com.srwasu.module.aliexpress.service.coupon.CouponUserRefService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import com.srwasu.module.aliexpress.controller.admin.coupon.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.coupon.CouponUserRefDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.aliexpress.dal.mysql.coupon.CouponUserRefMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.aliexpress.enums.ErrorCodeConstants.*;

/**
 * 速卖通-优惠券-定向用户关联 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class CouponUserRefServiceImpl implements CouponUserRefService {

    @Resource
    private CouponUserRefMapper couponUserRefMapper;

    @Override
    public Long createCouponUserRef(CouponUserRefSaveReqVO createReqVO) {
        // 插入
        CouponUserRefDO couponUserRef = BeanUtils.toBean(createReqVO, CouponUserRefDO.class);
        couponUserRefMapper.insert(couponUserRef);
        // 返回
        return couponUserRef.getId();
    }

    @Override
    public void updateCouponUserRef(CouponUserRefSaveReqVO updateReqVO) {
        // 校验存在
        validateCouponUserRefExists(updateReqVO.getId());
        // 更新
        CouponUserRefDO updateObj = BeanUtils.toBean(updateReqVO, CouponUserRefDO.class);
        couponUserRefMapper.updateById(updateObj);
    }

    @Override
    public void deleteCouponUserRef(Long id) {
        // 校验存在
        validateCouponUserRefExists(id);
        // 删除
        couponUserRefMapper.deleteById(id);
    }

    private void validateCouponUserRefExists(Long id) {
        if (couponUserRefMapper.selectById(id) == null) {
            throw exception(COUPON_USER_REF_NOT_EXISTS);
        }
    }

    @Override
    public CouponUserRefDO getCouponUserRef(Long id) {
        return couponUserRefMapper.selectById(id);
    }

    @Override
    public PageResult<CouponUserRefDO> getCouponUserRefPage(CouponUserRefPageReqVO pageReqVO) {
        return couponUserRefMapper.selectPage(pageReqVO);
    }

}