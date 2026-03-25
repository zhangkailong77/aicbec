package com.srwasu.module.race.dal.mysql.notices;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.race.controller.admin.notices.vo.RaceNoticesPageReqVO;
import com.srwasu.module.race.dal.dataobject.notices.RaceNoticesDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 通知公告 Mapper
 *
 * @author 评委2
 */
@Mapper
public interface RaceNoticesMapper extends BaseMapperX<RaceNoticesDO> {

    default PageResult<RaceNoticesDO> selectPage(RaceNoticesPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<RaceNoticesDO>()
                .likeIfPresent(RaceNoticesDO::getName, reqVO.getName())
                .eqIfPresent(RaceNoticesDO::getContent, reqVO.getContent())
                .betweenIfPresent(RaceNoticesDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(RaceNoticesDO::getId));
    }

}