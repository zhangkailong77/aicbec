package com.srwasu.module.b2b.controller.admin.businessopportunity;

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

import com.srwasu.module.b2b.controller.admin.businessopportunity.vo.*;
import com.srwasu.module.b2b.dal.dataobject.businessopportunity.BusinessOpportunityDO;
import com.srwasu.module.b2b.service.businessopportunity.BusinessOpportunityService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - b2b-rfq商机信息")
@RestController
@RequestMapping("/b2b/business-opportunity")
@Validated
public class BusinessOpportunityController {

    @Resource
    private BusinessOpportunityService businessOpportunityService;

    @PostMapping("/create")
    @Operation(summary = "创建b2b-rfq商机信息")
    @PermitAll
    public CommonResult<Integer> createBusinessOpportunity(@Valid @RequestBody BusinessOpportunitySaveReqVO createReqVO) {
        return success(businessOpportunityService.createBusinessOpportunity(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新b2b-rfq商机信息")
    @PermitAll
    public CommonResult<Boolean> updateBusinessOpportunity(@Valid @RequestBody BusinessOpportunitySaveReqVO updateReqVO) {
        businessOpportunityService.updateBusinessOpportunity(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除b2b-rfq商机信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteBusinessOpportunity(@RequestParam("id") Integer id) {
        businessOpportunityService.deleteBusinessOpportunity(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得b2b-rfq商机信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<BusinessOpportunityRespVO> getBusinessOpportunity(@RequestParam("id") Integer id) {
        BusinessOpportunityDO businessOpportunity = businessOpportunityService.getBusinessOpportunity(id);
        return success(BeanUtils.toBean(businessOpportunity, BusinessOpportunityRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得b2b-rfq商机信息分页")
    @PermitAll
    public CommonResult<PageResult<BusinessOpportunityRespVO>> getBusinessOpportunityPage(@Valid BusinessOpportunityPageReqVO pageReqVO) {
        PageResult<BusinessOpportunityDO> pageResult = businessOpportunityService.getBusinessOpportunityPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, BusinessOpportunityRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出b2b-rfq商机信息 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportBusinessOpportunityExcel(@Valid BusinessOpportunityPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<BusinessOpportunityDO> list = businessOpportunityService.getBusinessOpportunityPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "b2b-rfq商机信息.xls", "数据", BusinessOpportunityRespVO.class,
                        BeanUtils.toBean(list, BusinessOpportunityRespVO.class));
    }

}