package com.srwasu.module.tiktok.dal.mysql.activityproducts;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.tiktok.controller.admin.activityproducts.vo.ActivityProductsPageReqVO;
import com.srwasu.module.tiktok.dal.dataobject.activityproducts.ActivityProductsDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * tiktok促销关联商品 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface ActivityProductsMapper extends BaseMapperX<ActivityProductsDO> {

    default PageResult<ActivityProductsDO> selectPage(ActivityProductsPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ActivityProductsDO>()
                .eqIfPresent(ActivityProductsDO::getActivityId, reqVO.getActivityId())
                .likeIfPresent(ActivityProductsDO::getProductName, reqVO.getProductName())
                .eqIfPresent(ActivityProductsDO::getActualPrice, reqVO.getActualPrice())
                .eqIfPresent(ActivityProductsDO::getRate, reqVO.getRate())
                .eqIfPresent(ActivityProductsDO::getAmount, reqVO.getAmount())
                .eqIfPresent(ActivityProductsDO::getFlag, reqVO.getFlag())
                .eqIfPresent(ActivityProductsDO::getTotalBuyFlag, reqVO.getTotalBuyFlag())
                .eqIfPresent(ActivityProductsDO::getTotalBuyLimit, reqVO.getTotalBuyLimit())
                .eqIfPresent(ActivityProductsDO::getRateMoney, reqVO.getRateMoney())
                .betweenIfPresent(ActivityProductsDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(ActivityProductsDO::getProductIdNumber, reqVO.getProductIdNumber())
                .eqIfPresent(ActivityProductsDO::getBuyFlag, reqVO.getBuyFlag())
                .eqIfPresent(ActivityProductsDO::getBuyLimit, reqVO.getBuyLimit())
                .eqIfPresent(ActivityProductsDO::getLevel, reqVO.getLevel())
                .eqIfPresent(ActivityProductsDO::getSmartDiscount, reqVO.getSmartDiscount())
                .orderByDesc(ActivityProductsDO::getId));
    }

}