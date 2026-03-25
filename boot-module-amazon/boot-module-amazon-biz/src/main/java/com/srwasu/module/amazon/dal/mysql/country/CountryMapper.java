package com.srwasu.module.amazon.dal.mysql.country;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.amazon.controller.admin.country.vo.CountryPageReqVO;
import com.srwasu.module.amazon.dal.dataobject.country.CountryDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 国家列 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface CountryMapper extends BaseMapperX<CountryDO> {

    default PageResult<CountryDO> selectPage(CountryPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CountryDO>()
                .likeIfPresent(CountryDO::getCountryName, reqVO.getCountryName())
                .eqIfPresent(CountryDO::getCountryImg, reqVO.getCountryImg())
                .betweenIfPresent(CountryDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CountryDO::getId));
    }

}