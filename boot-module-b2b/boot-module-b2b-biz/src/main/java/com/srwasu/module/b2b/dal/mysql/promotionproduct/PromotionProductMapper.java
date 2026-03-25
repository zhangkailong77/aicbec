package com.srwasu.module.b2b.dal.mysql.promotionproduct;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.b2b.dal.dataobject.promotionproduct.PromotionProductDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.b2b.controller.admin.promotionproduct.vo.*;

/**
 * b2b-外贸直通车-产品 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface PromotionProductMapper extends BaseMapperX<PromotionProductDO> {

    default PageResult<PromotionProductDO> selectPage(PromotionProductPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PromotionProductDO>()
                .eqIfPresent(PromotionProductDO::getPromotionId, reqVO.getPromotionId())
                .eqIfPresent(PromotionProductDO::getProductId, reqVO.getProductId())

                .orderByDesc(PromotionProductDO::getId));
    }

}