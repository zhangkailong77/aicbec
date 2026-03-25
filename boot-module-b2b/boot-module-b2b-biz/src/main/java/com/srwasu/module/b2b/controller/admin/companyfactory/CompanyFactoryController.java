package com.srwasu.module.b2b.controller.admin.companyfactory;

import com.srwasu.module.b2b.controller.admin.companyfactory.vo.CompanyFactoryPageReqVO;
import com.srwasu.module.b2b.controller.admin.companyfactory.vo.CompanyFactoryRespVO;
import com.srwasu.module.b2b.controller.admin.companyfactory.vo.CompanyFactorySaveReqVO;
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

import com.srwasu.module.b2b.dal.dataobject.companyfactory.CompanyFactoryDO;
import com.srwasu.module.b2b.service.companyfactory.CompanyFactoryService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 公司合作厂家")
@RestController
@RequestMapping("/b2b/company-factory")
@Validated
public class CompanyFactoryController {

    @Resource
    private CompanyFactoryService companyFactoryService;

    @PostMapping("/create")
    @Operation(summary = "创建公司合作厂家")
    @PermitAll
    public CommonResult<String> createCompanyFactory(@Valid @RequestBody List<CompanyFactorySaveReqVO> createReqVO) {
        return success(companyFactoryService.createCompanyFactory(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新公司合作厂家")
    @PermitAll
    public CommonResult<Boolean> updateCompanyFactory(@Valid @RequestBody List<CompanyFactorySaveReqVO> updateReqVO) {
        companyFactoryService.updateCompanyFactory(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除公司合作厂家")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteCompanyFactory(@RequestParam("id") Long id) {
        companyFactoryService.deleteCompanyFactory(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得公司合作厂家")
    @Parameter(name = "ids", description = "编号ids", required = true, example = "1024,666,123")
    @PermitAll
    public CommonResult<CompanyFactoryDO> getCompanyFactory(@RequestParam("ids") String id) {
        List<CompanyFactoryDO> companyFactory = companyFactoryService.getCompanyFactory(id);
        CommonResult result=new CommonResult();
        result.setData(companyFactory);
        return result;
    }

    @GetMapping("/page")
    @Operation(summary = "获得公司合作厂家分页")
    @PermitAll
    public CommonResult<PageResult<CompanyFactoryRespVO>> getCompanyFactoryPage(@Valid CompanyFactoryPageReqVO pageReqVO) {
        PageResult<CompanyFactoryDO> pageResult = companyFactoryService.getCompanyFactoryPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CompanyFactoryRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出公司合作厂家 Excel")
    @PreAuthorize("@ss.hasPermission('b2b:company-factory:export')")
    @OperateLog(type = EXPORT)
    public void exportCompanyFactoryExcel(@Valid CompanyFactoryPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CompanyFactoryDO> list = companyFactoryService.getCompanyFactoryPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "公司合作厂家.xls", "数据", CompanyFactoryRespVO.class,
                        BeanUtils.toBean(list, CompanyFactoryRespVO.class));
    }

}