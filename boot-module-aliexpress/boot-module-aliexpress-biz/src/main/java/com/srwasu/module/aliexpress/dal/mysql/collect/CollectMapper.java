package com.srwasu.module.aliexpress.dal.mysql.collect;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.aliexpress.dal.dataobject.collect.CollectDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.aliexpress.controller.admin.collect.vo.*;

/**
 * 速卖通-我的收藏 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface CollectMapper extends BaseMapperX<CollectDO> {

    default PageResult<CollectDO> selectPage(CollectPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CollectDO>()
                .eqIfPresent(CollectDO::getShopId, reqVO.getShopId())
                .likeIfPresent(CollectDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(CollectDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CollectDO::getId));
    }

}