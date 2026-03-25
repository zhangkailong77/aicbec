package com.srwasu.module.race.service.notices;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.race.controller.admin.notices.vo.RaceNoticesPageReqVO;
import com.srwasu.module.race.controller.admin.notices.vo.RaceNoticesSaveReqVO;
import com.srwasu.module.race.dal.dataobject.notices.RaceNoticesDO;

import javax.validation.Valid;

/**
 * 通知公告 Service 接口
 *
 * @author 评委2
 */
public interface RaceNoticesService {

    /**
     * 创建通知公告
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createNotices(@Valid RaceNoticesSaveReqVO createReqVO);

    /**
     * 更新通知公告
     *
     * @param updateReqVO 更新信息
     */
    void updateNotices(@Valid RaceNoticesSaveReqVO updateReqVO);

    /**
     * 删除通知公告
     *
     * @param id 编号
     */
    void deleteNotices(Integer id);

    /**
     * 获得通知公告
     *
     * @param id 编号
     * @return 通知公告
     */
    RaceNoticesDO getNotices(Integer id);

    /**
     * 获得通知公告分页
     *
     * @param pageReqVO 分页查询
     * @return 通知公告分页
     */
    PageResult<RaceNoticesDO> getNoticesPage(RaceNoticesPageReqVO pageReqVO);

}