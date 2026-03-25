package com.srwasu.module.b2b.controller.admin.companyoverseasbranch;

import com.srwasu.module.b2b.controller.admin.companyoverseasbranch.vo.CompanyOverseasBranchPageReqVO;
import com.srwasu.module.b2b.controller.admin.companyoverseasbranch.vo.CompanyOverseasBranchRespVO;
import com.srwasu.module.b2b.controller.admin.companyoverseasbranch.vo.CompanyOverseasBranchSaveReqVO;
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

import com.srwasu.module.b2b.dal.dataobject.companyoverseasbranch.CompanyOverseasBranchDO;
import com.srwasu.module.b2b.service.companyoverseasbranch.CompanyOverseasBranchService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 海外办事处")
@RestController
@RequestMapping("/b2b/company-overseas-branch")
@Validated
public class CompanyOverseasBranchController {

    @Resource
    private CompanyOverseasBranchService companyOverseasBranchService;

    @PostMapping("/create")
    @Operation(summary = "创建海外办事处")
    @PermitAll
    public CommonResult<String> createCompanyOverseasBranch(@Valid @RequestBody List<CompanyOverseasBranchSaveReqVO> createReqVO) {
        return success(companyOverseasBranchService.createCompanyOverseasBranch(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新海外办事处")
    @PermitAll
    public CommonResult<Boolean> updateCompanyOverseasBranch(@Valid @RequestBody List<CompanyOverseasBranchSaveReqVO> updateReqVO) {
        companyOverseasBranchService.updateCompanyOverseasBranch(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除海外办事处")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteCompanyOverseasBranch(@RequestParam("id") Long id) {
        companyOverseasBranchService.deleteCompanyOverseasBranch(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得海外办事处")
    @Parameter(name = "ids", description = "编号", required = true, example = "1024,123,666")
    @PermitAll
    public CommonResult<CompanyOverseasBranchDO> getCompanyOverseasBranch(@RequestParam("ids") String id) {
        List<CompanyOverseasBranchDO> companyOverseasBranch = companyOverseasBranchService.getCompanyOverseasBranch(id);
        CommonResult result=new CommonResult();
        result.setData(companyOverseasBranch);
        return result;
    }

    @GetMapping("/page")
    @Operation(summary = "获得海外办事处分页")
    @PermitAll
    public CommonResult<PageResult<CompanyOverseasBranchRespVO>> getCompanyOverseasBranchPage(@Valid CompanyOverseasBranchPageReqVO pageReqVO) {
        PageResult<CompanyOverseasBranchDO> pageResult = companyOverseasBranchService.getCompanyOverseasBranchPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CompanyOverseasBranchRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出海外办事处 Excel")
    @PreAuthorize("@ss.hasPermission('b2b:company-overseas-branch:export')")
    @OperateLog(type = EXPORT)
    public void exportCompanyOverseasBranchExcel(@Valid CompanyOverseasBranchPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CompanyOverseasBranchDO> list = companyOverseasBranchService.getCompanyOverseasBranchPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "海外办事处.xls", "数据", CompanyOverseasBranchRespVO.class,
                        BeanUtils.toBean(list, CompanyOverseasBranchRespVO.class));
    }

}