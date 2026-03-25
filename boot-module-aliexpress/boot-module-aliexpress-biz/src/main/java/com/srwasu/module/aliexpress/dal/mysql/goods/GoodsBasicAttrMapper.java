package com.srwasu.module.aliexpress.dal.mysql.goods;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.aliexpress.dal.dataobject.goods.GoodsBasicAttrDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.aliexpress.controller.admin.goods.vo.*;

/**
 * 速卖通-商品基本属性 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface GoodsBasicAttrMapper extends BaseMapperX<GoodsBasicAttrDO> {

    default PageResult<GoodsBasicAttrDO> selectPage(GoodsBasicAttrPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<GoodsBasicAttrDO>()
                .eqIfPresent(GoodsBasicAttrDO::getAttribute, reqVO.getAttribute())
                .eqIfPresent(GoodsBasicAttrDO::getAttributeValue, reqVO.getAttributeValue())
                .eqIfPresent(GoodsBasicAttrDO::getGoodsId, reqVO.getGoodsId())
                .likeIfPresent(GoodsBasicAttrDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(GoodsBasicAttrDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(GoodsBasicAttrDO::getId));
    }

}