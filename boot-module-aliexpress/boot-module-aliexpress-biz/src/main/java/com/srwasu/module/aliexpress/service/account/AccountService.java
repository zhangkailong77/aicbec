package com.srwasu.module.aliexpress.service.account;

import java.util.*;
import com.srwasu.module.aliexpress.controller.admin.account.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.account.AccountDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

import javax.validation.Valid;

/**
 * 速卖通-银行账户 Service 接口
 *
 * @author BOOT源码
 */
public interface AccountService {

    /**
     * 创建速卖通-银行账户
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createAccount(@Valid AccountSaveReqVO createReqVO);

    /**
     * 更新速卖通-银行账户
     *
     * @param updateReqVO 更新信息
     */
    void updateAccount(@Valid AccountSaveReqVO updateReqVO);

    /**
     * 删除速卖通-银行账户
     *
     * @param id 编号
     */
    void deleteAccount(Long id);

    /**
     * 获得速卖通-银行账户
     *
     * @param id 编号
     * @return 速卖通-银行账户
     */
    AccountDO getAccount(Long id);

    /**
     * 获得速卖通-银行账户分页
     *
     * @param pageReqVO 分页查询
     * @return 速卖通-银行账户分页
     */
    PageResult<AccountDO> getAccountPage(AccountPageReqVO pageReqVO);

    /**
     * 获取当前用户账户总览
     * @return
     */
    List<AccountOverviewRespVO> getMyAccount() throws InterruptedException;

    List<AccountDO> getAccountList(String accountType);

    Boolean accountWithdraw(String id, String amount);
}