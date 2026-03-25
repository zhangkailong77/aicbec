package com.srwasu.module.aliexpress.controller.admin.account;

import com.srwasu.module.aliexpress.service.coupon.SysAccountService;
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
import com.srwasu.module.aliexpress.dal.dataobject.account.SysAccountDO;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 速卖通-系统账户")
@RestController
@RequestMapping("/aliexpress/sys-account")
@Validated
public class SysAccountController {

    @Resource
    private SysAccountService sysAccountService;

    @PostMapping("/create")
    @Operation(summary = "创建速卖通-系统账户")
//    @PreAuthorize("@ss.hasPermission('aliexpress:sys-account:create')")
    public CommonResult<Long> createSysAccount(@Valid @RequestBody SysAccountSaveReqVO createReqVO) {
        return success(sysAccountService.createSysAccount(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新速卖通-系统账户")
//    @PreAuthorize("@ss.hasPermission('aliexpress:sys-account:update')")
    public CommonResult<Boolean> updateSysAccount(@Valid @RequestBody SysAccountSaveReqVO updateReqVO) {
        sysAccountService.updateSysAccount(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除速卖通-系统账户")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('aliexpress:sys-account:delete')")
    public CommonResult<Boolean> deleteSysAccount(@RequestParam("id") Long id) {
        sysAccountService.deleteSysAccount(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得速卖通-系统账户")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('aliexpress:sys-account:query')")
    public CommonResult<SysAccountRespVO> getSysAccount(@RequestParam("id") Long id) {
        SysAccountDO sysAccount = sysAccountService.getSysAccount(id);
        return success(BeanUtils.toBean(sysAccount, SysAccountRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得速卖通-系统账户分页")
//    @PreAuthorize("@ss.hasPermission('aliexpress:sys-account:query')")
    public CommonResult<PageResult<SysAccountRespVO>> getSysAccountPage(@Valid SysAccountPageReqVO pageReqVO) {
        PageResult<SysAccountDO> pageResult = sysAccountService.getSysAccountPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SysAccountRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出速卖通-系统账户 Excel")
//    @PreAuthorize("@ss.hasPermission('aliexpress:sys-account:export')")
    @OperateLog(type = EXPORT)
    public void exportSysAccountExcel(@Valid SysAccountPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SysAccountDO> list = sysAccountService.getSysAccountPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "速卖通-系统账户.xls", "数据", SysAccountRespVO.class,
                        BeanUtils.toBean(list, SysAccountRespVO.class));
    }

}