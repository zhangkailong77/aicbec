package com.srwasu.module.amazon.dal.mysql.taxinfo;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.amazon.controller.admin.taxinfo.vo.TaxInfoPageReqVO;
import com.srwasu.module.amazon.dal.dataobject.taxinfo.TaxInfoDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 税务信息 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface TaxInfoMapper extends BaseMapperX<TaxInfoDO> {

    default PageResult<TaxInfoDO> selectPage(TaxInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TaxInfoDO>()
                .eqIfPresent(TaxInfoDO::getIsRfc, reqVO.getIsRfc())
                .eqIfPresent(TaxInfoDO::getRfcCode, reqVO.getRfcCode())
                .likeIfPresent(TaxInfoDO::getLegalName, reqVO.getLegalName())
                .eqIfPresent(TaxInfoDO::getCountry, reqVO.getCountry())
                .eqIfPresent(TaxInfoDO::getProvince, reqVO.getProvince())
                .eqIfPresent(TaxInfoDO::getCity, reqVO.getCity())
                .eqIfPresent(TaxInfoDO::getAddress, reqVO.getAddress())
                .eqIfPresent(TaxInfoDO::getAddress2, reqVO.getAddress2())
                .eqIfPresent(TaxInfoDO::getPostcode, reqVO.getPostcode())
                .betweenIfPresent(TaxInfoDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TaxInfoDO::getId));
    }

}
