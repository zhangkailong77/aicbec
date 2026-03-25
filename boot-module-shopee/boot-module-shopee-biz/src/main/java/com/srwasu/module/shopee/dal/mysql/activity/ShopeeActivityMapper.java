package com.srwasu.module.shopee.dal.mysql.activity;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.shopee.dal.dataobject.shopeeactivity.ShopeeActivityDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.shopee.controller.admin.activity.vo.*;

/**
 * 折扣 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface ShopeeActivityMapper extends BaseMapperX<ShopeeActivityDO> {

    default PageResult<ShopeeActivityDO> selectPage(ShopeeActivityPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ShopeeActivityDO>()
                .eqIfPresent(ShopeeActivityDO::getSId, reqVO.getSId())
                .likeIfPresent(ShopeeActivityDO::getName, reqVO.getName())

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
                .eqIfPresent(ShopeeActivityDO::getBatchBuyFlag, reqVO.getBatchBuyFlag())
                .orderByDesc(ShopeeActivityDO::getId));
    }

}