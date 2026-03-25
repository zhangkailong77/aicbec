package com.srwasu.module.lazada.dal.mysql.activitygoods;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.lazada.dal.dataobject.activitygoods.LazadaActivityGoodsDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.lazada.controller.admin.activitygoods.vo.*;

/**
 * lazada促销关联商品 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface LazadaActivityGoodsMapper extends BaseMapperX<LazadaActivityGoodsDO> {

    default PageResult<LazadaActivityGoodsDO> selectPage(ActivityGoodsPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<LazadaActivityGoodsDO>()
                .eqIfPresent(LazadaActivityGoodsDO::getActivityId, reqVO.getActivityId())
                .eqIfPresent(LazadaActivityGoodsDO::getColor, reqVO.getColor())
                .likeIfPresent(LazadaActivityGoodsDO::getGoodName, reqVO.getGoodName())
                .eqIfPresent(LazadaActivityGoodsDO::getActualPrice, reqVO.getActualPrice())
                .eqIfPresent(LazadaActivityGoodsDO::getPrice, reqVO.getPrice())
                .eqIfPresent(LazadaActivityGoodsDO::getRate, reqVO.getRate())
                .eqIfPresent(LazadaActivityGoodsDO::getAmount, reqVO.getAmount())
                .eqIfPresent(LazadaActivityGoodsDO::getPromotionAmount, reqVO.getPromotionAmount())
                .eqIfPresent(LazadaActivityGoodsDO::getFlag, reqVO.getFlag())
                .eqIfPresent(LazadaActivityGoodsDO::getBuyFlag, reqVO.getBuyFlag())
                .eqIfPresent(LazadaActivityGoodsDO::getBuyLimit, reqVO.getBuyLimit())
                .eqIfPresent(LazadaActivityGoodsDO::getSpecifications, reqVO.getSpecifications())
                .eqIfPresent(LazadaActivityGoodsDO::getRateMoney, reqVO.getRateMoney())
                .betweenIfPresent(LazadaActivityGoodsDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(LazadaActivityGoodsDO::getImg, reqVO.getImg())
                .eqIfPresent(LazadaActivityGoodsDO::getShippingDays, reqVO.getShippingDays())
                .eqIfPresent(LazadaActivityGoodsDO::getMainProduct, reqVO.getMainProduct())
                .eqIfPresent(LazadaActivityGoodsDO::getProductId, reqVO.getProductId())
                .orderByDesc(LazadaActivityGoodsDO::getId));
    }

}