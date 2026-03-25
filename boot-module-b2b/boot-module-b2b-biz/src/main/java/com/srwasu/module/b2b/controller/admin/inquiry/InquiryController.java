package com.srwasu.module.b2b.controller.admin.inquiry;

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

import com.srwasu.module.b2b.controller.admin.inquiry.vo.*;
import com.srwasu.module.b2b.dal.dataobject.inquiry.InquiryDO;
import com.srwasu.module.b2b.service.inquiry.InquiryService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - b2b-询盘数据")
@RestController
@RequestMapping("/b2b/inquiry")
@Validated
public class InquiryController {

    @Resource
    private InquiryService inquiryService;

    @PostMapping("/create")
    @Operation(summary = "创建b2b-询盘数据")
    @PermitAll
    public CommonResult<Long> createInquiry(@Valid @RequestBody InquirySaveReqVO createReqVO) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        Long userId = loginUser.getId();
        createReqVO.setCreator(userId);
        return success(inquiryService.createInquiry(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新b2b-询盘数据")
    @PermitAll
    public CommonResult<Boolean> updateInquiry(@Valid @RequestBody InquirySaveReqVO updateReqVO) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        Long userId = loginUser.getId();
        updateReqVO.setUpdater(userId);
        inquiryService.updateInquiry(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除b2b-询盘数据")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteInquiry(@RequestParam("id") String id) {
        inquiryService.deleteInquiry(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得b2b-询盘数据")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<InquiryRespVO> getInquiry(@RequestParam("id") Long id) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        Long userId = loginUser.getId();
        InquiryDO inquiry = inquiryService.getInquiry(id,userId);
        return success(BeanUtils.toBean(inquiry, InquiryRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得b2b-询盘数据分页")
    @PermitAll
    public CommonResult<PageResult<InquiryRespVO>> getInquiryPage(@Valid InquiryPageReqVO pageReqVO) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        Long userId = loginUser.getId();
        pageReqVO.setCreator(userId);
        PageResult<InquiryDO> pageResult = inquiryService.getInquiryPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, InquiryRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出b2b-询盘数据 Excel")
    @PreAuthorize("@ss.hasPermission('b2b:inquiry:export')")
    @OperateLog(type = EXPORT)
    public void exportInquiryExcel(@Valid InquiryPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<InquiryDO> list = inquiryService.getInquiryPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "b2b-询盘数据.xls", "数据", InquiryRespVO.class,
                        BeanUtils.toBean(list, InquiryRespVO.class));
    }

}