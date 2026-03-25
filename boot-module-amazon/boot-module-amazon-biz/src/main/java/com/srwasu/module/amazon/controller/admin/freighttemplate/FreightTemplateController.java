package com.srwasu.module.amazon.controller.admin.freighttemplate;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.amazon.controller.admin.freighttemplate.vo.FreightTemplatePageReqVO;
import com.srwasu.module.amazon.controller.admin.freighttemplate.vo.FreightTemplateRespVO;
import com.srwasu.module.amazon.controller.admin.freighttemplate.vo.FreightTemplateSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.freighttemplate.FreightTemplateDO;
import com.srwasu.module.amazon.service.freighttemplate.FreightTemplateService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static com.srwasu.framework.common.pojo.CommonResult.success;
import static com.srwasu.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "亚马逊管理后台 - 运费模板")
@RestController
@RequestMapping("/amazon/freight-template")
@Validated
public class FreightTemplateController {

    @Resource
    private FreightTemplateService freightTemplateService;

    @PostMapping("/create")
    @Operation(summary = "创建运费模板")
//    @PreAuthorize("@ss.hasPermission('amazon:freight-template:create')")
    @PermitAll
    public CommonResult<FreightTemplateRespVO> createFreightTemplate(@Valid @RequestBody FreightTemplateSaveReqVO createReqVO) {
        return success(freightTemplateService.createFreightTemplate(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新运费模板")
//    @PreAuthorize("@ss.hasPermission('amazon:freight-template:create')")
    @PermitAll
    public CommonResult<Boolean> updateFreightTemplate(@Valid @RequestBody FreightTemplateSaveReqVO updateReqVO) {
        freightTemplateService.updateFreightTemplate(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除运费模板")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('amazon:freight-template:create')")
    @PermitAll
    public CommonResult<Boolean> deleteFreightTemplate(@RequestParam("id") Integer id) {
        freightTemplateService.deleteFreightTemplate(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得运费模板")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('amazon:freight-template:create')")
    @PermitAll
    public CommonResult<FreightTemplateRespVO> getFreightTemplate(@RequestParam("id") Integer id) {
        FreightTemplateRespVO freightTemplate = freightTemplateService.getFreightTemplate(id);
        return success(freightTemplate);
    }
    @GetMapping("/getFreS")
    @Operation(summary = "获得分数")
    @Parameter(name = "sId", description = "赛程编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('amazon:freight-template:create')")
    @PermitAll
    public CommonResult<Integer> getFreS(@RequestParam("sId") Integer sId, String  s, String  e) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime s1 = LocalDateTime.parse(s, formatter);
        LocalDateTime e1 = LocalDateTime.parse(e, formatter);
        Integer freightTemplate = freightTemplateService.getFreS(sId,s1,e1);
        return success(freightTemplate);
    }

    @GetMapping("/page")
    @Operation(summary = "获得运费模板分页")
//    @PreAuthorize("@ss.hasPermission('amazon:freight-template:create')")
    @PermitAll
    public CommonResult<PageResult<FreightTemplateRespVO>> getFreightTemplatePage(@Valid FreightTemplatePageReqVO pageReqVO) {
        PageResult<FreightTemplateDO> pageResult = freightTemplateService.getFreightTemplatePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, FreightTemplateRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出运费模板 Excel")
//    @PreAuthorize("@ss.hasPermission('amazon:freight-template:create')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportFreightTemplateExcel(@Valid FreightTemplatePageReqVO pageReqVO,
                                           HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<FreightTemplateDO> list = freightTemplateService.getFreightTemplatePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "运费模板.xls", "数据", FreightTemplateRespVO.class,
                BeanUtils.toBean(list, FreightTemplateRespVO.class));
    }

}
