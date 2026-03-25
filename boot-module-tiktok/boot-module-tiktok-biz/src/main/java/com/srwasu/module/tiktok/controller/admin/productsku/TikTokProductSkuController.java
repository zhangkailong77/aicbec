package com.srwasu.module.tiktok.controller.admin.productsku;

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

import com.srwasu.module.tiktok.controller.admin.productsku.vo.*;
import com.srwasu.module.tiktok.dal.dataobject.productsku.TikTokProductSkuDO;
import com.srwasu.module.tiktok.service.productsku.TikTokProductSkuService;

@Tag(name = "管理后台 - TikTok -商品SKU")
@RestController
@RequestMapping("/tiktok/productSku")
@Validated
public class TikTokProductSkuController {

    @Resource
    private TikTokProductSkuService productSkuService;

    @PostMapping("/create")
    @Operation(summary = "TikTok-创建商品SKU")
    @PreAuthorize("@ss.hasPermission('tiktok:product-sku:create')")
    public CommonResult<Long> createProductSku(@Valid @RequestBody TikTokProductSkuSaveReqVO createReqVO) {
        return success(productSkuService.createProductSku(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "TikTok-更新商品SKU")
    @PreAuthorize("@ss.hasPermission('tiktok:product-sku:update')")
    public CommonResult<Boolean> updateProductSku(@Valid @RequestBody TikTokProductSkuSaveReqVO updateReqVO) {
        productSkuService.updateProductSku(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "TikTok-删除商品SKU")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('tiktok:product-sku:delete')")
    public CommonResult<Boolean> deleteProductSku(@RequestParam("id") Long id) {
        productSkuService.deleteProductSku(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "TikTok-获得商品SKU")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('tiktok:product-sku:query')")
    public CommonResult<TikTokProductSkuRespVO> getProductSku(@RequestParam("id") Long id) {
        TikTokProductSkuDO productSku = productSkuService.getProductSku(id);
        return success(BeanUtils.toBean(productSku, TikTokProductSkuRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "TikTok-获得商品SKU分页")
    @PreAuthorize("@ss.hasPermission('tiktok:product-sku:query')")
    public CommonResult<PageResult<TikTokProductSkuRespVO>> getProductSkuPage(@Valid TikTokProductSkuPageReqVO pageReqVO) {
        PageResult<TikTokProductSkuDO> pageResult = productSkuService.getProductSkuPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, TikTokProductSkuRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "TikTok-导出商品SKU Excel")
    @PreAuthorize("@ss.hasPermission('tiktok:product-sku:export')")
    @OperateLog(type = EXPORT)
    public void exportProductSkuExcel(@Valid TikTokProductSkuPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<TikTokProductSkuDO> list = productSkuService.getProductSkuPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "商品SKU.xls", "数据", TikTokProductSkuRespVO.class,
                        BeanUtils.toBean(list, TikTokProductSkuRespVO.class));
    }
    @PostMapping("/queryProdectSkuPage")
    @Operation(summary = "TikTok-获得商品SKUList分页")
    public CommonResult<PageResult<TikTokProductSkuRespVO>> queryProdectSkuPage(@RequestBody TikTokProductSkuPageReqVO pageReqVO){
        return success(productSkuService.queryProdectSkuPage(pageReqVO));
    }
    @GetMapping("/updateStockById/{skuId}/{stock}")
    @Operation(summary = "TikTok-修改商品SKU 库存")
    public CommonResult<Boolean> updateStockById(@PathVariable("skuId") String skuId,@PathVariable("stock") Integer stock){
        return success(productSkuService.updateStockById(skuId,stock));
    }

}