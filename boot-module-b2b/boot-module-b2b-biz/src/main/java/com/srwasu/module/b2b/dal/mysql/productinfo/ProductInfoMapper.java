package com.srwasu.module.b2b.dal.mysql.productinfo;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.b2b.dal.dataobject.productinfo.ProductInfoDO;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.b2b.controller.admin.productinfo.vo.*;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

/**
 * b2b 产品基本信息 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface ProductInfoMapper extends BaseMapperX<ProductInfoDO> {

    default PageResult<ProductInfoDO> selectPage(ProductInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProductInfoDO>()
                .eqIfPresent(ProductInfoDO::getProductCategory, reqVO.getProductCategory())
                .eqIfPresent(ProductInfoDO::getProductType, reqVO.getProductType())
                .likeIfPresent(ProductInfoDO::getProductName, reqVO.getProductName())
                .eqIfPresent(ProductInfoDO::getProductKeyword, reqVO.getProductKeyword())
                .eqIfPresent(ProductInfoDO::getProductGroup, reqVO.getProductGroup())
                .eqIfPresent(ProductInfoDO::getProductOrigin, reqVO.getProductOrigin())
                .eqIfPresent(ProductInfoDO::getProductBrand, reqVO.getProductBrand())
                .eqIfPresent(ProductInfoDO::getProductSpecificationsType, reqVO.getProductSpecificationsType())
                .eqIfPresent(ProductInfoDO::getProductSpecificationsColor, reqVO.getProductSpecificationsColor())
                .eqIfPresent(ProductInfoDO::getProductSpecificationsSize, reqVO.getProductSpecificationsSize())
                .eqIfPresent(ProductInfoDO::getProductSpecificationsImg, reqVO.getProductSpecificationsImg())
                .eqIfPresent(ProductInfoDO::getProductDescription, reqVO.getProductDescription())
                .eqIfPresent(ProductInfoDO::getPriceUnit, reqVO.getPriceUnit())
                .eqIfPresent(ProductInfoDO::getFobPrice, reqVO.getFobPrice())
                .eqIfPresent(ProductInfoDO::getOneBatchPrice, reqVO.getOneBatchPrice())
                .eqIfPresent(ProductInfoDO::getLessQty, reqVO.getLessQty())
                .eqIfPresent(ProductInfoDO::getPaymentType, reqVO.getPaymentType())
                .eqIfPresent(ProductInfoDO::getSaleNumber, reqVO.getSaleNumber())
                .eqIfPresent(ProductInfoDO::getPriceCountry, reqVO.getPriceCountry())
                .eqIfPresent(ProductInfoDO::getNationalPricing, reqVO.getNationalPricing())
                .eqIfPresent(ProductInfoDO::getPriceSaleColor, reqVO.getPriceSaleColor())
                .eqIfPresent(ProductInfoDO::getMetalType, reqVO.getMetalType())
                .eqIfPresent(ProductInfoDO::getColor, reqVO.getColor())
                .eqIfPresent(ProductInfoDO::getModel, reqVO.getModel())
                .eqIfPresent(ProductInfoDO::getBeadColor, reqVO.getBeadColor())
                .eqIfPresent(ProductInfoDO::getOtherColor, reqVO.getOtherColor())
                .eqIfPresent(ProductInfoDO::getAttribute, reqVO.getAttribute())
                .eqIfPresent(ProductInfoDO::getProjectDiameter, reqVO.getProjectDiameter())
                .eqIfPresent(ProductInfoDO::getLength, reqVO.getLength())
                .eqIfPresent(ProductInfoDO::getWidth, reqVO.getWidth())
                .eqIfPresent(ProductInfoDO::getHeight, reqVO.getHeight())
                .eqIfPresent(ProductInfoDO::getGrossWeight, reqVO.getGrossWeight())
                .eqIfPresent(ProductInfoDO::getProductDelivery, reqVO.getProductDelivery())
                .eqIfPresent(ProductInfoDO::getFreightTemplate, reqVO.getFreightTemplate())
                .eqIfPresent(ProductInfoDO::getProductPackage, reqVO.getProductPackage())
                .eqIfPresent(ProductInfoDO::getPackageImg, reqVO.getPackageImg())
                .eqIfPresent(ProductInfoDO::getSampleServiceSettings, reqVO.getSampleServiceSettings())
                .eqIfPresent(ProductInfoDO::getMaxSearchNumber, reqVO.getMaxSearchNumber())
                .eqIfPresent(ProductInfoDO::getSampleDescription, reqVO.getSampleDescription())
                .eqIfPresent(ProductInfoDO::getProductTraceability, reqVO.getProductTraceability())
                .eqIfPresent(ProductInfoDO::getDownstreamPlatforms, reqVO.getDownstreamPlatforms())
                .eqIfPresent(ProductInfoDO::getDownstreamCode, reqVO.getDownstreamCode())
                .eqIfPresent(ProductInfoDO::getSupportFlag, reqVO.getSupportFlag())
                .eqIfPresent(ProductInfoDO::getSupportContent, reqVO.getSupportContent())
                .eqIfPresent(ProductInfoDO::getPrivateFlag, reqVO.getPrivateFlag())
                .eqIfPresent(ProductInfoDO::getTargetCountry, reqVO.getTargetCountry())
                .eqIfPresent(ProductInfoDO::getStatus, reqVO.getStatus())
                .eqIfPresent(ProductInfoDO::getMarketingStatus, reqVO.getMarketingStatus())
                .likeIfPresent(ProductInfoDO::getProductHeadName, reqVO.getProductHeadName())
                .eqIfPresent(ProductInfoDO::getProductHeadId, reqVO.getProductHeadId())
                .eqIfPresent(ProductInfoDO::getProductLayering, reqVO.getProductLayering())
                .eqIfPresent(ProductInfoDO::getGroundingFlag, reqVO.getGroundingFlag())
                .eqIfPresent(ProductInfoDO::getMonthlyExposure, reqVO.getMonthlyExposure())
                .eqIfPresent(ProductInfoDO::getFreightId, reqVO.getFreightId())
                .eqIfPresent(ProductInfoDO::getMaketId, reqVO.getMaketId())
                .eqIfPresent(ProductInfoDO::getGroupId, reqVO.getGroupId())
                .betweenIfPresent(ProductInfoDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(ProductInfoDO::getUpdateUser, reqVO.getUpdateUser())
                .eqIfPresent(ProductInfoDO::getCreator, reqVO.getCreator())
                .eqIfPresent(ProductInfoDO::getCreateUser, reqVO.getCreateUser())
                .eqIfPresent(ProductInfoDO::getProductCategoryId, reqVO.getProductCategoryId())
                .orderBy(true,reqVO.getSort(),ProductInfoDO::getCreateTime)
//                .orderByDesc(ProductInfoDO::getId)
        );
    }

    @Select("select COUNT(*) as count,marketing_status  from b2b_product_info where deleted = 0 and creator=#{userId} GROUP BY marketing_status")
    List<Map<String, Object>> culProductStatusCount(@Param("userId") Long userId);
}