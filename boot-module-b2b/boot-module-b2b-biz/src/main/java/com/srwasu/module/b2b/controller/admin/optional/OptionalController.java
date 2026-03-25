package com.srwasu.module.b2b.controller.admin.optional;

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

import com.srwasu.module.b2b.controller.admin.optional.vo.*;
import com.srwasu.module.b2b.dal.dataobject.Optional.OptionalDO;
import com.srwasu.module.b2b.service.optional.B2BOptionalService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - b2b-关键字")
@RestController
@RequestMapping("/b2b/keywords")
@Validated
public class OptionalController {

    @Resource
    private B2BOptionalService keywordsService;

    @PostMapping("/create")
    @Operation(summary = "创建b2b-关键字")
    @PermitAll
    public CommonResult<Integer> createKeywords(@Valid @RequestBody OptionalSaveReqVO createReqVO) {
        return success(keywordsService.createKeywords(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新b2b-关键字")
    @PermitAll
    public CommonResult<Boolean> updateKeywords(@Valid @RequestBody OptionalSaveReqVO updateReqVO) {
        keywordsService.updateKeywords(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除b2b-关键字")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteKeywords(@RequestParam("id") Integer id) {
        keywordsService.deleteKeywords(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得b2b-关键字")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<OptionalRespVO> getKeywords(@RequestParam("id") Integer id) {
        OptionalDO keywords = keywordsService.getKeywords(id);
        return success(BeanUtils.toBean(keywords, OptionalRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得b2b-关键字分页")
    @PermitAll
    public CommonResult<PageResult<OptionalRespVO>> getKeywordsPage(@Valid OptionalPageReqVO pageReqVO) {
        PageResult<OptionalDO> pageResult = keywordsService.getKeywordsPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, OptionalRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出b2b-关键字 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportKeywordsExcel(@Valid OptionalPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<OptionalDO> list = keywordsService.getKeywordsPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "b2b-关键字.xls", "数据", OptionalRespVO.class,
                        BeanUtils.toBean(list, OptionalRespVO.class));
    }

}