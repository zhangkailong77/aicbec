package com.srwasu.module.amazon.service.coupons;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.amazon.controller.admin.coupons.vo.CouponsPageReqVO;
import com.srwasu.module.amazon.controller.admin.coupons.vo.CouponsRespVO;
import com.srwasu.module.amazon.controller.admin.coupons.vo.CouponsSaveReqVO;
import com.srwasu.module.amazon.controller.admin.goodscoupons.vo.GoodsCouponsRespVO;
import com.srwasu.module.amazon.dal.dataobject.coupons.CouponsDO;
import com.srwasu.module.amazon.dal.dataobject.goodscoupons.GoodsCouponsDO;
import com.srwasu.module.amazon.dal.mysql.coupons.CouponsMapper;
import com.srwasu.module.amazon.dal.mysql.goodscoupons.GoodsCouponsMapper;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.stream.Collectors;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.amazon.enums.ErrorCodeConstants.COUPONS_NOT_EXISTS;

/**
 * 优惠券 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class CouponsServiceImpl implements CouponsService {

    @Resource
    private CouponsMapper couponsMapper;
    @Resource
    private GoodsCouponsMapper goodsCouponsMapper;

    public static final String COUPON_ACTIVITY_NAME = "圣诞耳机优惠券活动";
    public static final String GOODS_TITLE = "YANZ SHOKZ OpenRun Pro S810 Bone Conduction Open-Ear Bluetooth Headphones";
    public static final BigDecimal DISCOUNT_VALUE = new BigDecimal("15");
    public static final BigDecimal BUDGET_VALUE = new BigDecimal("1000");
    public static final int DISCOUNT_CONDITION_VALUE = 0;
    public static final String START_DATE = "2024-12-25 00:00:00";
    public static final String END_DATE = "2024-12-25 23:59:59";
    public static final int COUPON_GROUP_VALUE = 1;
    @Override
    public Integer getCS(Integer sellerId, LocalDateTime startTime, LocalDateTime endTime) {
        int s = 0;
        CouponsDO couponsDO = couponsMapper.selectOne(new LambdaQueryWrapperX<CouponsDO>()
                .eq(CouponsDO::getSellerId, sellerId) .between(CouponsDO::getCreateTime, startTime, endTime)
                .orderByDesc(CouponsDO::getCreateTime) .last("LIMIT 1"));

        if (couponsDO != null) {
            if (!ObjectUtils.isEmpty(couponsDO.getName()) && COUPON_ACTIVITY_NAME.equals(couponsDO.getName())) {
                s++;
            }

            //添加商品
            GoodsCouponsDO goodsCouponsDO = goodsCouponsMapper.selectOne(new LambdaQueryWrapperX<GoodsCouponsDO>()
                    .eq(GoodsCouponsDO::getRefCouponId, couponsDO.getId())
                    .eq(GoodsCouponsDO::getGoodsTitle, GOODS_TITLE)
                    .last("LIMIT 1"));

            if (goodsCouponsDO != null) {
                s++;
            }


            if ((couponsDO.getPercentDiscount()!=null && couponsDO.getPercentDiscount().compareTo(DISCOUNT_VALUE) == 0 ) ||(couponsDO.getCashDiscount()!=null && couponsDO.getCashDiscount().compareTo(DISCOUNT_VALUE) == 0)) {
                s++;
            }

            if ( couponsDO.getBudget()!=null && couponsDO.getBudget().compareTo(BUDGET_VALUE) == 0 ) {
                s++;
            }

            if (couponsDO.getDiscountCondition()!=null && couponsDO.getDiscountCondition() == DISCOUNT_CONDITION_VALUE) {
                s++;
            }

            if (couponsDO.getStartTime() != null && couponsDO.getEndTime() != null) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                String formattedDate = couponsDO.getStartTime().format(formatter);
                String end = couponsDO.getEndTime().format(formatter);
                if (!ObjectUtils.isEmpty(formattedDate) && !ObjectUtils.isEmpty(end) && formattedDate.equals(START_DATE) && end.equals(END_DATE)) {
                    s++;
                }
            }

            if (couponsDO.getCouponGroup()!=null && couponsDO.getCouponGroup() == COUPON_GROUP_VALUE) {
                s++;
            }
        }

        return s;
    }

    @Override
    public CouponsRespVO createCoupons(CouponsSaveReqVO createReqVO) {
        // 插入
        CouponsDO coupons = BeanUtils.toBean(createReqVO, CouponsDO.class);

        couponsMapper.insert(coupons);
        Integer id = coupons.getId();
        if (id!=0){
            goodsCouponsMapper.insertBatch(createReqVO.getGoodsList().stream()
                    .peek(goodsAdvertisesDO -> goodsAdvertisesDO.setRefCouponId(id))
                    .collect(Collectors.toList()));
        }
        // 返回
        return getCoupons(id);
    }

    @Override
    public void updateCoupons(CouponsSaveReqVO updateReqVO) {
        // 校验存在
        validateCouponsExists(updateReqVO.getId());
        // 更新
        CouponsDO updateObj = BeanUtils.toBean(updateReqVO, CouponsDO.class);
        couponsMapper.updateById(updateObj);
    }

    @Override
    public void deleteCoupons(Integer id) {
        // 校验存在
        validateCouponsExists(id);
        // 删除
        couponsMapper.deleteById(id);
        goodsCouponsMapper.delete(new LambdaQueryWrapperX<GoodsCouponsDO>().eq(GoodsCouponsDO::getRefCouponId,id));
    }
    @Override
    public void deleteIds(Integer[] ids) {
        for (Integer id:ids){
            // 校验存在
            validateCouponsExists(id);
            // 删除
            couponsMapper.deleteById(id);
            goodsCouponsMapper.delete(new LambdaQueryWrapperX<GoodsCouponsDO>().eq(GoodsCouponsDO::getRefCouponId,id));
        }
    }

    private void validateCouponsExists(Integer id) {
        if (couponsMapper.selectById(id) == null) {
            throw exception(COUPONS_NOT_EXISTS);
        }
    }

    @Override
    public CouponsRespVO getCoupons(Integer id) {
        // 校验存在
        validateCouponsExists(id);
        CouponsRespVO couponsRespVO = BeanUtils.toBean(couponsMapper.selectById(id), CouponsRespVO.class);
        //插入优惠券_商品关联信息
        couponsRespVO.setGoodsCouponsRespVOS(BeanUtils.toBean(goodsCouponsMapper.selectList(new LambdaQueryWrapperX<GoodsCouponsDO>()
                .eq(GoodsCouponsDO::getRefCouponId,id)), GoodsCouponsRespVO.class));
        return couponsRespVO;
    }

    @Override
    public PageResult<CouponsDO> getCouponsPage(CouponsPageReqVO pageReqVO) {
        return couponsMapper.selectPage(pageReqVO);
    }

}
