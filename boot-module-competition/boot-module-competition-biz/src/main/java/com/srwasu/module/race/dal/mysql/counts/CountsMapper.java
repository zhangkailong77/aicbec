package com.srwasu.module.race.dal.mysql.counts;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.race.controller.admin.counts.vo.CountsPageReqVO;
import com.srwasu.module.race.dal.dataobject.counts.CountsDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

/**
 * 参赛选手练习时间 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface CountsMapper extends BaseMapperX<CountsDO> {
    List<Map<String, Long>> getRaceCountsByMonth();
    List<Map<String, Long>> getRaceCountsByDay();
    default PageResult<CountsDO> selectPage(CountsPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CountsDO>()
                .eqIfPresent(CountsDO::getAcount, reqVO.getAcount())
                .betweenIfPresent(CountsDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CountsDO::getId));
    }

}