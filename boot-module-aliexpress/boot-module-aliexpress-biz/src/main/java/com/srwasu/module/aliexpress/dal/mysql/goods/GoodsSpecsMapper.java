package com.srwasu.module.aliexpress.dal.mysql.goods;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.aliexpress.dal.dataobject.goods.GoodsSpecsDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.aliexpress.controller.admin.goods.vo.*;

/**
 * 速卖通-商品规格 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface GoodsSpecsMapper extends BaseMapperX<GoodsSpecsDO> {

    default PageResult<GoodsSpecsDO> selectPage(GoodsSpecsPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<GoodsSpecsDO>()
                .eqIfPresent(GoodsSpecsDO::getSpecCode, reqVO.getSpecCode())
                .likeIfPresent(GoodsSpecsDO::getSpecName, reqVO.getSpecName())
                .eqIfPresent(GoodsSpecsDO::getSpecValue, reqVO.getSpecValue())
                .eqIfPresent(GoodsSpecsDO::getGoodsId, reqVO.getGoodsId())
                .likeIfPresent(GoodsSpecsDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(GoodsSpecsDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(GoodsSpecsDO::getId));
    }

}