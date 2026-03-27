package com.srwasu.module.lazada.service.othercoupon;

import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.lazada.controller.admin.othercoupon.vo.OtherCouponSaveReqVO;
import com.srwasu.module.lazada.dal.dataobject.activity.LazadaActivityDO;
import com.srwasu.module.lazada.dal.dataobject.otherCoupon.LazadaOtherCouponDO;
import com.srwasu.module.lazada.dal.mysql.activitygoods.LazadaActivityGoodsMapper;
import com.srwasu.module.lazada.dal.mysql.other.LazadaOtherCouponMapper;
import com.srwasu.module.lazada.service.othercoupon.LazadaOtherCouponService;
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
public class LazadaOtherCouponServiceImpl implements LazadaOtherCouponService {

    @Resource
    private LazadaOtherCouponMapper lazadaOtherCouponMapper;

    @Autowired
    private LazadaActivityGoodsMapper goodsMapper;


    @Override
    public Long createCoupon(OtherCouponSaveReqVO createReqVO) {
        LazadaOtherCouponDO coupon = BeanUtils.toBean(createReqVO, LazadaOtherCouponDO.class);
        lazadaOtherCouponMapper.insert(coupon);
        // 返回
        return coupon.getId();
    }
}
