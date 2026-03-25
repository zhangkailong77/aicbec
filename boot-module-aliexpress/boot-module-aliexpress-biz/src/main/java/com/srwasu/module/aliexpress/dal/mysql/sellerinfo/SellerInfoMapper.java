package com.srwasu.module.aliexpress.dal.mysql.sellerinfo;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.aliexpress.dal.dataobject.sellerinfo.SellerInfoDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.aliexpress.controller.admin.sellerinfo.vo.*;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 速卖通-卖家信息 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface SellerInfoMapper extends BaseMapperX<SellerInfoDO> {

    default PageResult<SellerInfoDO> selectPage(SellerInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SellerInfoDO>()
                .likeIfPresent(SellerInfoDO::getCompanyCnhName, reqVO.getCompanyCnhName())
                .likeIfPresent(SellerInfoDO::getCompanyEngName, reqVO.getCompanyEngName())
                .eqIfPresent(SellerInfoDO::getCompanyCnhLegalPerson, reqVO.getCompanyCnhLegalPerson())
                .eqIfPresent(SellerInfoDO::getCompanyEngLegalPerson, reqVO.getCompanyEngLegalPerson())
                .eqIfPresent(SellerInfoDO::getCompanyCnhAddress, reqVO.getCompanyCnhAddress())
                .eqIfPresent(SellerInfoDO::getCompanyEngAddress, reqVO.getCompanyEngAddress())
                .eqIfPresent(SellerInfoDO::getCompanyBusinessType, reqVO.getCompanyBusinessType())
                .betweenIfPresent(SellerInfoDO::getCompanyCreateTime, reqVO.getCompanyCreateTime())
                .eqIfPresent(SellerInfoDO::getCompanyScale, reqVO.getCompanyScale())
                .eqIfPresent(SellerInfoDO::getTelephone, reqVO.getTelephone())
                .eqIfPresent(SellerInfoDO::getFax, reqVO.getFax())
                .eqIfPresent(SellerInfoDO::getEmail, reqVO.getEmail())
                .likeIfPresent(SellerInfoDO::getStoreEngName, reqVO.getStoreEngName())
                .eqIfPresent(SellerInfoDO::getStoreAd, reqVO.getStoreAd())
                .eqIfPresent(SellerInfoDO::getStoreLogoUrl, reqVO.getStoreLogoUrl())
                .eqIfPresent(SellerInfoDO::getStoreIntroduce, reqVO.getStoreIntroduce())
                .eqIfPresent(SellerInfoDO::getStoreBuyKeyword, reqVO.getStoreBuyKeyword())
                .eqIfPresent(SellerInfoDO::getStoreSellKeyword, reqVO.getStoreSellKeyword())
                .eqIfPresent(SellerInfoDO::getStoreBannerUrl, reqVO.getStoreBannerUrl())
                .eqIfPresent(SellerInfoDO::getStoreBannerOpenType, reqVO.getStoreBannerOpenType())
                .likeIfPresent(SellerInfoDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(SellerInfoDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(SellerInfoDO::getId));
    }

    Long selectTeamId(Long id);

    @Select("SELECT rs.start_time " +
            "FROM race_team_menbers rtm " +
            "JOIN race_schedules rs ON FIND_IN_SET(rtm.tid, rs.team_ids) " +
            "WHERE rtm.uid = #{uid} " +
            "AND rs.start_time < NOW() " +  // 确保 start_time 在当前时间之前
            "ORDER BY rs.start_time DESC " + // 按开始时间降序排列
            "LIMIT 1")  // 只返回最接近当前时间的一个结果
    Date getStartTimeByUid(@Param("uid") Long uid);
}