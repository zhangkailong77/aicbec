package com.srwasu.module.shopee.controller.admin.bank;

import com.srwasu.module.shopee.utils.ShopeeUserUtil;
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

import com.srwasu.module.shopee.controller.admin.bank.vo.*;
import com.srwasu.module.shopee.dal.dataobject.bank.BankDO;
import com.srwasu.module.shopee.service.bank.BankService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - shopee-银行账户")
@RestController
@RequestMapping("/shopee/bank")
@Validated
public class BankController {

    @Resource
    private BankService bankService;
    @Resource
    private ShopeeUserUtil userUtil;

    @PostMapping("/create")
    @Operation(summary = "创建shopee-银行账户")
    @PermitAll
    public CommonResult<Long> createBank(@Valid @RequestBody BankSaveReqVO createReqVO) {
        createReqVO.setSId(userUtil.getSid());
        return success(bankService.createBank(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新shopee-银行账户")
    @PermitAll
    public CommonResult<Boolean> updateBank(@Valid @RequestBody BankSaveReqVO updateReqVO) {
        updateReqVO.setSId(userUtil.getSid());
        bankService.updateBank(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除shopee-银行账户")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteBank(@RequestParam("id") Long id) {
        bankService.deleteBank(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得shopee-银行账户")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<BankRespVO> getBank(@RequestParam("id") Long id) {
        BankDO bank = bankService.getBank(id);
        return success(BeanUtils.toBean(bank, BankRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得shopee-银行账户分页")
    @PermitAll
    public CommonResult<PageResult<BankRespVO>> getBankPage(@Valid BankPageReqVO pageReqVO) {
        pageReqVO.setSId(userUtil.getSid());
        PageResult<BankDO> pageResult = bankService.getBankPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, BankRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出shopee-银行账户 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportBankExcel(@Valid BankPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<BankDO> list = bankService.getBankPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "shopee-银行账户.xls", "数据", BankRespVO.class,
                        BeanUtils.toBean(list, BankRespVO.class));
    }

}