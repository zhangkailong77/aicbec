package com.srwasu.module.race.service.worksgrade;

import java.util.*;
import javax.validation.Valid;
import com.srwasu.module.race.controller.admin.worksgrade.vo.*;
import com.srwasu.module.race.dal.dataobject.worksgrade.WorksGradeDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

/**
 * 作品评分表	 Service 接口
 *
 * @author 评委2
 */
public interface WorksGradeService {

    /**
     * 创建作品评分表	
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createWorksGrade(@Valid WorksGradeSaveReqVO createReqVO);

    /**
     * 更新作品评分表	
     *
     * @param updateReqVO 更新信息
     */
    Boolean updateWorksGrade(@Valid WorksGradeSaveReqVO updateReqVO);

    /**
     * 删除作品评分表	
     *
     * @param id 编号
     */
    void deleteWorksGrade(Integer id);

    /**
     * 获得作品评分表	
     *
     * @param id 编号
     * @return 作品评分表	
     */
    WorksGradeDO getWorksGrade(Integer id);

    /**
     * 获得作品评分表	分页
     *
     * @param pageReqVO 分页查询
     * @return 作品评分表	分页
     */
    PageResult<WorksGradeDO> getWorksGradePage(WorksGradePageReqVO pageReqVO);

    PageResult<WorksGradeDO> getTeamsWorksGradePage(WorksGradePageReqVO pageReqVO);
}