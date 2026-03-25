package com.srwasu.module.b2b.controller.admin.opportunityquotation;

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

import com.srwasu.module.b2b.controller.admin.opportunityquotation.vo.*;
import com.srwasu.module.b2b.dal.dataobject.opportunityquotation.OpportunityQuotationDO;
import com.srwasu.module.b2b.service.opportunityquotation.OpportunityQuotationService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - b2b -商机-报价单关系")
@RestController
@RequestMapping("/b2b/opportunity-quotation")
@Validated
public class OpportunityQuotationController {

    @Resource
    private OpportunityQuotationService opportunityQuotationService;

    @PostMapping("/create")
    @Operation(summary = "创建b2b -商机-报价单关系")
    @PermitAll
    public CommonResult<Long> createOpportunityQuotation(@Valid @RequestBody OpportunityQuotationSaveReqVO createReqVO) {
        return success(opportunityQuotationService.createOpportunityQuotation(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新b2b -商机-报价单关系")
    @PermitAll
    public CommonResult<Boolean> updateOpportunityQuotation(@Valid @RequestBody OpportunityQuotationSaveReqVO updateReqVO) {
        opportunityQuotationService.updateOpportunityQuotation(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除b2b -商机-报价单关系")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteOpportunityQuotation(@RequestParam("id") Long id) {
        opportunityQuotationService.deleteOpportunityQuotation(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得b2b -商机-报价单关系")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<OpportunityQuotationRespVO> getOpportunityQuotation(@RequestParam("id") Long id) {
        OpportunityQuotationDO opportunityQuotation = opportunityQuotationService.getOpportunityQuotation(id);
        return success(BeanUtils.toBean(opportunityQuotation, OpportunityQuotationRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得b2b -商机-报价单关系分页")
    @PermitAll
    public CommonResult<PageResult<OpportunityQuotationRespVO>> getOpportunityQuotationPage(@Valid OpportunityQuotationPageReqVO pageReqVO) {
        PageResult<OpportunityQuotationDO> pageResult = opportunityQuotationService.getOpportunityQuotationPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, OpportunityQuotationRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出b2b -商机-报价单关系 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportOpportunityQuotationExcel(@Valid OpportunityQuotationPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<OpportunityQuotationDO> list = opportunityQuotationService.getOpportunityQuotationPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "b2b -商机-报价单关系.xls", "数据", OpportunityQuotationRespVO.class,
                        BeanUtils.toBean(list, OpportunityQuotationRespVO.class));
    }

}