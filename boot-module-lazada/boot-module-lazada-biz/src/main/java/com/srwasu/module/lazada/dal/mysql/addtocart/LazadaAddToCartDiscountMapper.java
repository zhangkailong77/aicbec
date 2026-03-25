package com.srwasu.module.lazada.dal.mysql.addtocart;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.lazada.dal.dataobject.addtocart.LazadaAddToCartDiscountDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.lazada.controller.admin.addtocart.vo.AddToCartDiscountPageReqVO;

/**
 * lazada加购优惠 Mapper
 */
@Mapper
public interface LazadaAddToCartDiscountMapper extends BaseMapperX<LazadaAddToCartDiscountDO> {

    default PageResult<LazadaAddToCartDiscountDO> selectPage(AddToCartDiscountPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<LazadaAddToCartDiscountDO>()
                .eqIfPresent(LazadaAddToCartDiscountDO::getName, reqVO.getName())
                .betweenIfPresent(LazadaAddToCartDiscountDO::getUseBeginTime,
                        reqVO.getUseBeginTime() != null && reqVO.getUseBeginTime().length == 2
                                ? reqVO.getUseBeginTime()[0] : null,
                        reqVO.getUseBeginTime() != null && reqVO.getUseBeginTime().length == 2
                                ? reqVO.getUseBeginTime()[1] : null)
                .betweenIfPresent(LazadaAddToCartDiscountDO::getUseEndTime,
                        reqVO.getUseEndTime() != null && reqVO.getUseEndTime().length == 2
                                ? reqVO.getUseEndTime()[0] : null,
                        reqVO.getUseEndTime() != null && reqVO.getUseEndTime().length == 2
                                ? reqVO.getUseEndTime()[1] : null)
                .eqIfPresent(LazadaAddToCartDiscountDO::getSelectedProductId, reqVO.getSelectedProductId())
                .eqIfPresent(LazadaAddToCartDiscountDO::getDeleted, reqVO.getDeleted())
                .eqIfPresent(LazadaAddToCartDiscountDO::getSId, reqVO.getSId()));
    }
}
