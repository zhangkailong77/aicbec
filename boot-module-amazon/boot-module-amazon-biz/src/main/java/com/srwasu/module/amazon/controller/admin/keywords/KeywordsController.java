package com.srwasu.module.amazon.controller.admin.keywords;

import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;


import javax.validation.Valid;
import javax.servlet.http.HttpServletResponse;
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

import com.srwasu.module.amazon.controller.admin.keywords.vo.*;
import com.srwasu.module.amazon.dal.dataobject.keywords.KeywordsDO;
import com.srwasu.module.amazon.service.keywords.KeywordsService;

@Tag(name = "亚马逊管理后台 - 关键词")
@RestController
@RequestMapping("/amazon/keywords")
@Validated
public class KeywordsController {

    @Resource
    private KeywordsService keywordsService;

    @PostMapping("/create")
    @Operation(summary = "创建关键词")
    @PreAuthorize("@ss.hasPermission('amazon:keywords:create')")
    public CommonResult<Integer> createKeywords(@Valid @RequestBody KeywordsSaveReqVO createReqVO) {
        return success(keywordsService.createKeywords(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新关键词")
    @PreAuthorize("@ss.hasPermission('amazon:keywords:update')")
    public CommonResult<Boolean> updateKeywords(@Valid @RequestBody KeywordsSaveReqVO updateReqVO) {
        keywordsService.updateKeywords(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除关键词")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('amazon:keywords:delete')")
    public CommonResult<Boolean> deleteKeywords(@RequestParam("id") Integer id) {
        keywordsService.deleteKeywords(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得关键词")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('amazon:keywords:query')")
    public CommonResult<KeywordsRespVO> getKeywords(@RequestParam("id") Integer id) {
        KeywordsDO keywords = keywordsService.getKeywords(id);
        return success(BeanUtils.toBean(keywords, KeywordsRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得关键词分页")
    @PreAuthorize("@ss.hasPermission('amazon:keywords:query')")
    public CommonResult<PageResult<KeywordsRespVO>> getKeywordsPage(@Valid KeywordsPageReqVO pageReqVO) {
        PageResult<KeywordsDO> pageResult = keywordsService.getKeywordsPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, KeywordsRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出关键词 Excel")
    @PreAuthorize("@ss.hasPermission('amazon:keywords:export')")
    @OperateLog(type = EXPORT)
    public void exportKeywordsExcel(@Valid KeywordsPageReqVO pageReqVO,
                                    HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<KeywordsDO> list = keywordsService.getKeywordsPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "关键词.xls", "数据", KeywordsRespVO.class,
                BeanUtils.toBean(list, KeywordsRespVO.class));
    }

}
