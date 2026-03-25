package com.srwasu.module.b2b.controller.admin.maketcategory;

import org.springframework.web.bind.annotation.*;

import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import java.util.*;
import java.io.IOException;

import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import static com.srwasu.framework.common.pojo.CommonResult.success;

import com.srwasu.framework.excel.core.util.ExcelUtils;

import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import static com.srwasu.framework.operatelog.core.enums.OperateTypeEnum.*;

import com.srwasu.module.b2b.controller.admin.maketcategory.vo.*;
import com.srwasu.module.b2b.dal.dataobject.maketcategory.MaketCategoryDO;
import com.srwasu.module.b2b.service.maketcategory.MaketCategoryService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - b2b-市场类目")
@RestController
@RequestMapping("/b2b/maket-category")
@Validated
public class MaketCategoryController {

    @Resource
    private MaketCategoryService maketCategoryService;

    @PostMapping("/create")
    @Operation(summary = "创建b2b-市场类目")
    @PermitAll
    public CommonResult<Long> createMaketCategory(@Valid @RequestBody MaketCategorySaveReqVO createReqVO) {
        return success(maketCategoryService.createMaketCategory(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新b2b-市场类目")
    @PermitAll
    public CommonResult<Boolean> updateMaketCategory(@Valid @RequestBody MaketCategorySaveReqVO updateReqVO) {
        maketCategoryService.updateMaketCategory(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除b2b-市场类目")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteMaketCategory(@RequestParam("id") Long id) {
        maketCategoryService.deleteMaketCategory(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得b2b-市场类目")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<MaketCategoryRespVO> getMaketCategory(@RequestParam("id") Long id) {
        MaketCategoryDO maketCategory = maketCategoryService.getMaketCategory(id);
        return success(BeanUtils.toBean(maketCategory, MaketCategoryRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得b2b-市场类目分页")
    @PermitAll
    public CommonResult< String> getMaketCategoryPage(@Valid MaketCategoryPageReqVO pageReqVO) {

        return success( maketCategoryService.getMaketCategoryPage(pageReqVO));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出b2b-市场类目 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportMaketCategoryExcel(@Valid MaketCategoryPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<MaketCategoryDO> list = null;
        // 导出 Excel
        ExcelUtils.write(response, "b2b-市场类目.xls", "数据", MaketCategoryRespVO.class,
                        BeanUtils.toBean(list, MaketCategoryRespVO.class));
    }

}