package com.srwasu.module.aliexpress.service.account.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.srwasu.framework.common.enums.CommonStatusEnum;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.aliexpress.dal.mysql.sellerinfo.SellerInfoMapper;
import com.srwasu.module.aliexpress.enums.DictTypeConstants;
import com.srwasu.module.aliexpress.service.account.AccountService;
import com.srwasu.module.system.api.user.AdminUserApi;
import com.srwasu.module.system.api.user.dto.AdminUserRespDTO;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.stream.Collectors;

import com.srwasu.module.aliexpress.controller.admin.account.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.account.AccountDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.aliexpress.dal.mysql.account.AccountMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.aliexpress.enums.ErrorCodeConstants.*;

/**
 * 速卖通-银行账户 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class AccountServiceImpl implements AccountService {

    @Resource
    private AccountMapper accountMapper;

    @Resource
    private AdminUserApi userApi;
    @Resource
    private SellerInfoMapper sellerInfoMapper;
    // 初始化账户金额为1000元
    private final static BigDecimal INIT_AMOUNT = new BigDecimal(1000);

    @Override
    public Long createAccount(AccountSaveReqVO createReqVO) {
        // 插入
        AccountDO account = BeanUtils.toBean(createReqVO, AccountDO.class);
        AdminUserRespDTO user = userApi.getUser(SecurityFrameworkUtils.getLoginUserId());
        // 默认是当前登录用户
        if (user.getDeptId()!=101){
            account.setTeamId(sellerInfoMapper.selectTeamId(user.getId()));
        }
        account.setCreator(user.getId().toString());
        checkData(account, Boolean.FALSE);
        account.setTotalAmount(INIT_AMOUNT);
        account.setFreezeAmount(BigDecimal.ZERO);
        account.setUsableAmount(INIT_AMOUNT);
        account.setCreateName(user.getNickname());
        accountMapper.insert(account);
        // 返回
        return account.getId();
    }

    private void checkData(AccountDO account, Boolean isUpdate) {
        String swiftCode = account.getSwiftCode();
        String bankAccount = account.getBankAccount();
        Long count = accountMapper.selectCount(Wrappers.<AccountDO>lambdaQuery()
                .eq(AccountDO::getDeleted, DictTypeConstants.ZERO)
                .eq(AccountDO::getCreator, account.getCreator())
                // 如果是修改先排除当前账户再查重
                .and(isUpdate, lambdaQuery -> lambdaQuery.ne(AccountDO::getId, account.getId()))
                .and(lambdaQuery -> lambdaQuery.eq(AccountDO::getSwiftCode, swiftCode).or().eq(AccountDO::getBankAccount, bankAccount))
        );
        if (!Long.valueOf(0).equals(count)) {
            throw exception(BANK_ACCOUNT_EXIST);
        }
    }

    @Override
    public void updateAccount(AccountSaveReqVO updateReqVO) {
        // 校验存在
        validateAccountExists(updateReqVO.getId());
        // 更新
        AccountDO updateObj = BeanUtils.toBean(updateReqVO, AccountDO.class);
        updateObj.setCreator(SecurityFrameworkUtils.getLoginUserId().toString());
        checkData(updateObj, Boolean.TRUE);
        accountMapper.updateById(updateObj);
    }

    @Override
    public void deleteAccount(Long id) {
        // 校验存在
        validateAccountExists(id);
        // 删除
        accountMapper.deleteById(id);
    }

    private void validateAccountExists(Long id) {
        if (accountMapper.selectById(id) == null) {
            throw exception(ACCOUNT_NOT_EXISTS);
        }
    }

    @Override
    public AccountDO getAccount(Long id) {
        return accountMapper.selectById(id);
    }

    @Override
    public PageResult<AccountDO> getAccountPage(AccountPageReqVO pageReqVO) {
        AdminUserRespDTO user = userApi.getUser(SecurityFrameworkUtils.getLoginUserId());
        if (user.getDeptId()==101){
            pageReqVO.setCreator(user.getId());
        }else {
            Date startTime = sellerInfoMapper.getStartTimeByUid(user.getId());
            if (startTime!=null) {
                pageReqVO.setStartTime(startTime);
            }
            pageReqVO.setTeamId(sellerInfoMapper.selectTeamId(user.getId()));
        }
        return accountMapper.selectPage(pageReqVO);
    }

    @Override
    public List<AccountOverviewRespVO> getMyAccount() throws InterruptedException {
        AdminUserRespDTO user = userApi.getUser(SecurityFrameworkUtils.getLoginUserId());
        List<AccountOverviewRespVO> vos = new ArrayList<AccountOverviewRespVO>(2);
        AccountOverviewRespVO cnh = new AccountOverviewRespVO(1);
        AccountOverviewRespVO eng = new AccountOverviewRespVO(2);
        List<AccountDO> accountDOS;
        if (user.getDeptId()==101){
            accountDOS = accountMapper.selectList(Wrappers.<AccountDO>lambdaQuery().eq(AccountDO::getCreator, user.getId()).eq(AccountDO::getDeleted, DictTypeConstants.ZERO));
        }else {
            accountDOS = accountMapper.selectList(Wrappers.<AccountDO>lambdaQuery().eq(AccountDO::getTeamId,sellerInfoMapper.selectTeamId(user.getId())) .eq(AccountDO::getDeleted, DictTypeConstants.ZERO));
        }
        if (CollectionUtils.isEmpty(accountDOS)) {
            vos.add(cnh);
            vos.add(eng);
            return vos;
        }
        Map<Integer, List<AccountDO>> accountTypeList = accountDOS.stream().collect(Collectors.groupingBy(AccountDO::getAccountType));
        List<AccountDO> rmbs = accountTypeList.getOrDefault(Integer.valueOf(1), new ArrayList<>());
        List<AccountDO> usds = accountTypeList.getOrDefault(Integer.valueOf(2), new ArrayList<>());
        cnh.setTotal(rmbs.stream().map(AccountDO::getTotalAmount).reduce(BigDecimal.ZERO, BigDecimal::add));
        cnh.setFreeze(rmbs.stream().map(AccountDO::getFreezeAmount).reduce(BigDecimal.ZERO, BigDecimal::add));
        cnh.setUsable(rmbs.stream().map(AccountDO::getUsableAmount).reduce(BigDecimal.ZERO, BigDecimal::add));
        cnh.setCount(rmbs.size());
        eng.setTotal(usds.stream().map(AccountDO::getTotalAmount).reduce(BigDecimal.ZERO, BigDecimal::add));
        eng.setFreeze(usds.stream().map(AccountDO::getFreezeAmount).reduce(BigDecimal.ZERO, BigDecimal::add));
        eng.setUsable(usds.stream().map(AccountDO::getUsableAmount).reduce(BigDecimal.ZERO, BigDecimal::add));
        eng.setCount(usds.size());
        vos.add(cnh);
        vos.add(eng);
        return vos;
    }

    @Override
    public Boolean accountWithdraw(String id, String amount) {
        AccountDO accountDO = accountMapper.selectById(id);
        if (Objects.isNull(accountDO)) {
            throw exception(BANK_ACCOUNT_BY_ID_NOTEXIST);
        }
        if (accountDO.getUsableAmount().compareTo(new BigDecimal(amount)) < 0) {
            throw exception(BANK_ACCOUNT_INSUFFICIENT_BALANCE);
        }
        accountDO.setTotalAmount(accountDO.getTotalAmount().subtract(new BigDecimal(amount)));
        accountDO.setUsableAmount(accountDO.getUsableAmount().subtract(new BigDecimal(amount)));
        accountMapper.updateById(accountDO);
        return Boolean.TRUE;
    }

    @Override
    public List<AccountDO> getAccountList(String accountType) {
        AdminUserRespDTO user = userApi.getUser(SecurityFrameworkUtils.getLoginUserId());
        List<AccountDO> accountDOS;
        if (user.getDeptId()==101){
            accountDOS = accountMapper.selectList(Wrappers.<AccountDO>lambdaQuery().eq(AccountDO::getCreator, user.getId()).eq(AccountDO::getAccountType, accountType));
        }else {
            accountDOS = accountMapper.selectList(Wrappers.<AccountDO>lambdaQuery().eq(AccountDO::getTeamId, sellerInfoMapper.selectTeamId(user.getId())).eq(AccountDO::getAccountType, accountType));
        }


        return accountDOS;
    }


}