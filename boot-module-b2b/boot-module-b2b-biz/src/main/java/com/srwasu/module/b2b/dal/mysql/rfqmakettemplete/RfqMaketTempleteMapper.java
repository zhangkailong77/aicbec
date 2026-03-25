package com.srwasu.module.b2b.dal.mysql.rfqmakettemplete;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.b2b.dal.dataobject.rfqmakettemplete.RfqMaketTempleteDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.b2b.controller.admin.rfqmakettemplete.vo.*;

/**
 * b2b-rfq市场模板 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface RfqMaketTempleteMapper extends BaseMapperX<RfqMaketTempleteDO> {

    default PageResult<RfqMaketTempleteDO> selectPage(RfqMaketTempletePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<RfqMaketTempleteDO>()
                .eqIfPresent(RfqMaketTempleteDO::getProductPriceInfoId, reqVO.getProductPriceInfoId())
                .eqIfPresent(RfqMaketTempleteDO::getProvideFlag, reqVO.getProvideFlag())
                .eqIfPresent(RfqMaketTempleteDO::getMessage, reqVO.getMessage())
                .eqIfPresent(RfqMaketTempleteDO::getProvideFreeFlag, reqVO.getProvideFreeFlag())
                .eqIfPresent(RfqMaketTempleteDO::getFreightPayer, reqVO.getFreightPayer())
                .eqIfPresent(RfqMaketTempleteDO::getDays, reqVO.getDays())
                .eqIfPresent(RfqMaketTempleteDO::getAddedServicesFlag, reqVO.getAddedServicesFlag())
                .eqIfPresent(RfqMaketTempleteDO::getCreateUser, reqVO.getCreateUser())
                .orderByDesc(RfqMaketTempleteDO::getId));
    }

}