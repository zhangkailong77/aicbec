package com.srwasu.module.amazon.dal.mysql.notices;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.amazon.controller.admin.notices.vo.NoticesPageReqVO;
import com.srwasu.module.amazon.dal.dataobject.notices.NoticesDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 公告 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface NoticesMapper extends BaseMapperX<NoticesDO> {

    default PageResult<NoticesDO> selectPage(NoticesPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<NoticesDO>()
                .eqIfPresent(NoticesDO::getTitle, reqVO.getTitle())
                .eqIfPresent(NoticesDO::getEnable, reqVO.getEnable())
                .eqIfPresent(NoticesDO::getContent, reqVO.getContent())
                .betweenIfPresent(NoticesDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(NoticesDO::getId));
    }

}
