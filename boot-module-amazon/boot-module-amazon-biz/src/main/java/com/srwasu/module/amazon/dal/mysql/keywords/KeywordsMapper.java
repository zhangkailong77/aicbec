package com.srwasu.module.amazon.dal.mysql.keywords;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.amazon.controller.admin.keywords.vo.KeywordsPageReqVO;
import com.srwasu.module.amazon.dal.dataobject.keywords.KeywordsDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 关键词 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface KeywordsMapper extends BaseMapperX<KeywordsDO> {

    default PageResult<KeywordsDO> selectPage(KeywordsPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<KeywordsDO>()
                .eqIfPresent(KeywordsDO::getType, reqVO.getType())
                .eqIfPresent(KeywordsDO::getKeyword, reqVO.getKeyword())
                .eqIfPresent(KeywordsDO::getRefAdvertiseId, reqVO.getRefAdvertiseId())
                .betweenIfPresent(KeywordsDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(KeywordsDO::getId));
    }

}
