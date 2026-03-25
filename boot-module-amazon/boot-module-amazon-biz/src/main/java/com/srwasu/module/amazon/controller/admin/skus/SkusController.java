package com.srwasu.module.amazon.controller.admin.skus;

import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;


import javax.annotation.security.PermitAll;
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

import com.srwasu.module.amazon.controller.admin.skus.vo.*;
import com.srwasu.module.amazon.dal.dataobject.skus.SkusDO;
import com.srwasu.module.amazon.service.skus.SkusService;

@Tag(name = "亚马逊管理后台 - 商品规格")
@RestController
@RequestMapping("/amazon/skus")
@Validated
public class SkusController {

    @Resource
    private SkusService skusService;

    @PostMapping("/create")
    @Operation(summary = "创建商品规格")
//    @PreAuthorize("@ss.hasPermission('amazon:skus:create')")
    @PermitAll
    public CommonResult<Integer> createSkus(@Valid @RequestBody SkusSaveReqVO createReqVO) {
        return success(skusService.createSkus(createReqVO));
    }
    @PostMapping("/createList")
    @Operation(summary = "批量创建商品规格")
//    @PreAuthorize("@ss.hasPermission('amazon:skus:create')")
    @PermitAll
    public CommonResult<Boolean> createSkusList(@Valid @RequestBody List<SkusSaveReqVO> createReqVO) {
        skusService.deleteSkusList(3);
        return success(skusService.createSkusList(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新商品规格")
    @PreAuthorize("@ss.hasPermission('amazon:skus:update')")
    public CommonResult<Boolean> updateSkus(@Valid @RequestBody SkusSaveReqVO updateReqVO) {
        skusService.updateSkus(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除商品规格")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('amazon:skus:delete')")
    public CommonResult<Boolean> deleteSkus(@RequestParam("id") Integer id) {
        skusService.deleteSkus(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得商品规格")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('amazon:skus:query')")
    @PermitAll
    public CommonResult<SkusRespVO> getSkus(@RequestParam("id") Integer id) {
        SkusDO skus = skusService.getSkus(id);
        return success(BeanUtils.toBean(skus, SkusRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得商品规格分页")
    @PreAuthorize("@ss.hasPermission('amazon:skus:query')")
    public CommonResult<PageResult<SkusRespVO>> getSkusPage(@Valid SkusPageReqVO pageReqVO) {
        PageResult<SkusDO> pageResult = skusService.getSkusPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SkusRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出商品规格 Excel")
    @PreAuthorize("@ss.hasPermission('amazon:skus:export')")
    @OperateLog(type = EXPORT)
    public void exportSkusExcel(@Valid SkusPageReqVO pageReqVO,
                                HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SkusDO> list = skusService.getSkusPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "商品规格.xls", "数据", SkusRespVO.class,
                BeanUtils.toBean(list, SkusRespVO.class));
    }

}
