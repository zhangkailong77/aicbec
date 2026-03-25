package com.srwasu.module.b2b.controller.admin.promotionkeywords;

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

import com.srwasu.module.b2b.controller.admin.promotionkeywords.vo.*;
import com.srwasu.module.b2b.dal.dataobject.promotionkeywords.PromotionKeywordsDO;
import com.srwasu.module.b2b.service.promotionkeywords.PromotionKeywordsService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - b2b-外贸直通车-关键字")
@RestController
@RequestMapping("/b2b/promotion-keywords")
@Validated
public class PromotionKeywordsController {

    @Resource
    private PromotionKeywordsService promotionKeywordsService;

    @PostMapping("/create")
    @Operation(summary = "创建b2b-外贸直通车-关键字")
    @PermitAll
    public CommonResult<Integer> createPromotionKeywords(@Valid @RequestBody List<PromotionKeywordsSaveReqVO> createReqVO) {
        return success(promotionKeywordsService.createPromotionKeywords(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新b2b-外贸直通车-关键字")
    @PermitAll
    public CommonResult<Boolean> updatePromotionKeywords(@Valid @RequestBody List<PromotionKeywordsSaveReqVO> updateReqVO) {
        promotionKeywordsService.updatePromotionKeywords(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除b2b-外贸直通车-关键字")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deletePromotionKeywords(@RequestParam("id") String id) {
        promotionKeywordsService.deletePromotionKeywords(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得b2b-外贸直通车-关键字")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @Parameter(name = "status", description = "推广状态", required = false, example = "1024")
    @Parameter(name = "keyword", description = "关键字", required = false, example = "1024")
    @Parameter(name = "flag", description = " 0-精准/1-模糊查询", required = true, example = "0")
    @PermitAll
    public CommonResult<List<PromotionKeywordsDO>> getPromotionKeywords(@RequestParam(name = "id",required = true) Integer id,@RequestParam(name = "status",required = false) String status,@RequestParam(name = "keyword",required = false) String keyword,@RequestParam(name = "flag",required = false) String flag) {
        List<PromotionKeywordsDO> promotionKeywords = promotionKeywordsService.getPromotionKeywords(id,status,keyword,flag);
        return success(promotionKeywords);
    }


    @GetMapping("/page")
    @Operation(summary = "获得b2b-外贸直通车-关键字分页")
    @PermitAll
    public CommonResult<PageResult<PromotionKeywordsRespVO>> getPromotionKeywordsPage(@Valid PromotionKeywordsPageReqVO pageReqVO) {
        PageResult<PromotionKeywordsDO> pageResult = promotionKeywordsService.getPromotionKeywordsPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, PromotionKeywordsRespVO.class));
    }



    @GetMapping("/export-excel")
    @Operation(summary = "导出b2b-外贸直通车-关键字 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportPromotionKeywordsExcel(@Valid PromotionKeywordsPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<PromotionKeywordsDO> list = promotionKeywordsService.getPromotionKeywordsPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "b2b-外贸直通车-关键字.xls", "数据", PromotionKeywordsRespVO.class,
                        BeanUtils.toBean(list, PromotionKeywordsRespVO.class));
    }

}