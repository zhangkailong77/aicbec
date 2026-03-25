package com.srwasu.module.aliexpress.controller.admin.freighttemplate;

import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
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

import com.srwasu.module.aliexpress.controller.admin.freighttemplate.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.freighttemplate.AliExpFreightTemplateDO;
import com.srwasu.module.aliexpress.service.freighttemplate.AliExpFreightTemplateService;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 速卖通-物流模板")
@RestController
@RequestMapping("/aliexpress/freight-template")
@Validated
public class AliExpFreightTempController {

    @Resource
    private AliExpFreightTemplateService freightTemplateService;

    @PostMapping("/create")
    @Operation(summary = "创建速卖通-物流模板")
//    @PreAuthorize("@ss.hasPermission('aliexpress:freight-template:create')")
    public CommonResult<Integer> createFreightTemplate(@Valid @RequestBody AliExpFreightTemplateSaveReqVO createReqVO) {
        return success(freightTemplateService.createFreightTemplate(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新速卖通-物流模板")
//    @PreAuthorize("@ss.hasPermission('aliexpress:freight-template:update')")
    public CommonResult<Boolean> updateFreightTemplate(@Valid @RequestBody AliExpFreightTemplateSaveReqVO updateReqVO) {
        freightTemplateService.updateFreightTemplate(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete/{id}")
    @Operation(summary = "删除速卖通-物流模板")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('aliexpress:freight-template:delete')")
    public CommonResult<Boolean> deleteFreightTemplate(@PathVariable("id") Integer id) {
        freightTemplateService.deleteFreightTemplate(id);
        return success(true);
    }

    @GetMapping("/get/{id}")
    @Operation(summary = "获得速卖通-物流模板")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('aliexpress:freight-template:query')")
    public CommonResult<AliExpFreightTemplateRespVO> getFreightTemplate(@PathVariable("id") Integer id) {
        AliExpFreightTemplateDO freightTemplate = freightTemplateService.getFreightTemplate(id);
        return success(BeanUtils.toBean(freightTemplate, AliExpFreightTemplateRespVO.class));
    }

    @PostMapping("/page")
    @Operation(summary = "获得速卖通-物流模板分页")
//    @PreAuthorize("@ss.hasPermission('aliexpress:freight-template:query')")
    public CommonResult<PageResult<AliExpFreightTemplateRespVO>> getFreightTemplatePage(@Valid @RequestBody AliExpFreightTemplatePageReqVO pageReqVO) {
        PageResult<AliExpFreightTemplateDO> pageResult = freightTemplateService.getFreightTemplatePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AliExpFreightTemplateRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出速卖通-物流模板 Excel")
//    @PreAuthorize("@ss.hasPermission('aliexpress:freight-template:export')")
    @OperateLog(type = EXPORT)
    public void exportFreightTemplateExcel(@Valid AliExpFreightTemplatePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<AliExpFreightTemplateDO> list = freightTemplateService.getFreightTemplatePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "速卖通-物流模板.xls", "数据", AliExpFreightTemplateRespVO.class,
                        BeanUtils.toBean(list, AliExpFreightTemplateRespVO.class));
    }

    @GetMapping("/freightSetDefault/{id}/{defaultStr}")
    @Operation(summary = "速卖通-运费模板是否默认设置")
    @Parameter(name = "id", description = "编号", required = true, example = "1")
    @Parameter(name = "default", description = "是否默认 0 否 1 是", required = true, example = "1")
//    @PreAuthorize("@ss.hasPermission('aliexpress:freight-template:query')")
    public CommonResult<Boolean> freightSetDefault(@PathVariable("id") Integer id,@PathVariable("defaultStr") Integer defaultStr) {
        AliExpFreightTemplateDO freightTemplate = freightTemplateService.getFreightTemplate(id);
        return success(freightTemplateService.freightSetDefault(id,defaultStr));
    }
    @GetMapping("/queryFreightTemplates")
    @Operation(summary = "获得速卖通-运费模板(供下拉选择使用)")
    public CommonResult<List<AliExpFreightTemplateRespVO>> queryFreightTemplates(){

        return success(freightTemplateService.queryFreightTemplates());
    }



}