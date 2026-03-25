package com.srwasu.module.lazada.dal.mysql.wholesaleprice;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.lazada.controller.admin.wholesaleprice.vo.WholesalePricePageReqVO;
import com.srwasu.module.lazada.dal.dataobject.wholesaleprice.LazadaWholesalePriceDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * lazada批发价格 Mapper
 */
@Mapper
public interface LazadaWholesalePriceMapper extends BaseMapperX<LazadaWholesalePriceDO> {

    default PageResult<LazadaWholesalePriceDO> selectPage(WholesalePricePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<LazadaWholesalePriceDO>()
                .eqIfPresent(LazadaWholesalePriceDO::getSId, reqVO.getSId())
                .likeIfPresent(LazadaWholesalePriceDO::getName, reqVO.getName())
                .betweenIfPresent(LazadaWholesalePriceDO::getUseBeginTime,
                        reqVO.getUseBeginTime() != null && reqVO.getUseBeginTime().length == 2
                                ? reqVO.getUseBeginTime()[0] : null,
                        reqVO.getUseBeginTime() != null && reqVO.getUseBeginTime().length == 2
                                ? reqVO.getUseBeginTime()[1] : null)
                .betweenIfPresent(LazadaWholesalePriceDO::getUseEndTime,
                        reqVO.getUseEndTime() != null && reqVO.getUseEndTime().length == 2
                                ? reqVO.getUseEndTime()[0] : null,
                        reqVO.getUseEndTime() != null && reqVO.getUseEndTime().length == 2
                                ? reqVO.getUseEndTime()[1] : null)
                .eqIfPresent(LazadaWholesalePriceDO::getProductId, reqVO.getProductId())
                .eqIfPresent(LazadaWholesalePriceDO::getDeleted, reqVO.getDeleted()));
    }
}
