package com.srwasu.module.system.service.logger;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.system.api.logger.dto.OperateLogCreateReqDTO;
import com.srwasu.module.system.controller.admin.logger.vo.operatelog.OperateLogPageReqVO;
import com.srwasu.module.system.dal.dataobject.logger.OperateLogDO;

/**
 * 操作日志 Service 接口
 *
 * @author BOOT源码
 */
public interface OperateLogService {

    /**
     * 记录操作日志
     *
     * @param createReqDTO 操作日志请求
     */
    void createOperateLog(OperateLogCreateReqDTO createReqDTO);

    /**
     * 获得操作日志分页列表
     *
     * @param pageReqVO 分页条件
     * @return 操作日志分页列表
     */
    PageResult<OperateLogDO> getOperateLogPage(OperateLogPageReqVO pageReqVO);

}
