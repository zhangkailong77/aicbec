package com.srwasu.module.shopee.dal.mysql.activitygoods;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.shopee.dal.dataobject.activitygoods.ActivityGoodsDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.shopee.controller.admin.activitygoods.vo.*;

/**
 * shopee促销关联商品 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface ActivityGoodsMapper extends BaseMapperX<ActivityGoodsDO> {

    default PageResult<ActivityGoodsDO> selectPage(ActivityGoodsPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ActivityGoodsDO>()
                .eqIfPresent(ActivityGoodsDO::getActivityId, reqVO.getActivityId())
                .eqIfPresent(ActivityGoodsDO::getColor, reqVO.getColor())
                .likeIfPresent(ActivityGoodsDO::getGoodName, reqVO.getGoodName())
                .eqIfPresent(ActivityGoodsDO::getActualPrice, reqVO.getActualPrice())
                .eqIfPresent(ActivityGoodsDO::getPrice, reqVO.getPrice())
                .eqIfPresent(ActivityGoodsDO::getRate, reqVO.getRate())
                .eqIfPresent(ActivityGoodsDO::getAmount, reqVO.getAmount())
                .eqIfPresent(ActivityGoodsDO::getPromotionAmount, reqVO.getPromotionAmount())
                .eqIfPresent(ActivityGoodsDO::getFlag, reqVO.getFlag())
                .eqIfPresent(ActivityGoodsDO::getBuyFlag, reqVO.getBuyFlag())
                .eqIfPresent(ActivityGoodsDO::getBuyLimit, reqVO.getBuyLimit())
                .eqIfPresent(ActivityGoodsDO::getSpecifications, reqVO.getSpecifications())
                .eqIfPresent(ActivityGoodsDO::getRateMoney, reqVO.getRateMoney())
                .betweenIfPresent(ActivityGoodsDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ActivityGoodsDO::getId));
    }

}