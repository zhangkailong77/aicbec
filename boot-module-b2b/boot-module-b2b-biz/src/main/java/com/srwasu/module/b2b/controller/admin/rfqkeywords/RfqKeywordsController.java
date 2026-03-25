package com.srwasu.module.b2b.controller.admin.rfqkeywords;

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

import com.srwasu.module.b2b.controller.admin.rfqkeywords.vo.*;
import com.srwasu.module.b2b.dal.dataobject.rfqkeywords.RfqKeywordsDO;
import com.srwasu.module.b2b.service.rfqkeywords.RfqKeywordsService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - RFQ-个人定制关键词和商机订阅")
@RestController
@RequestMapping("/b2b/rfq-keywords")
@Validated
public class RfqKeywordsController {

    @Resource
    private RfqKeywordsService rfqKeywordsService;

    @PostMapping("/create")
    @Operation(summary = "创建RFQ-个人定制关键词和商机订阅")
    @PermitAll
    public CommonResult<Long> createRfqKeywords(@Valid @RequestBody RfqKeywordsSaveReqVO createReqVO) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        Long userId = loginUser.getId();
        createReqVO.setUserId(userId);
        return success(rfqKeywordsService.createRfqKeywords(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新RFQ-个人定制关键词和商机订阅")
    @PermitAll
    public CommonResult<Boolean> updateRfqKeywords(@Valid @RequestBody RfqKeywordsSaveReqVO updateReqVO) {
        rfqKeywordsService.updateRfqKeywords(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除RFQ-个人定制关键词和商机订阅")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteRfqKeywords(@RequestParam("id") Long id) {
        rfqKeywordsService.deleteRfqKeywords(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得RFQ-个人定制关键词和商机订阅")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<RfqKeywordsRespVO> getRfqKeywords(@RequestParam("id") Long id) {
        RfqKeywordsDO rfqKeywords = rfqKeywordsService.getRfqKeywords(id);
        return success(BeanUtils.toBean(rfqKeywords, RfqKeywordsRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得RFQ-个人定制关键词和商机订阅分页")
    @PermitAll
    public CommonResult<PageResult<RfqKeywordsRespVO>> getRfqKeywordsPage(@Valid RfqKeywordsPageReqVO pageReqVO) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        Long userId = loginUser.getId();
        pageReqVO.setUserId(userId);
        PageResult<RfqKeywordsDO> pageResult = rfqKeywordsService.getRfqKeywordsPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, RfqKeywordsRespVO.class));
    }
    @GetMapping("/getRecommend")
    @Operation(summary = "获得RFQ-推荐")
    @PermitAll
    public CommonResult<PageResult> getRfqKeywordsPage() {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        Long userId = loginUser.getId();

        return success( rfqKeywordsService.getRecommend(userId));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出RFQ-个人定制关键词和商机订阅 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportRfqKeywordsExcel(@Valid RfqKeywordsPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<RfqKeywordsDO> list = rfqKeywordsService.getRfqKeywordsPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "RFQ-个人定制关键词和商机订阅.xls", "数据", RfqKeywordsRespVO.class,
                        BeanUtils.toBean(list, RfqKeywordsRespVO.class));
    }

}