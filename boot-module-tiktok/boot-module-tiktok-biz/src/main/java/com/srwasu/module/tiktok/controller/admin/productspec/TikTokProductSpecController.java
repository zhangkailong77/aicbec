package com.srwasu.module.tiktok.controller.admin.productspec;

import org.springframework.web.bind.annotation.*;

import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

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

import com.srwasu.module.tiktok.controller.admin.productspec.vo.*;
import com.srwasu.module.tiktok.dal.dataobject.productspec.TikTokProductSpecDO;
import com.srwasu.module.tiktok.service.productspec.TikTokProductSpecService;

@Tag(name = "管理后台 - TikTok -商品规格")
@RestController
@RequestMapping("/tiktok/productSpec")
@Validated
public class TikTokProductSpecController {

    @Resource
    private TikTokProductSpecService productSpecService;

    @PostMapping("/create")
    @Operation(summary = "TikTok-创建商品规格")
    @PreAuthorize("@ss.hasPermission('tiktok:product-spec:create')")
    public CommonResult<Long> createProductSpec(@Valid @RequestBody TikTokProductSpecSaveReqVO createReqVO) {
        return success(productSpecService.createProductSpec(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "TikTok-更新商品规格")
    @PreAuthorize("@ss.hasPermission('tiktok:product-spec:update')")
    public CommonResult<Boolean> updateProductSpec(@Valid @RequestBody TikTokProductSpecSaveReqVO updateReqVO) {
        productSpecService.updateProductSpec(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "TikTok-删除商品规格")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('tiktok:product-spec:delete')")
    public CommonResult<Boolean> deleteProductSpec(@RequestParam("id") Long id) {
        productSpecService.deleteProductSpec(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "TikTok-获得商品规格")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('tiktok:product-spec:query')")
    public CommonResult<TikTokProductSpecRespVO> getProductSpec(@RequestParam("id") Long id) {
        TikTokProductSpecDO productSpec = productSpecService.getProductSpec(id);
        return success(BeanUtils.toBean(productSpec, TikTokProductSpecRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "TikTok-获得商品规格分页")
    @PreAuthorize("@ss.hasPermission('tiktok:product-spec:query')")
    public CommonResult<PageResult<TikTokProductSpecRespVO>> getProductSpecPage(@Valid TikTokProductSpecPageReqVO pageReqVO) {
        PageResult<TikTokProductSpecDO> pageResult = productSpecService.getProductSpecPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, TikTokProductSpecRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "TikTok-导出商品规格 Excel")
    @PreAuthorize("@ss.hasPermission('tiktok:product-spec:export')")
    @OperateLog(type = EXPORT)
    public void exportProductSpecExcel(@Valid TikTokProductSpecPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<TikTokProductSpecDO> list = productSpecService.getProductSpecPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "商品规格.xls", "数据", TikTokProductSpecRespVO.class,
                        BeanUtils.toBean(list, TikTokProductSpecRespVO.class));
    }

}