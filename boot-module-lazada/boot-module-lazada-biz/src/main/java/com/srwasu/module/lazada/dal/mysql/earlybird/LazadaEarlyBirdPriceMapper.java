package com.srwasu.module.lazada.dal.mysql.earlybird;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.lazada.controller.admin.earlybird.vo.EarlyBirdPricePageReqVO;
import com.srwasu.module.lazada.dal.dataobject.earlybird.LazadaEarlyBirdPriceDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 早鸟价活动 Mapper
 */
@Mapper
public interface LazadaEarlyBirdPriceMapper extends BaseMapperX<LazadaEarlyBirdPriceDO> {

    default PageResult<LazadaEarlyBirdPriceDO> selectPage(EarlyBirdPricePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<LazadaEarlyBirdPriceDO>()
                .eqIfPresent(LazadaEarlyBirdPriceDO::getSId, reqVO.getSId())
                .eqIfPresent(LazadaEarlyBirdPriceDO::getProductId, reqVO.getProductId())
                .betweenIfPresent(LazadaEarlyBirdPriceDO::getCreateTime,
                        reqVO.getCreateTime() != null && reqVO.getCreateTime().length == 2
                                ? reqVO.getCreateTime()[0] : null,
                        reqVO.getCreateTime() != null && reqVO.getCreateTime().length == 2
                                ? reqVO.getCreateTime()[1] : null)
                .orderByDesc(LazadaEarlyBirdPriceDO::getId));
    }

}
