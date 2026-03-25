package com.srwasu.module.b2b.dal.mysql.rfqmaketprice;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.b2b.dal.dataobject.rfqmaketprice.RfqMaketPriceDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.b2b.controller.admin.rfqmaketprice.vo.*;

/**
 * b2b-rfq市场报价价格信息 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface RfqMaketPriceMapper extends BaseMapperX<RfqMaketPriceDO> {

    default PageResult<RfqMaketPriceDO> selectPage(RfqMaketPricePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<RfqMaketPriceDO>()
                .likeIfPresent(RfqMaketPriceDO::getProductName, reqVO.getProductName())
                .eqIfPresent(RfqMaketPriceDO::getProductCode, reqVO.getProductCode())
                .eqIfPresent(RfqMaketPriceDO::getProductInfo, reqVO.getProductInfo())
                .eqIfPresent(RfqMaketPriceDO::getProductImgUrl, reqVO.getProductImgUrl())
                .eqIfPresent(RfqMaketPriceDO::getShippingTerms, reqVO.getShippingTerms())
                .eqIfPresent(RfqMaketPriceDO::getPort, reqVO.getPort())
                .eqIfPresent(RfqMaketPriceDO::getPeriod, reqVO.getPeriod())
                .eqIfPresent(RfqMaketPriceDO::getUnit, reqVO.getUnit())
                .eqIfPresent(RfqMaketPriceDO::getCreator, reqVO.getCreator())
                .eqIfPresent(RfqMaketPriceDO::getNumberUnit, reqVO.getNumberUnit())
                .eqIfPresent(RfqMaketPriceDO::getPayType, reqVO.getPayType())
                .eqIfPresent(RfqMaketPriceDO::getIntervalPrice, reqVO.getIntervalPrice())
                .betweenIfPresent(RfqMaketPriceDO::getCreateDate, reqVO.getCreateDate())
                .orderByDesc(RfqMaketPriceDO::getId));
    }

}