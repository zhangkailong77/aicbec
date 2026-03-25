package com.srwasu.module.aliexpress.service.activity.impl.handler;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.aliexpress.controller.admin.activity.vo.*;
import com.srwasu.module.aliexpress.dal.mysql.activity.ActivityGoodsRefMapper;
import com.srwasu.module.aliexpress.dal.mysql.activity.ActivityMapper;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.aliexpress.enums.ErrorCodeConstants.*;

/**
 * @author Star
 * @date 2024年01月23日 14:50
 * 店铺满立减处理逻辑
 * TODO 先使用父类提供的逻辑 后期如果各种类型活动逻辑不一样再做修改
 */
@Component
public class ShopsFillingUpQuicklyHandler extends AbstractActivityTemplate implements ActivityTemplate {


    @Override
    public void beforeAdd(ActivitySaveReqVO reqVO) {
        super.beforeAdd(reqVO);
        // 活动类型：商品满立减
        if (reqVO.getActiveGoodsType().equals(Integer.valueOf(2))) {
            if (CollectionUtils.isEmpty(reqVO.getActivityProductRefList())) {
                throw exception(RELATED_GOODS_NOT_EXISTS);
            }
        }
        // 满减条件
        if (Objects.isNull(reqVO.getCondition())) {
            throw exception(ACTIVITY_FULL_SUBTRACTION_CONDITION_NOT_EXISTS);
        }
        // 梯度一 满价
        BigDecimal firActualPrice = reqVO.getFirActualPrice();
        // 梯度一 减价
        BigDecimal firDiscountPrice = reqVO.getFirDiscountPrice();
        if (Objects.isNull(firActualPrice) || Objects.isNull(firDiscountPrice)) {
            throw exception(FULL_MINUS_GRADIENT_ONE);
        }
        fullDecreasingGradientCheck(firActualPrice, firDiscountPrice);
        // 梯度二
        fullDecreasingGradientCheck(reqVO.getSecActualPrice(), reqVO.getSecDiscountPrice());
        // 梯度三
        fullDecreasingGradientCheck(reqVO.getThiActualPrice(), reqVO.getThiDiscountPrice());

    }

    private static void fullDecreasingGradientCheck(BigDecimal actulaPrice, BigDecimal discountPrice) {
        if (Objects.isNull(actulaPrice) && Objects.isNull(discountPrice)) {
            return;
        }
        if ((Objects.nonNull(actulaPrice) && Objects.isNull(discountPrice)) || (Objects.isNull(actulaPrice) && Objects.nonNull(discountPrice))) {
            throw exception(MAXOUT_REDUCE_PAIR_UP);
        }
        if (actulaPrice.equals(BigDecimal.ZERO) || discountPrice.equals(BigDecimal.ZERO) || actulaPrice.compareTo(BigDecimal.ZERO) < 0 || discountPrice.compareTo(BigDecimal.ZERO) < 0) {
            throw exception(MAXOUT_REDUCE_NOT_ZERO);
        }
        if (actulaPrice.compareTo(discountPrice) < 0) {
            throw exception(MAXOUT_LT_REDUCE);
        }
    }

    @Override
    public void addActivityAfter(ActivitySaveReqVO reqVO) {
        super.addActivityAfter(reqVO);
    }

    @Override
    public PageResult<ActivityGoodsRefRespVO> activityGoodsRefList(ActivityPageReqVO activityDO) {
        return super.activityGoodsRefList(activityDO);
    }


    @Override
    public void afterPropertiesSet() throws Exception {
        ActivityHandlerFactory.register("3", this);
    }

}
