package com.srwasu.module.b2b.dal.mysql.inquiry;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.b2b.dal.dataobject.inquiry.InquiryDO;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.b2b.controller.admin.inquiry.vo.*;

/**
 * b2b-询盘数据 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface InquiryMapper extends BaseMapperX<InquiryDO> {

    default PageResult<InquiryDO> selectPage(InquiryPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<InquiryDO>()
                .eqIfPresent(InquiryDO::getInquiryNum, reqVO.getInquiryNum())
                .likeIfPresent(InquiryDO::getCountryName, reqVO.getCountryName())
                .eqIfPresent(InquiryDO::getHeadPersonId, reqVO.getHeadPersonId())
                .eqIfPresent(InquiryDO::getFlags, reqVO.getFlags())
                .eqIfPresent(InquiryDO::getSellMessage, reqVO.getSellMessage())
                .eqIfPresent(InquiryDO::getStatus, reqVO.getStatus())
                .eqIfPresent(InquiryDO::getGroupId, reqVO.getGroupId())
                .betweenIfPresent(InquiryDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(InquiryDO::getCreator, reqVO.getCreator())
                );
    }

}