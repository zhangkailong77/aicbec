package com.srwasu.module.race.service.counts;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.race.controller.admin.counts.vo.CountsPageReqVO;
import com.srwasu.module.race.controller.admin.counts.vo.CountsSaveReqVO;
import com.srwasu.module.race.dal.dataobject.counts.CountsDO;

import javax.validation.Valid;
import java.util.List;
import java.util.Map;

/**
 * 参赛选手练习时间 Service 接口
 *
 * @author 管理员账号
 */
public interface CountsService {

    List<Map<String,Long>> get1();
    List<Map<String, Long>> get2();
    /**
     * 创建参赛选手练习时间
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createCounts(@Valid CountsSaveReqVO createReqVO);

    /**
     * 更新参赛选手练习时间
     *
     * @param updateReqVO 更新信息
     */
    void updateCounts(@Valid CountsSaveReqVO updateReqVO);

    /**
     * 删除参赛选手练习时间
     *
     * @param id 编号
     */
    void deleteCounts(Integer id);

    /**
     * 获得参赛选手练习时间
     *
     * @param id 编号
     * @return 参赛选手练习时间
     */
    CountsDO getCounts(Integer id);

    /**
     * 获得参赛选手练习时间分页
     *
     * @param pageReqVO 分页查询
     * @return 参赛选手练习时间分页
     */
    PageResult<CountsDO> getCountsPage(CountsPageReqVO pageReqVO);

}