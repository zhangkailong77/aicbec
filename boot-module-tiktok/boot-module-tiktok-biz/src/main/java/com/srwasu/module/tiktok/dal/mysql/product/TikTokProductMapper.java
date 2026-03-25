package com.srwasu.module.tiktok.dal.mysql.product;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.tiktok.dal.dataobject.product.TikTokProductDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.tiktok.controller.admin.product.vo.*;

/**
 * 商品 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface TikTokProductMapper extends BaseMapperX<TikTokProductDO> {

    default PageResult<TikTokProductDO> selectPage(TikTokProductPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TikTokProductDO>()
                .likeIfPresent(TikTokProductDO::getProductName, reqVO.getProductName())
                .likeIfPresent(TikTokProductDO::getProductCategory, reqVO.getProductCategory())
                .eqIfPresent(TikTokProductDO::getSellerId, reqVO.getSellerId())
                .likeIfPresent(TikTokProductDO::getBrand, reqVO.getBrand())
                .eqIfPresent(TikTokProductDO::getWarrantyType, reqVO.getWarrantyType())
                .eqIfPresent(TikTokProductDO::getWarrantyDuration, reqVO.getWarrantyDuration())
                .eqIfPresent(TikTokProductDO::getProductImages, reqVO.getProductImages())
                .eqIfPresent(TikTokProductDO::getProductVideos, reqVO.getProductVideos())
                .likeIfPresent(TikTokProductDO::getDescription, reqVO.getDescription())
                .eqIfPresent(TikTokProductDO::getSpecificationJson, reqVO.getSpecificationJson())
                .eqIfPresent(TikTokProductDO::getPackageWeightUnit, reqVO.getPackageWeightUnit())
                .eqIfPresent(TikTokProductDO::getPackageWeightValue, reqVO.getPackageWeightValue())
                .eqIfPresent(TikTokProductDO::getDimensions, reqVO.getDimensions())
                .eqIfPresent(TikTokProductDO::getDeliveryOptions, reqVO.getDeliveryOptions())
                .likeIfPresent(TikTokProductDO::getDeliveryOptionsCustom, reqVO.getDeliveryOptionsCustom())
                .eqIfPresent(TikTokProductDO::getCreator, reqVO.getCreator())
                .betweenIfPresent(TikTokProductDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TikTokProductDO::getId));
    }

}