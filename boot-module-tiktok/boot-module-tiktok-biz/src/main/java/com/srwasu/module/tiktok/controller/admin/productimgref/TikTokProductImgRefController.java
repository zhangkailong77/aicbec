package com.srwasu.module.tiktok.controller.admin.productimgref;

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

import com.srwasu.module.tiktok.controller.admin.productimgref.vo.*;
import com.srwasu.module.tiktok.dal.dataobject.productimgref.TikTokProductImgRefDO;
import com.srwasu.module.tiktok.service.productimgref.TikTokProductImgRefService;

@Tag(name = "管理后台 - TikTok-商品图片关联")
@RestController
@RequestMapping("/tiktok/product-img-ref")
@Validated
public class TikTokProductImgRefController {

    @Resource
    private TikTokProductImgRefService tikTokProductImgRefService;

    @PostMapping("/create")
    @Operation(summary = "创建TikTok-商品图片关联")
    @PreAuthorize("@ss.hasPermission('tiktok:product-img-ref:create')")
    public CommonResult<Long> createProductImgRef(@Valid @RequestBody TikTokProductImgRefSaveReqVO createReqVO) {
        return success(tikTokProductImgRefService.createProductImgRef(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新TikTok-商品图片关联")
    @PreAuthorize("@ss.hasPermission('tiktok:product-img-ref:update')")
    public CommonResult<Boolean> updateProductImgRef(@Valid @RequestBody TikTokProductImgRefSaveReqVO updateReqVO) {
        tikTokProductImgRefService.updateProductImgRef(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除TikTok-商品图片关联")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('tiktok:product-img-ref:delete')")
    public CommonResult<Boolean> deleteProductImgRef(@RequestParam("id") Long id) {
        tikTokProductImgRefService.deleteProductImgRef(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得TikTok-商品图片关联")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('tiktok:product-img-ref:query')")
    public CommonResult<TikTokProductImgRefRespVO> getProductImgRef(@RequestParam("id") Long id) {
        TikTokProductImgRefDO productImgRef = tikTokProductImgRefService.getProductImgRef(id);
        return success(BeanUtils.toBean(productImgRef, TikTokProductImgRefRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得TikTok-商品图片关联分页")
    @PreAuthorize("@ss.hasPermission('tiktok:product-img-ref:query')")
    public CommonResult<PageResult<TikTokProductImgRefRespVO>> getProductImgRefPage(@Valid TikTokProductImgRefPageReqVO pageReqVO) {
        PageResult<TikTokProductImgRefDO> pageResult = tikTokProductImgRefService.getProductImgRefPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, TikTokProductImgRefRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出TikTok-商品图片关联 Excel")
    @PreAuthorize("@ss.hasPermission('tiktok:product-img-ref:export')")
    @OperateLog(type = EXPORT)
    public void exportProductImgRefExcel(@Valid TikTokProductImgRefPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<TikTokProductImgRefDO> list = tikTokProductImgRefService.getProductImgRefPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "TikTok-商品图片关联.xls", "数据", TikTokProductImgRefRespVO.class,
                        BeanUtils.toBean(list, TikTokProductImgRefRespVO.class));
    }

}