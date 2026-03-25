package com.srwasu.module.amazon.dal.mysql.attributes;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.amazon.controller.admin.attributes.vo.AttributesPageReqVO;
import com.srwasu.module.amazon.dal.dataobject.attributes.AttributesDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 商品自定义属性 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface AttributesMapper extends BaseMapperX<AttributesDO> {

    default PageResult<AttributesDO> selectPage(AttributesPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AttributesDO>()
                .eqIfPresent(AttributesDO::getSpuId, reqVO.getSpuId())
                .eqIfPresent(AttributesDO::getAttribute, reqVO.getAttribute())
                .eqIfPresent(AttributesDO::getAttributeValue, reqVO.getAttributeValue())
                .eqIfPresent(AttributesDO::getIsCustom, reqVO.getIsCustom())
                .orderByDesc(AttributesDO::getId));
    }

}
