package com.srwasu.module.tiktok.dal.mysql.activitygift;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.tiktok.controller.admin.activitygift.vo.ActivityGiftPageReqVO;
import com.srwasu.module.tiktok.dal.dataobject.activitygift.ActivityGiftDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * tiktok促销活动创建赠送礼物关联 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface ActivityGiftMapper extends BaseMapperX<ActivityGiftDO> {

    default PageResult<ActivityGiftDO> selectPage(ActivityGiftPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ActivityGiftDO>()
                .eqIfPresent(ActivityGiftDO::getCount, reqVO.getCount())
                .eqIfPresent(ActivityGiftDO::getActivityId, reqVO.getActivityId())
                .likeIfPresent(ActivityGiftDO::getProductName, reqVO.getProductName())
                .eqIfPresent(ActivityGiftDO::getVariation, reqVO.getVariation())
                .eqIfPresent(ActivityGiftDO::getActualPrice, reqVO.getActualPrice())
                .eqIfPresent(ActivityGiftDO::getAmount, reqVO.getAmount())
                .eqIfPresent(ActivityGiftDO::getClaimPerOrder, reqVO.getClaimPerOrder())
                .eqIfPresent(ActivityGiftDO::getTotalClaim, reqVO.getTotalClaim())
                .eqIfPresent(ActivityGiftDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(ActivityGiftDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(ActivityGiftDO::getLevel, reqVO.getLevel())
                .orderByDesc(ActivityGiftDO::getId));
    }

}