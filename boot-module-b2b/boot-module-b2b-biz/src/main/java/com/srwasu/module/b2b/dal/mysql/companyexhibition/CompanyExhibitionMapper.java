package com.srwasu.module.b2b.dal.mysql.companyexhibition;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.b2b.dal.dataobject.companyexhibition.CompanyExhibitionDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.b2b.controller.admin.companyexhibition.vo.*;

/**
 * 公司展会 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface CompanyExhibitionMapper extends BaseMapperX<CompanyExhibitionDO> {

    default PageResult<CompanyExhibitionDO> selectPage(CompanyExhibitionPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CompanyExhibitionDO>()
                .eqIfPresent(CompanyExhibitionDO::getComid, reqVO.getComid())
                .likeIfPresent(CompanyExhibitionDO::getExhibitionName, reqVO.getExhibitionName())
                .eqIfPresent(CompanyExhibitionDO::getExhibitionYear, reqVO.getExhibitionYear())
                .eqIfPresent(CompanyExhibitionDO::getExhibitionMonth, reqVO.getExhibitionMonth())
                .eqIfPresent(CompanyExhibitionDO::getExhibitionCountry, reqVO.getExhibitionCountry())
                .eqIfPresent(CompanyExhibitionDO::getExhibitionContent, reqVO.getExhibitionContent())
                .eqIfPresent(CompanyExhibitionDO::getExhibitionImg, reqVO.getExhibitionImg())
                .betweenIfPresent(CompanyExhibitionDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CompanyExhibitionDO::getId));
    }

}