package com.srwasu.module.b2b.dal.mysql.rfqkeywords;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.b2b.dal.dataobject.rfqkeywords.RfqKeywordsDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.b2b.controller.admin.rfqkeywords.vo.*;

/**
 * RFQ-个人定制关键词和商机订阅 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface RfqKeywordsMapper extends BaseMapperX<RfqKeywordsDO> {

    default PageResult<RfqKeywordsDO> selectPage(RfqKeywordsPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<RfqKeywordsDO>()
                .eqIfPresent(RfqKeywordsDO::getType, reqVO.getType())
                .eqIfPresent(RfqKeywordsDO::getValue, reqVO.getValue())
                .eqIfPresent(RfqKeywordsDO::getUserId, reqVO.getUserId())
                .betweenIfPresent(RfqKeywordsDO::getCreateDate, reqVO.getCreateDate())
                .betweenIfPresent(RfqKeywordsDO::getUpdateDate, reqVO.getUpdateDate())
                .orderByDesc(RfqKeywordsDO::getId));
    }

}