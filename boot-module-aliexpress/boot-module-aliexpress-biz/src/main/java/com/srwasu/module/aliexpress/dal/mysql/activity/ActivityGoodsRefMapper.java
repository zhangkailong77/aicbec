package com.srwasu.module.aliexpress.dal.mysql.activity;

import java.util.*;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.aliexpress.dal.dataobject.activity.ActivityGoodsRefDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.aliexpress.controller.admin.activity.vo.*;
import org.apache.ibatis.annotations.Param;

/**
 * 速卖通-店铺活动 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface ActivityGoodsRefMapper extends BaseMapperX<ActivityGoodsRefDO> {

    default PageResult<ActivityGoodsRefDO> selectPage(ActivityGoodsRefPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ActivityGoodsRefDO>()
                .eqIfPresent(ActivityGoodsRefDO::getGoodsId, reqVO.getGoodsId())
                .eqIfPresent(ActivityGoodsRefDO::getActivityId, reqVO.getActivityId())
                .likeIfPresent(ActivityGoodsRefDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(ActivityGoodsRefDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ActivityGoodsRefDO::getId));
    }

    IPage<ActivityGoodsRefRespVO> queryActivityGoods(IPage page,@Param("id") String id);
}