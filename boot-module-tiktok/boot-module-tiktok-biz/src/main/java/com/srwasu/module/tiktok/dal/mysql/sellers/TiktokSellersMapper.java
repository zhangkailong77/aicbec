package com.srwasu.module.tiktok.dal.mysql.sellers;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.tiktok.controller.admin.sellers.vo.SellersPageReqVO;
import com.srwasu.module.tiktok.dal.dataobject.sellers.TiktokSellersDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * tiktok卖家信息 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface TiktokSellersMapper extends BaseMapperX<TiktokSellersDO> {

    default PageResult<TiktokSellersDO> selectPage(SellersPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TiktokSellersDO>()
                .eqIfPresent(TiktokSellersDO::getEmail, reqVO.getEmail())
                .eqIfPresent(TiktokSellersDO::getPwd, reqVO.getPwd())
                .eqIfPresent(TiktokSellersDO::getPhone, reqVO.getPhone())
                .eqIfPresent(TiktokSellersDO::getAccount, reqVO.getAccount())
                .likeIfPresent(TiktokSellersDO::getShopName, reqVO.getShopName())
                .eqIfPresent(TiktokSellersDO::getIcon, reqVO.getIcon())
                .eqIfPresent(TiktokSellersDO::getUid, reqVO.getUid())
                .eqIfPresent(TiktokSellersDO::getCardUrl, reqVO.getCardUrl())
                .eqIfPresent(TiktokSellersDO::getLicenseUrl, reqVO.getLicenseUrl())
                .eqIfPresent(TiktokSellersDO::getShopCode, reqVO.getShopCode())
                .eqIfPresent(TiktokSellersDO::getNumber, reqVO.getNumber())
                .eqIfPresent(TiktokSellersDO::getType, reqVO.getType())
                .betweenIfPresent(TiktokSellersDO::getCreateTime, reqVO.getCreateTime())
                .likeIfPresent(TiktokSellersDO::getCompanyName, reqVO.getCompanyName())
                .orderByDesc(TiktokSellersDO::getId));
    }

}