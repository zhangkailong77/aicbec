package com.srwasu.module.b2b.controller.admin.companyexportcapacity;

import com.srwasu.module.b2b.controller.admin.companyexportcapacity.vo.CompanyExportCapacityPageReqVO;
import com.srwasu.module.b2b.controller.admin.companyexportcapacity.vo.CompanyExportCapacityRespVO;
import com.srwasu.module.b2b.controller.admin.companyexportcapacity.vo.CompanyExportCapacitySaveReqVO;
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


import com.srwasu.module.b2b.dal.dataobject.companyexportcapacity.CompanyExportCapacityDO;
import com.srwasu.module.b2b.service.companyexportcapacity.CompanyExportCapacityService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 公司外贸出口能力")
@RestController
@RequestMapping("/b2b/company-export-capacity")
@Validated
public class CompanyExportCapacityController {

    @Resource
    private CompanyExportCapacityService companyExportCapacityService;

    @PostMapping("/create")
    @Operation(summary = "创建公司外贸出口能力")
    @PermitAll
    public CommonResult<String> createCompanyExportCapacity(@Valid @RequestBody List<CompanyExportCapacitySaveReqVO> createReqVO) {
        return success(companyExportCapacityService.createCompanyExportCapacity(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新公司外贸出口能力")
    @PermitAll
    public CommonResult<Boolean> updateCompanyExportCapacity(@Valid @RequestBody List<CompanyExportCapacitySaveReqVO> updateReqVO) {
        companyExportCapacityService.updateCompanyExportCapacity(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除公司外贸出口能力")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteCompanyExportCapacity(@RequestParam("id") Long id) {
        companyExportCapacityService.deleteCompanyExportCapacity(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得公司外贸出口能力")
    @Parameter(name = "ids", description = "多个id用逗号分隔", required = true, example = "1024,666,123")
    @PermitAll
    public CommonResult<CompanyExportCapacityRespVO> getCompanyExportCapacity(@RequestParam("ids") String id) {
        List<CompanyExportCapacityDO> companyExportCapacity = companyExportCapacityService.getCompanyExportCapacity(id);
        CommonResult result=new CommonResult();
        result.setData(companyExportCapacity);
        return result;
    }

    @GetMapping("/page")
    @Operation(summary = "获得公司外贸出口能力分页")
    @PermitAll
    public CommonResult<PageResult<CompanyExportCapacityRespVO>> getCompanyExportCapacityPage(@Valid CompanyExportCapacityPageReqVO pageReqVO) {
        PageResult<CompanyExportCapacityDO> pageResult = companyExportCapacityService.getCompanyExportCapacityPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CompanyExportCapacityRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出公司外贸出口能力 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportCompanyExportCapacityExcel(@Valid CompanyExportCapacityPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CompanyExportCapacityDO> list = companyExportCapacityService.getCompanyExportCapacityPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "公司外贸出口能力.xls", "数据", CompanyExportCapacityRespVO.class,
                        BeanUtils.toBean(list, CompanyExportCapacityRespVO.class));
    }

}