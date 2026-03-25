package com.srwasu.module.aliexpress.dal.mysql.goods;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.aliexpress.dal.dataobject.goods.GoodsSpecsSkuDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.aliexpress.controller.admin.goods.vo.*;

/**
 * 速卖通-商品规格-最小存货单位 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface GoodsSpecsSkuMapper extends BaseMapperX<GoodsSpecsSkuDO> {

    default PageResult<GoodsSpecsSkuDO> selectPage(GoodsSpecsSkuPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<GoodsSpecsSkuDO>()
                .eqIfPresent(GoodsSpecsSkuDO::getContent, reqVO.getContent())
                .eqIfPresent(GoodsSpecsSkuDO::getStock, reqVO.getStock())
                .eqIfPresent(GoodsSpecsSkuDO::getOriginalPrice, reqVO.getOriginalPrice())
                .eqIfPresent(GoodsSpecsSkuDO::getCurrentPrice, reqVO.getCurrentPrice())
                .eqIfPresent(GoodsSpecsSkuDO::getSpecsId, reqVO.getSpecsId())
                .eqIfPresent(GoodsSpecsSkuDO::getGoodsId, reqVO.getGoodsId())
                .likeIfPresent(GoodsSpecsSkuDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(GoodsSpecsSkuDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(GoodsSpecsSkuDO::getId));
    }

}