package com.srwasu.module.aliexpress.dal.mysql.activity;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.aliexpress.dal.dataobject.activity.ActivityDO;
import com.srwasu.module.aliexpress.dal.dataobject.goods.AliExpGoodsDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.aliexpress.controller.admin.activity.vo.*;

/**
 * 速卖通-店铺活动 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface ActivityMapper extends BaseMapperX<ActivityDO> {

    default PageResult<ActivityDO> selectPage(ActivityPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ActivityDO>()
                .eqIfPresent(ActivityDO::getCreator, reqVO.getCreator())
                .eqIfPresent(ActivityDO::getTeamId, reqVO.getTeamId())
                .likeIfPresent(ActivityDO::getName, reqVO.getName())
                .eqIfPresent(ActivityDO::getType, reqVO.getType())
                // 开始时间大于等于 并且结束时间小于等于
                .geIfPresent(ActivityDO::getActiveBeginTime, reqVO.getActiveBeginTime())
                .leIfPresent(ActivityDO::getActiveBeginTime, reqVO.getActiveEndTime())
                // .betweenIfPresent(ActivityDO::getActiveBeginTime, reqVO.getActiveBeginTime())
                // .betweenIfPresent(ActivityDO::getActiveEndTime, reqVO.getActiveEndTime())
                .eqIfPresent(ActivityDO::getDiscount, reqVO.getDiscount())
                .eqIfPresent(ActivityDO::getActiveGoodsType, reqVO.getActiveGoodsType())
                .eqIfPresent(ActivityDO::getCondition, reqVO.getCondition())
                .eqIfPresent(ActivityDO::getFirActualPrice, reqVO.getFirActualPrice())
                .eqIfPresent(ActivityDO::getFirDiscountPrice, reqVO.getFirDiscountPrice())
                .eqIfPresent(ActivityDO::getSecActualPrice, reqVO.getSecActualPrice())
                .geIfPresent(ActivityDO::getCreateTime, reqVO.getStartTime())
                .eqIfPresent(ActivityDO::getSecDiscountPrice, reqVO.getSecDiscountPrice())
                .eqIfPresent(ActivityDO::getThiActualPrice, reqVO.getThiActualPrice())
                .eqIfPresent(ActivityDO::getThiDiscountPrice, reqVO.getThiDiscountPrice())
                .likeIfPresent(ActivityDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(ActivityDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ActivityDO::getId));
    }

}