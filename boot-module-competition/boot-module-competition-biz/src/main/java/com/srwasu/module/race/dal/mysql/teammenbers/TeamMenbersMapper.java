package com.srwasu.module.race.dal.mysql.teammenbers;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.race.controller.admin.teammenbers.vo.TeamMenbersPageReqVO;
import com.srwasu.module.race.dal.dataobject.teammenbers.TeamMenbersDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 参赛队员团队关联表	 Mapper
 *
 * @author 评委2
 */
@Mapper
public interface TeamMenbersMapper extends BaseMapperX<TeamMenbersDO> {

    default PageResult<TeamMenbersDO> selectPage(TeamMenbersPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TeamMenbersDO>()
                .eqIfPresent(TeamMenbersDO::getTid, reqVO.getTid())
                .eqIfPresent(TeamMenbersDO::getUid, reqVO.getUid())
                .eqIfPresent(TeamMenbersDO::getPhone, reqVO.getPhone())
                .eqIfPresent(TeamMenbersDO::getNickname, reqVO.getNickname())
                .eqIfPresent(TeamMenbersDO::getClasses, reqVO.getClasses())
                .betweenIfPresent(TeamMenbersDO::getCreateTime, reqVO.getCreateTime()));
//                .orderByDesc(TeamMenbersDO::getId))

    }

}