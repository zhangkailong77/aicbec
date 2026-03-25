package com.srwasu.module.shopee.dal.mysql.product;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.shopee.dal.dataobject.product.ShopeeProductDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.shopee.controller.admin.product.vo.*;

/**
 * shopee商品 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface ShopeeProductMapper extends BaseMapperX<ShopeeProductDO> {

    default PageResult<ShopeeProductDO> selectPage(ShopeeProductPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ShopeeProductDO>()
                .betweenIfPresent(ShopeeProductDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(ShopeeProductDO::getProductImg, reqVO.getProductImg())
                .eqIfPresent(ShopeeProductDO::getProductVideo, reqVO.getProductVideo())
                .likeIfPresent(ShopeeProductDO::getProductName, reqVO.getProductName())
                .eqIfPresent(ShopeeProductDO::getProductCategory, reqVO.getProductCategory())
                .eqIfPresent(ShopeeProductDO::getProductDescript, reqVO.getProductDescript())
                .eqIfPresent(ShopeeProductDO::getBrand, reqVO.getBrand())
                .eqIfPresent(ShopeeProductDO::getBatteryCapacity, reqVO.getBatteryCapacity())
                .eqIfPresent(ShopeeProductDO::getBatteryCapacityUnit, reqVO.getBatteryCapacityUnit())
                .eqIfPresent(ShopeeProductDO::getStorageCapacity, reqVO.getStorageCapacity())
                .eqIfPresent(ShopeeProductDO::getScreenSize, reqVO.getScreenSize())
                .eqIfPresent(ShopeeProductDO::getCameraResolution, reqVO.getCameraResolution())
                .eqIfPresent(ShopeeProductDO::getWarrantyType, reqVO.getWarrantyType())
                .eqIfPresent(ShopeeProductDO::getWarrantyPeriod, reqVO.getWarrantyPeriod())
                .eqIfPresent(ShopeeProductDO::getIphoneState, reqVO.getIphoneState())
                .eqIfPresent(ShopeeProductDO::getPhoneModel, reqVO.getPhoneModel())
                .eqIfPresent(ShopeeProductDO::getRam, reqVO.getRam())
                .eqIfPresent(ShopeeProductDO::getSim, reqVO.getSim())
                .eqIfPresent(ShopeeProductDO::getNumberOfLenses, reqVO.getNumberOfLenses())
                .eqIfPresent(ShopeeProductDO::getCharacteristics, reqVO.getCharacteristics())
                .eqIfPresent(ShopeeProductDO::getPhoneType, reqVO.getPhoneType())
                .eqIfPresent(ShopeeProductDO::getHoneycomb, reqVO.getHoneycomb())
                .eqIfPresent(ShopeeProductDO::getOperatingSystem, reqVO.getOperatingSystem())
                .eqIfPresent(ShopeeProductDO::getChargingCable, reqVO.getChargingCable())
                .eqIfPresent(ShopeeProductDO::getSimType, reqVO.getSimType())
                .eqIfPresent(ShopeeProductDO::getMirrorsType, reqVO.getMirrorsType())
                .eqIfPresent(ShopeeProductDO::getPhoneCase, reqVO.getPhoneCase())
                .eqIfPresent(ShopeeProductDO::getSize, reqVO.getSize())
                .eqIfPresent(ShopeeProductDO::getRom, reqVO.getRom())
                .eqIfPresent(ShopeeProductDO::getWeight, reqVO.getWeight())
                .eqIfPresent(ShopeeProductDO::getPackageSize, reqVO.getPackageSize())
                .eqIfPresent(ShopeeProductDO::getDangerous, reqVO.getDangerous())
                .eqIfPresent(ShopeeProductDO::getFreight, reqVO.getFreight())
                .eqIfPresent(ShopeeProductDO::getPreorder, reqVO.getPreorder())
                .eqIfPresent(ShopeeProductDO::getShippingDays, reqVO.getShippingDays())
                .eqIfPresent(ShopeeProductDO::getProductPreservation, reqVO.getProductPreservation())
                .eqIfPresent(ShopeeProductDO::getMainProduct, reqVO.getMainProduct())
                .eqIfPresent(ShopeeProductDO::getHirePurchase, reqVO.getHirePurchase())
                .eqIfPresent(ShopeeProductDO::getPrice, reqVO.getPrice())
                .eqIfPresent(ShopeeProductDO::getCommodityNum, reqVO.getCommodityNum())
                .eqIfPresent(ShopeeProductDO::getMaxNum, reqVO.getMaxNum())
                .eqIfPresent(ShopeeProductDO::getWholesale, reqVO.getWholesale())
                .eqIfPresent(ShopeeProductDO::getSpecifications, reqVO.getSpecifications())
                .eqIfPresent(ShopeeProductDO::getSpecificationsDetail, reqVO.getSpecificationsDetail())
                .eqIfPresent(ShopeeProductDO::getType, reqVO.getType())
                .eqIfPresent(ShopeeProductDO::getStatus, reqVO.getStatus())
                .eqIfPresent(ShopeeProductDO::getSId,reqVO.getSId())
                .orderByDesc(ShopeeProductDO::getId));
    }

}