package com.srwasu.module.amazon.service.notices;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.amazon.controller.admin.notices.vo.NoticesPageReqVO;
import com.srwasu.module.amazon.controller.admin.notices.vo.NoticesSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.notices.NoticesDO;

import javax.validation.Valid;

/**
 * 公告 Service 接口
 *
 * @author BOOT源码
 */
public interface NoticesService {

    /**
     * 创建公告
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createNotices(@Valid NoticesSaveReqVO createReqVO);

    /**
     * 更新公告
     *
     * @param updateReqVO 更新信息
     */
    void updateNotices(@Valid NoticesSaveReqVO updateReqVO);

    /**
     * 删除公告
     *
     * @param id 编号
     */
    void deleteNotices(Integer id);

    /**
     * 获得公告
     *
     * @param id 编号
     * @return 公告
     */
    NoticesDO getNotices(Integer id);

    /**
     * 获得公告分页
     *
     * @param pageReqVO 分页查询
     * @return 公告分页
     */
    PageResult<NoticesDO> getNoticesPage(NoticesPageReqVO pageReqVO);

}
