package com.srwasu.module.aliexpress.service.coupon;

import java.util.*;
import com.srwasu.module.aliexpress.controller.admin.account.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.account.SysAccountDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

import javax.validation.Valid;

/**
 * 速卖通-系统账户 Service 接口
 *
 * @author BOOT源码
 */
public interface SysAccountService {

    /**
     * 创建速卖通-系统账户
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createSysAccount(@Valid SysAccountSaveReqVO createReqVO);

    /**
     * 更新速卖通-系统账户
     *
     * @param updateReqVO 更新信息
     */
    void updateSysAccount(@Valid SysAccountSaveReqVO updateReqVO);

    /**
     * 删除速卖通-系统账户
     *
     * @param id 编号
     */
    void deleteSysAccount(Long id);

    /**
     * 获得速卖通-系统账户
     *
     * @param id 编号
     * @return 速卖通-系统账户
     */
    SysAccountDO getSysAccount(Long id);

    /**
     * 获得速卖通-系统账户分页
     *
     * @param pageReqVO 分页查询
     * @return 速卖通-系统账户分页
     */
    PageResult<SysAccountDO> getSysAccountPage(SysAccountPageReqVO pageReqVO);

}