package com.srwasu.module.b2b.dal.mysql.freighttemplate;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.b2b.dal.dataobject.freighttemplate.B2BFreightTemplateDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.b2b.controller.admin.freighttemplate.vo.*;

/**
 * b2b-运费模板 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface B2BFreightTemplateMapper extends BaseMapperX<B2BFreightTemplateDO> {

    default PageResult<B2BFreightTemplateDO> selectPage(B2BFreightTemplatePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<B2BFreightTemplateDO>()
                .likeIfPresent(B2BFreightTemplateDO::getTempleteName, reqVO.getTempleteName())
                .eqIfPresent(B2BFreightTemplateDO::getShippingLocation, reqVO.getShippingLocation())
                .eqIfPresent(B2BFreightTemplateDO::getShippingCode, reqVO.getShippingCode())
                .eqIfPresent(B2BFreightTemplateDO::getSolution, reqVO.getSolution())
                .eqIfPresent(B2BFreightTemplateDO::getRate, reqVO.getRate())
                .eqIfPresent(B2BFreightTemplateDO::getCreator, reqVO.getCreator())
                .orderByDesc(B2BFreightTemplateDO::getId));
    }

}