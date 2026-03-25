package com.srwasu.module.b2b.controller.admin.companyexhibition;

import com.srwasu.module.b2b.controller.admin.companyexhibition.vo.CompanyExhibitionPageReqVO;
import com.srwasu.module.b2b.controller.admin.companyexhibition.vo.CompanyExhibitionRespVO;
import com.srwasu.module.b2b.controller.admin.companyexhibition.vo.CompanyExhibitionSaveReqVO;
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

import com.srwasu.module.b2b.service.companyexhibition.CompanyExhibitionService;
import com.srwasu.module.b2b.dal.dataobject.companyexhibition.CompanyExhibitionDO;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 公司展会")
@RestController
@RequestMapping("/b2b/company-exhibition")
@Validated
public class CompanyExhibitionController {

    @Resource
    private CompanyExhibitionService companyExhibitionService;

    @PostMapping("/create")
    @Operation(summary = "创建公司展会")
    @PermitAll
    public CommonResult<String> createCompanyExhibition(@Valid @RequestBody List<CompanyExhibitionSaveReqVO> createReqVO) {
        return success(companyExhibitionService.createCompanyExhibition(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新公司展会")
    @PermitAll
    public CommonResult<Boolean> updateCompanyExhibition(@Valid @RequestBody List<CompanyExhibitionSaveReqVO> updateReqVO) {
        companyExhibitionService.updateCompanyExhibition(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除公司展会")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteCompanyExhibition(@RequestParam("id") Long id) {
        companyExhibitionService.deleteCompanyExhibition(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得公司展会")
    @Parameter(name = "ids", description = "多个id用逗号分隔", required = true, example = "1024,666,123")
    @PermitAll
    public CommonResult<CompanyExhibitionDO> getCompanyExhibition(@RequestParam("ids") String id) {
        List<CompanyExhibitionDO> companyExhibition = companyExhibitionService.getCompanyExhibition(id);
        CommonResult result=new CommonResult();
        result.setData(companyExhibition);
        return result;
    }

    @GetMapping("/page")
    @Operation(summary = "获得公司展会分页")
    @PermitAll
    public CommonResult<PageResult<CompanyExhibitionRespVO>> getCompanyExhibitionPage(@Valid CompanyExhibitionPageReqVO pageReqVO) {
        PageResult<CompanyExhibitionDO> pageResult = companyExhibitionService.getCompanyExhibitionPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CompanyExhibitionRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出公司展会 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportCompanyExhibitionExcel(@Valid CompanyExhibitionPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CompanyExhibitionDO> list = companyExhibitionService.getCompanyExhibitionPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "公司展会.xls", "数据", CompanyExhibitionRespVO.class,
                        BeanUtils.toBean(list, CompanyExhibitionRespVO.class));
    }

}