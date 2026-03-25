package com.srwasu.module.lazada.dal.mysql.sellerinfo;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.lazada.dal.dataobject.sellerinfo.LazadaSellerInfoDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.lazada.controller.admin.sellerinfo.vo.*;

/**
 * lazada注册信息 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface LazadaSellerInfoMapper extends BaseMapperX<LazadaSellerInfoDO> {

    default PageResult<LazadaSellerInfoDO> selectPage(SellerInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<LazadaSellerInfoDO>()
                .betweenIfPresent(LazadaSellerInfoDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(LazadaSellerInfoDO::getUid, reqVO.getUid())
                .eqIfPresent(LazadaSellerInfoDO::getSellerType, reqVO.getSellerType())
                .likeIfPresent(LazadaSellerInfoDO::getFullName, reqVO.getFullName())
                .eqIfPresent(LazadaSellerInfoDO::getCardNumber, reqVO.getCardNumber())
                .likeIfPresent(LazadaSellerInfoDO::getCompanyName, reqVO.getCompanyName())
                .eqIfPresent(LazadaSellerInfoDO::getRegistration, reqVO.getRegistration())
                .likeIfPresent(LazadaSellerInfoDO::getShopName, reqVO.getShopName())
                .eqIfPresent(LazadaSellerInfoDO::getPickupAddress, reqVO.getPickupAddress())
                .eqIfPresent(LazadaSellerInfoDO::getEmail, reqVO.getEmail())
                .eqIfPresent(LazadaSellerInfoDO::getShippingChannel, reqVO.getShippingChannel())
                .eqIfPresent(LazadaSellerInfoDO::getPhoneNumber, reqVO.getPhoneNumber())
                .eqIfPresent(LazadaSellerInfoDO::getScheduleId, reqVO.getScheduleId())
                .orderByDesc(LazadaSellerInfoDO::getId));
    }

}