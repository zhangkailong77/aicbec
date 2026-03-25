package com.srwasu.module.b2b.controller.admin.freighttemplate;

import com.srwasu.framework.security.core.LoginUser;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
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

import com.srwasu.module.b2b.controller.admin.freighttemplate.vo.*;
import com.srwasu.module.b2b.dal.dataobject.freighttemplate.B2BFreightTemplateDO;
import com.srwasu.module.b2b.service.freighttemplate.B2BFreightTemplateService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - b2b-运费模板")
@RestController
@RequestMapping("/b2b/freight-template")
@Validated
public class B2BFreightTemplateController {

    @Resource
    private B2BFreightTemplateService b2BFreightTemplateService;

    @PostMapping("/create")
    @Operation(summary = "创建b2b-运费模板")
    @PermitAll
    public CommonResult<Long> createFreightTemplate(@Valid @RequestBody B2BFreightTemplateSaveReqVO createReqVO) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        createReqVO.setCreator(loginUser.getId());
        return success(b2BFreightTemplateService.createFreightTemplate(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新b2b-运费模板")
    @PermitAll
    public CommonResult<Boolean> updateFreightTemplate(@Valid @RequestBody B2BFreightTemplateSaveReqVO updateReqVO) {
        b2BFreightTemplateService.updateFreightTemplate(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除b2b-运费模板")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteFreightTemplate(@RequestParam("id") Long id) {
        b2BFreightTemplateService.deleteFreightTemplate(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得b2b-运费模板")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<B2BFreightTemplateRespVO> getFreightTemplate(@RequestParam("id") Long id) {
        B2BFreightTemplateDO freightTemplate = b2BFreightTemplateService.getFreightTemplate(id);
        return success(BeanUtils.toBean(freightTemplate, B2BFreightTemplateRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得b2b-运费模板分页")
    @PermitAll
    public CommonResult<PageResult<B2BFreightTemplateRespVO>> getFreightTemplatePage(@Valid B2BFreightTemplatePageReqVO pageReqVO) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        pageReqVO.setCreator(loginUser.getId());
        PageResult<B2BFreightTemplateDO> pageResult = b2BFreightTemplateService.getFreightTemplatePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, B2BFreightTemplateRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出b2b-运费模板 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportFreightTemplateExcel(@Valid B2BFreightTemplatePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<B2BFreightTemplateDO> list = b2BFreightTemplateService.getFreightTemplatePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "b2b-运费模板.xls", "数据", B2BFreightTemplateRespVO.class,
                        BeanUtils.toBean(list, B2BFreightTemplateRespVO.class));
    }

}