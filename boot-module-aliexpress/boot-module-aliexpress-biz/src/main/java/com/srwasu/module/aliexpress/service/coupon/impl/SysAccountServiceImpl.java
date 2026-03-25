package com.srwasu.module.aliexpress.service.coupon.impl;

import com.srwasu.module.aliexpress.service.coupon.SysAccountService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import com.srwasu.module.aliexpress.controller.admin.account.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.account.SysAccountDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.aliexpress.dal.mysql.account.SysAccountMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.aliexpress.enums.ErrorCodeConstants.*;

/**
 * 速卖通-系统账户 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class SysAccountServiceImpl implements SysAccountService {

    @Resource
    private SysAccountMapper sysAccountMapper;

    @Override
    public Long createSysAccount(SysAccountSaveReqVO createReqVO) {
        // 插入
        SysAccountDO sysAccount = BeanUtils.toBean(createReqVO, SysAccountDO.class);
        sysAccountMapper.insert(sysAccount);
        // 返回
        return sysAccount.getId();
    }

    @Override
    public void updateSysAccount(SysAccountSaveReqVO updateReqVO) {
        // 校验存在
        validateSysAccountExists(updateReqVO.getId());
        // 更新
        SysAccountDO updateObj = BeanUtils.toBean(updateReqVO, SysAccountDO.class);
        sysAccountMapper.updateById(updateObj);
    }

    @Override
    public void deleteSysAccount(Long id) {
        // 校验存在
        validateSysAccountExists(id);
        // 删除
        sysAccountMapper.deleteById(id);
    }

    private void validateSysAccountExists(Long id) {
        if (sysAccountMapper.selectById(id) == null) {
            throw exception(SYS_ACCOUNT_NOT_EXISTS);
        }
    }

    @Override
    public SysAccountDO getSysAccount(Long id) {
        return sysAccountMapper.selectById(id);
    }

    @Override
    public PageResult<SysAccountDO> getSysAccountPage(SysAccountPageReqVO pageReqVO) {
        return sysAccountMapper.selectPage(pageReqVO);
    }

}