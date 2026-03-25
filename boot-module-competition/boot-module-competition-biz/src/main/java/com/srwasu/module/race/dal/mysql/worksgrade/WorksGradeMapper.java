package com.srwasu.module.race.dal.mysql.worksgrade;

import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.race.dal.dataobject.worksgrade.WorksGradeDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 作品评分表	 Mapper
 *
 * @author 评委2
 */
@Mapper
public interface WorksGradeMapper extends BaseMapperX<WorksGradeDO> {
    @Select("SELECT race_works_grade.team_id from race_works_grade,race_works WHERE  race_works.schedule_id=#{sId} and race_works_grade.work_id=race_works.id")
    List<Integer> getD(@Param("sId") Integer sId);
    @Select("SELECT race_works_grade.* from race_works_grade,race_works WHERE race_works_grade.team_id=#{tId} and race_works.schedule_id=#{sId} and race_works_grade.work_id=race_works.id")
    WorksGradeDO getB(@Param("tId") Integer tId,@Param("sId") Integer sId);
    @Select("SELECT race_works_grade.* from race_works_grade,race_works WHERE race_works_grade.jury_id=#{jId} and race_works.schedule_id=#{sId} and race_works_grade.work_id=race_works.id")
    List<WorksGradeDO> getZ(@Param("jId") Integer jId,@Param("sId") Integer sId);
    @Select("select race_works_grade.* from race_works,race_works_grade WHERE race_works.schedule_id=#{sId} and race_works_grade.work_id=race_works.id and race_works_grade.jury_id=#{jId}")
    List<WorksGradeDO> getA(@Param("sId") Integer sId,@Param("jId") Integer jId);
    @Select("SELECT race_works_grade.* from race_works, race_works_grade where race_works.schedule_id=#{sId} AND race_works_grade.work_id=race_works.id")
    List<WorksGradeDO> selectP(@Param("sId") Integer sId);
    @Select("SELECT race_works_grade.* from race_works, race_works_grade where race_works.schedule_id=#{sId} AND race_works_grade.work_id=race_works.id and race_works_grade.team_id=#{tId}")
    List<WorksGradeDO> selectJ(@Param("sId") Integer sId,@Param("tId") Integer tId);
    @Select("SELECT race_works_grade.* from race_works, race_works_grade where race_works.schedule_id=#{sId} AND race_works_grade.work_id=race_works.id and race_works_grade.team_id=#{tId} and race_works_grade.type=0")
    List<WorksGradeDO> selectPdf(@Param("sId") Integer sId,@Param("tId") Integer tId);
    @Select("SELECT race_works_grade.* from race_works, race_works_grade where race_works.schedule_id=#{sId} AND race_works_grade.work_id=race_works.id and race_works_grade.team_id=#{tId} and race_works_grade.type=1")
    List<WorksGradeDO> selectT(@Param("sId") Integer sId,@Param("tId") Integer tId);
    @Select("SELECT race_works_grade.id, race_works_grade.jury_id, AVG(grade) AS grade FROM race_works, race_works_grade where race_works.schedule_id=#{sId} AND race_works_grade.work_id=race_works.id and race_works_grade.team_id=#{tId} GROUP BY race_works_grade.jury_id;")
    List<WorksGradeDO> selectC(@Param("sId") Integer sId,@Param("tId") Integer tId);

    @Select("SELECT * from race_works,race_works_grade WHERE race_works.schedule_id=#{sId} and race_works_grade.jury_id=#{jId} and race_works.id=race_works_grade.work_id")
    List<WorksGradeDO> selectB(@Param("sId") Integer sId,@Param("jId") Integer jId);



//    default PageResult<WorksGradeDO> selectPage(WorksGradePageReqVO reqVO) {
//        return selectPage(reqVO, new LambdaQueryWrapperX<WorksGradeDO>()
//                .eqIfPresent(WorksGradeDO::getWorkId, reqVO.getWorkId())
//                .likeIfPresent(WorksGradeDO::getName, reqVO.getName())
//                .eqIfPresent(WorksGradeDO::getTeamId, reqVO.getTeamId())
//                .likeIfPresent(WorksGradeDO::getTeamName, reqVO.getTeamName())
//                .eqIfPresent(WorksGradeDO::getType, reqVO.getType())
//                .eqIfPresent(WorksGradeDO::getGrade, reqVO.getGrade())
//                .eqIfPresent(WorksGradeDO::getJuryId, reqVO.getJuryId())
//                .betweenIfPresent(WorksGradeDO::getCreateTime, reqVO.getCreateTime())
//                .orderByDesc(WorksGradeDO::getId));
//    }



}