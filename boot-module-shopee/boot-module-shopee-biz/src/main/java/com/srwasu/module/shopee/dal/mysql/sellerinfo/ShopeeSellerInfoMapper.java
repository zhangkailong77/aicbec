package com.srwasu.module.shopee.dal.mysql.sellerinfo;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.shopee.dal.dataobject.sellerinfo.ShopeeSellerInfoDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.shopee.controller.admin.sellerinfo.vo.*;

/**
 * shopee注册信息 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface ShopeeSellerInfoMapper extends BaseMapperX<ShopeeSellerInfoDO> {

    default PageResult<ShopeeSellerInfoDO> selectPage(SellerInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ShopeeSellerInfoDO>()
                .betweenIfPresent(ShopeeSellerInfoDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(ShopeeSellerInfoDO::getTeamId, reqVO.getTeamId())
                .eqIfPresent(ShopeeSellerInfoDO::getUid, reqVO.getUserId())
                .eqIfPresent(ShopeeSellerInfoDO::getSellerType, reqVO.getSellerType())
                .likeIfPresent(ShopeeSellerInfoDO::getFullName, reqVO.getFullName())
                .eqIfPresent(ShopeeSellerInfoDO::getCardNumber, reqVO.getCardNumber())
                .likeIfPresent(ShopeeSellerInfoDO::getCompanyName, reqVO.getCompanyName())
                .eqIfPresent(ShopeeSellerInfoDO::getRegistration, reqVO.getRegistration())
                .likeIfPresent(ShopeeSellerInfoDO::getShopName, reqVO.getShopName())
                .eqIfPresent(ShopeeSellerInfoDO::getPickupAddress, reqVO.getPickupAddress())
                .eqIfPresent(ShopeeSellerInfoDO::getEmail, reqVO.getEmail())
                .eqIfPresent(ShopeeSellerInfoDO::getShippingChannel, reqVO.getShippingChannel())
                .eqIfPresent(ShopeeSellerInfoDO::getScheduleId, reqVO.getScheduleId())
                .orderByDesc(ShopeeSellerInfoDO::getId));
    }

}