package com.srwasu.module.lazada.dal.mysql.activity;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.lazada.dal.dataobject.activity.LazadaActivityDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.lazada.controller.admin.activity.vo.*;

/**
 * lazada折扣 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface LazadaActivityMapper extends BaseMapperX<LazadaActivityDO> {

    default PageResult<LazadaActivityDO> selectPage(ActivityPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<LazadaActivityDO>()
                .eqIfPresent(LazadaActivityDO::getSId, reqVO.getSId())
                .likeIfPresent(LazadaActivityDO::getName, reqVO.getName())
                .betweenIfPresent(LazadaActivityDO::getBeginTime, reqVO.getBeginTime())
                .betweenIfPresent(LazadaActivityDO::getEndTime, reqVO.getEndTime())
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
                .eqIfPresent(LazadaActivityDO::getBatchBuyFlag, reqVO.getBatchBuyFlag())
                .eqIfPresent(LazadaActivityDO::getActivityAmount, reqVO.getActivityAmount())
                .orderByDesc(LazadaActivityDO::getId));
    }

}