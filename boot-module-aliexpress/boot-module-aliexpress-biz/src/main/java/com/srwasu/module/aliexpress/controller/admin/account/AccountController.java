package com.srwasu.module.aliexpress.controller.admin.account;

import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import java.util.*;
import java.io.IOException;

import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import static com.srwasu.framework.common.pojo.CommonResult.success;

import com.srwasu.framework.excel.core.util.ExcelUtils;

import com.srwasu.framework.operatelog.core.annotations.OperateLog;

import static com.srwasu.framework.operatelog.core.enums.OperateTypeEnum.*;

import com.srwasu.module.aliexpress.controller.admin.account.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.account.AccountDO;
import com.srwasu.module.aliexpress.service.account.AccountService;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 速卖通-银行账户")
@RestController
@RequestMapping("/aliexpress/account")
@Validated
public class AccountController {

    @Resource
    private AccountService accountService;

    @PostMapping("/create")
    @Operation(summary = "创建速卖通-银行账户")
//    @PreAuthorize("@ss.hasPermission('aliexpress:account:create')")
    public CommonResult<Long> createAccount(@Valid @RequestBody AccountSaveReqVO createReqVO) {
        return success(accountService.createAccount(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新速卖通-银行账户")
//    @PreAuthorize("@ss.hasPermission('aliexpress:account:update')")
    public CommonResult<Boolean> updateAccount(@Valid @RequestBody AccountSaveReqVO updateReqVO) {
        accountService.updateAccount(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete/{id}")
    @Operation(summary = "删除速卖通-银行账户")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('aliexpress:account:delete')")
    public CommonResult<Boolean> deleteAccount(@PathVariable("id") Long id) {
        accountService.deleteAccount(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得速卖通-银行账户")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('aliexpress:account:query')")
    public CommonResult<AccountRespVO> getAccount(@RequestParam("id") Long id) {
        AccountDO account = accountService.getAccount(id);
        return success(BeanUtils.toBean(account, AccountRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得速卖通-银行账户分页")
//    @PreAuthorize("@ss.hasPermission('aliexpress:account:query')")
    public CommonResult<PageResult<AccountRespVO>> getAccountPage(@Valid AccountPageReqVO pageReqVO) {
        PageResult<AccountDO> pageResult = accountService.getAccountPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AccountRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出速卖通-银行账户 Excel")
//    @PreAuthorize("@ss.hasPermission('aliexpress:account:export')")
    @OperateLog(type = EXPORT)
    public void exportAccountExcel(@Valid AccountPageReqVO pageReqVO,
                                   HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<AccountDO> list = accountService.getAccountPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "速卖通-银行账户.xls", "数据", AccountRespVO.class,
                BeanUtils.toBean(list, AccountRespVO.class));
    }

    @GetMapping("/getAccount")
    @Operation(summary = "获取当前用户-人民币、美元账户总览")
    public CommonResult<List<AccountOverviewRespVO>> getMyAccount() throws InterruptedException {
        List<AccountOverviewRespVO> list = accountService.getMyAccount();
        return success(list);
    }

    @GetMapping("/getAccountList/{accountType}")
    @Operation(summary = "获得速卖通-根据分类获取银行账户")
    @Parameter(name = "accountType", description = "账户分类 1 RMB 2 USD", required = true, example = "1")
//    @PreAuthorize("@ss.hasPermission('aliexpress:account:query')")
    public CommonResult<List<AccountRespVO>> getAccountList(@PathVariable String accountType) {
        List<AccountDO> pageResult = accountService.getAccountList(accountType);
        return success(BeanUtils.toBean(pageResult, AccountRespVO.class));
    }

    @GetMapping("/accountWithdraw/{id}/{amount}")
    @Operation(summary = "速卖通-收款提现 提现接口")
    @Parameter(name = "id", description = "账户ID", required = true, example = "12324242432")
    @Parameter(name = "amount", description = "提现金额", required = true, example = "12.00")
//    @PreAuthorize("@ss.hasPermission('aliexpress:account:query')")
    public CommonResult<Boolean> accountWithdraw(@PathVariable("id") String id,@PathVariable("amount")String amount) {

        return success(accountService.accountWithdraw(id,amount));
    }



}