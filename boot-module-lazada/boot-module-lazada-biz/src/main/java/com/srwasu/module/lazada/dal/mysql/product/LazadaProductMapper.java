package com.srwasu.module.lazada.dal.mysql.product;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.lazada.dal.dataobject.product.LazadaProductDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.lazada.controller.admin.product.vo.*;

/**
 * lazada商品 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface LazadaProductMapper extends BaseMapperX<LazadaProductDO> {

    default PageResult<LazadaProductDO> selectPage(ProductPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<LazadaProductDO>()
                .betweenIfPresent(LazadaProductDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(LazadaProductDO::getProductImg, reqVO.getProductImg())
                .eqIfPresent(LazadaProductDO::getProductVideo, reqVO.getProductVideo())
                .likeIfPresent(LazadaProductDO::getProductName, reqVO.getProductName())
                .eqIfPresent(LazadaProductDO::getProductCategory, reqVO.getProductCategory())
                .eqIfPresent(LazadaProductDO::getProductDescript, reqVO.getProductDescript())
                .eqIfPresent(LazadaProductDO::getBrand, reqVO.getBrand())
                .eqIfPresent(LazadaProductDO::getBatteryCapacity, reqVO.getBatteryCapacity())
                .eqIfPresent(LazadaProductDO::getBatteryCapacityUnit, reqVO.getBatteryCapacityUnit())
                .eqIfPresent(LazadaProductDO::getStorageCapacity, reqVO.getStorageCapacity())
                .eqIfPresent(LazadaProductDO::getScreenSize, reqVO.getScreenSize())
                .eqIfPresent(LazadaProductDO::getCameraResolution, reqVO.getCameraResolution())
                .eqIfPresent(LazadaProductDO::getWarrantyType, reqVO.getWarrantyType())
                .eqIfPresent(LazadaProductDO::getWarrantyPeriod, reqVO.getWarrantyPeriod())
                .eqIfPresent(LazadaProductDO::getIphoneState, reqVO.getIphoneState())
                .eqIfPresent(LazadaProductDO::getPhoneModel, reqVO.getPhoneModel())
                .eqIfPresent(LazadaProductDO::getRam, reqVO.getRam())
                .eqIfPresent(LazadaProductDO::getSim, reqVO.getSim())
                .eqIfPresent(LazadaProductDO::getNumberOfLenses, reqVO.getNumberOfLenses())
                .eqIfPresent(LazadaProductDO::getCharacteristics, reqVO.getCharacteristics())
                .eqIfPresent(LazadaProductDO::getPhoneType, reqVO.getPhoneType())
                .eqIfPresent(LazadaProductDO::getHoneycomb, reqVO.getHoneycomb())
                .eqIfPresent(LazadaProductDO::getOperatingSystem, reqVO.getOperatingSystem())
                .eqIfPresent(LazadaProductDO::getChargingCable, reqVO.getChargingCable())
                .eqIfPresent(LazadaProductDO::getSimType, reqVO.getSimType())
                .eqIfPresent(LazadaProductDO::getMirrorsType, reqVO.getMirrorsType())
                .eqIfPresent(LazadaProductDO::getPhoneCase, reqVO.getPhoneCase())
                .eqIfPresent(LazadaProductDO::getSize, reqVO.getSize())
                .eqIfPresent(LazadaProductDO::getRom, reqVO.getRom())
                .eqIfPresent(LazadaProductDO::getWeight, reqVO.getWeight())
                .eqIfPresent(LazadaProductDO::getPackageSize, reqVO.getPackageSize())
                .eqIfPresent(LazadaProductDO::getDangerous, reqVO.getDangerous())
                .eqIfPresent(LazadaProductDO::getFreight, reqVO.getFreight())
                .eqIfPresent(LazadaProductDO::getPreorder, reqVO.getPreorder())
                .eqIfPresent(LazadaProductDO::getShippingDays, reqVO.getShippingDays())
                .eqIfPresent(LazadaProductDO::getProductPreservation, reqVO.getProductPreservation())
                .eqIfPresent(LazadaProductDO::getMainProduct, reqVO.getMainProduct())
                .eqIfPresent(LazadaProductDO::getHirePurchase, reqVO.getHirePurchase())
                .eqIfPresent(LazadaProductDO::getPrice, reqVO.getPrice())
                .eqIfPresent(LazadaProductDO::getCommodityNum, reqVO.getCommodityNum())
                .eqIfPresent(LazadaProductDO::getMaxNum, reqVO.getMaxNum())
                .eqIfPresent(LazadaProductDO::getWholesale, reqVO.getWholesale())
                .eqIfPresent(LazadaProductDO::getSpecifications, reqVO.getSpecifications())
                .eqIfPresent(LazadaProductDO::getSpecificationsDetail, reqVO.getSpecificationsDetail())
                .eqIfPresent(LazadaProductDO::getType, reqVO.getType())
                .eqIfPresent(LazadaProductDO::getStatus, reqVO.getStatus())
                .eqIfPresent(LazadaProductDO::getSId, reqVO.getSId())
                .eqIfPresent(LazadaProductDO::getSellerSku, reqVO.getSellerSku())
                .eqIfPresent(LazadaProductDO::getStoreSku, reqVO.getStoreSku())
                .eqIfPresent(LazadaProductDO::getProductShoperImg, reqVO.getProductShoperImg())
                .eqIfPresent(LazadaProductDO::getWarrantyPolicy, reqVO.getWarrantyPolicy())
                .eqIfPresent(LazadaProductDO::getAttribute, reqVO.getAttribute())
                .orderByDesc(LazadaProductDO::getId));
    }

}