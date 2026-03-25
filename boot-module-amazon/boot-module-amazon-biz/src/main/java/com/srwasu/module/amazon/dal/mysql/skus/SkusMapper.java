package com.srwasu.module.amazon.dal.mysql.skus;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.amazon.controller.admin.skus.vo.SkusPageReqVO;
import com.srwasu.module.amazon.dal.dataobject.skus.SkusDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 商品规格 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface SkusMapper extends BaseMapperX<SkusDO> {

    default PageResult<SkusDO> selectPage(SkusPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SkusDO>()
                .eqIfPresent(SkusDO::getGoodsId, reqVO.getGoodsId())
                .eqIfPresent(SkusDO::getSkuContent, reqVO.getSkuContent())
                .eqIfPresent(SkusDO::getSkuValue, reqVO.getSkuValue())
                .eqIfPresent(SkusDO::getStock, reqVO.getStock())
                .eqIfPresent(SkusDO::getPrice, reqVO.getPrice())
                .betweenIfPresent(SkusDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(SkusDO::getId));
    }

}
