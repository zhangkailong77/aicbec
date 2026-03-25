package com.srwasu.module.b2b.controller.admin.companycustomscase;

import com.srwasu.module.b2b.controller.admin.companycustomscase.vo.CompanyCustomsCasePageReqVO;
import com.srwasu.module.b2b.controller.admin.companycustomscase.vo.CompanyCustomsCaseRespVO;
import com.srwasu.module.b2b.controller.admin.companycustomscase.vo.CompanyCustomsCaseSaveReqVO;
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

import com.srwasu.module.b2b.dal.dataobject.companycustomscase.CompanyCustomsCaseDO;
import com.srwasu.module.b2b.service.companycustomscase.CompanyCustomsCaseService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 公司外贸出口能力--用户案例")
@RestController
@RequestMapping("/b2b/company-customs-case")
@Validated
public class CompanyCustomsCaseController {

    @Resource
    private CompanyCustomsCaseService companyCustomsCaseService;

    @PostMapping("/create")
    @Operation(summary = "创建公司外贸出口能力--用户案例")
    @PermitAll
    public CommonResult<String> createCompanyCustomsCase(@Valid @RequestBody List<CompanyCustomsCaseSaveReqVO> createReqVO) {
        return success(companyCustomsCaseService.createCompanyCustomsCase(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新公司外贸出口能力--用户案例")
    @PermitAll
    public CommonResult<Boolean> updateCompanyCustomsCase(@Valid @RequestBody  List<CompanyCustomsCaseSaveReqVO> updateReqVO) {
        companyCustomsCaseService.updateCompanyCustomsCase(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除公司外贸出口能力--用户案例")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteCompanyCustomsCase(@RequestParam("id") Long id) {
        companyCustomsCaseService.deleteCompanyCustomsCase(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得公司外贸出口能力--用户案例")
    @Parameter(name = "ids", description = "编号", required = true, example = "1024,123,666")
    @PermitAll
    public CommonResult<CompanyCustomsCaseRespVO> getCompanyCustomsCase(@RequestParam("ids") String id) {
        List<CompanyCustomsCaseDO> companyCustomsCase = companyCustomsCaseService.getCompanyCustomsCase(id);
        CommonResult result=new CommonResult();
        result.setData(companyCustomsCase);
        return result;
    }

    @GetMapping("/page")
    @Operation(summary = "获得公司外贸出口能力--用户案例分页")
    @PermitAll
    public CommonResult<PageResult<CompanyCustomsCaseRespVO>> getCompanyCustomsCasePage(@Valid CompanyCustomsCasePageReqVO pageReqVO) {
        PageResult<CompanyCustomsCaseDO> pageResult = companyCustomsCaseService.getCompanyCustomsCasePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CompanyCustomsCaseRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出公司外贸出口能力--用户案例 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportCompanyCustomsCaseExcel(@Valid CompanyCustomsCasePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CompanyCustomsCaseDO> list = companyCustomsCaseService.getCompanyCustomsCasePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "公司外贸出口能力--用户案例.xls", "数据", CompanyCustomsCaseRespVO.class,
                        BeanUtils.toBean(list, CompanyCustomsCaseRespVO.class));
    }

}