package com.srwasu.module.tiktok.dal.mysql.brandapplication;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.tiktok.controller.admin.brandapplication.vo.BrandApplicationPageReqVO;
import com.srwasu.module.tiktok.dal.dataobject.brandapplication.BrandApplicationDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * tiktok品牌授权申请 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface BrandApplicationMapper extends BaseMapperX<BrandApplicationDO> {

    default PageResult<BrandApplicationDO> selectPage(BrandApplicationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<BrandApplicationDO>()
                .eqIfPresent(BrandApplicationDO::getType, reqVO.getType())
                .eqIfPresent(BrandApplicationDO::getOwner, reqVO.getOwner())
                .likeIfPresent(BrandApplicationDO::getTrademarkName, reqVO.getTrademarkName())
                .eqIfPresent(BrandApplicationDO::getRegistrationNumber, reqVO.getRegistrationNumber())
                .likeIfPresent(BrandApplicationDO::getBrandName, reqVO.getBrandName())
                .eqIfPresent(BrandApplicationDO::getCountry, reqVO.getCountry())
                .betweenIfPresent(BrandApplicationDO::getTrademarkStartTime, reqVO.getTrademarkStartTime())
                .betweenIfPresent(BrandApplicationDO::getTrademarkEndTime, reqVO.getTrademarkEndTime())
                .eqIfPresent(BrandApplicationDO::getCategory, reqVO.getCategory())
                .eqIfPresent(BrandApplicationDO::getSellerId, reqVO.getSellerId())
                .eqIfPresent(BrandApplicationDO::getTrademarkCertificate, reqVO.getTrademarkCertificate())
                .eqIfPresent(BrandApplicationDO::getEmail, reqVO.getEmail())
                .eqIfPresent(BrandApplicationDO::getExpiryDate1, reqVO.getExpiryDate1())
                .eqIfPresent(BrandApplicationDO::getAuthorization1, reqVO.getAuthorization1())
                .eqIfPresent(BrandApplicationDO::getExpiryDate2, reqVO.getExpiryDate2())
                .eqIfPresent(BrandApplicationDO::getAuthorization2, reqVO.getAuthorization2())
                .eqIfPresent(BrandApplicationDO::getExpiryDate3, reqVO.getExpiryDate3())
                .eqIfPresent(BrandApplicationDO::getAuthorization3, reqVO.getAuthorization3())
                .betweenIfPresent(BrandApplicationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(BrandApplicationDO::getId));
    }

}