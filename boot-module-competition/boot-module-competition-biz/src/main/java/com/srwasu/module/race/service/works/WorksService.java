package com.srwasu.module.race.service.works;

import java.util.*;
import javax.validation.Valid;
import com.srwasu.module.race.controller.admin.works.vo.*;
import com.srwasu.module.race.dal.dataobject.works.WorksDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

/**
 * 作品 Service 接口
 *
 * @author 评委2
 */
public interface WorksService {

    /**
     * 创建作品
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createWorks(@Valid WorksSaveReqVO createReqVO);

    /**
     * 更新作品
     *
     * @param updateReqVO 更新信息
     */
    void updateWorks(@Valid WorksSaveReqVO updateReqVO);

    /**
     * 删除作品
     *
     * @param id 编号
     */
    void deleteWorks(Integer id);

    /**
     * 获得作品
     *
     * @param id 编号
     * @return 作品
     */
    WorksDO getWorks(Integer id);

    /**
     * 获得作品分页
     *
     * @param pageReqVO 分页查询
     * @return 作品分页
     */
    PageResult<WorksDO> getWorksPage(WorksPageReqVO pageReqVO);

}