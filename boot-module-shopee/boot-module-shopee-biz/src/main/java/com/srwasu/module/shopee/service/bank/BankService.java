package com.srwasu.module.shopee.service.bank;

import java.util.*;
import javax.validation.Valid;
import com.srwasu.module.shopee.controller.admin.bank.vo.*;
import com.srwasu.module.shopee.dal.dataobject.bank.BankDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

/**
 * shopee-银行账户 Service 接口
 *
 * @author 管理员账号
 */
public interface BankService {

    /**
     * 创建shopee-银行账户
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createBank(@Valid BankSaveReqVO createReqVO);

    /**
     * 更新shopee-银行账户
     *
     * @param updateReqVO 更新信息
     */
    void updateBank(@Valid BankSaveReqVO updateReqVO);

    /**
     * 删除shopee-银行账户
     *
     * @param id 编号
     */
    void deleteBank(Long id);

    /**
     * 获得shopee-银行账户
     *
     * @param id 编号
     * @return shopee-银行账户
     */
    BankDO getBank(Long id);

    /**
     * 获得shopee-银行账户分页
     *
     * @param pageReqVO 分页查询
     * @return shopee-银行账户分页
     */
    PageResult<BankDO> getBankPage(BankPageReqVO pageReqVO);

    List<BankDO> getBankData(long sid);
}