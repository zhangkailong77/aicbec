package com.srwasu.module.ozon.controller.admin.stock;


import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.module.ozon.controller.admin.stock.dto.StockRespDTO;
import com.srwasu.module.ozon.controller.admin.stock.dto.StockSaveReqDTO;
import com.srwasu.module.ozon.controller.admin.warehouse.dto.WarehouseRespDTO;
import com.srwasu.module.ozon.controller.admin.warehouse.dto.WarehouseSaveReqDTO;
import com.srwasu.module.ozon.service.stock.IStockService;
import com.srwasu.module.ozon.service.warehouse.IWarehouseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.validation.Valid;
import java.util.List;

import static com.srwasu.framework.common.pojo.CommonResult.success;

/**
 * <p>
 * ozon店铺表 前端控制器
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@RestController("OzonStockController")
@RequestMapping("/ozon/stocks")
@Tag(name = "ozon -店铺接口")
@Validated
public class StockController {

    @Resource
    private IStockService stockService;

    @GetMapping
    @Operation(summary = "获取用户的所有商品库存")
    @PermitAll
    public CommonResult<List<StockRespDTO>> getStocks(
            @RequestParam Long storeId,
            @RequestParam Long matchId) {
        return success(stockService.getStocks( storeId, matchId));
    }

    @PutMapping
    @Operation(summary = "更新库存数量")
    @PermitAll
    public CommonResult<Boolean> updateWarehouse(@Valid @RequestBody StockSaveReqDTO newData) {
        stockService.updateStock(newData);
        return success(true);
    }

    @GetMapping("/warehouse/{warehouseId}")
    @Operation(summary = "根据仓库ID获取指定仓库的库存")
    @Parameter(name = "warehouseId", description = "仓库ID", required = true)
    @PermitAll
    public CommonResult<List<StockRespDTO>> getWarehouseStocks(
            @PathVariable Long warehouseId,
            @RequestParam Long storeId,
            @RequestParam Long matchId) {
        return success(stockService.getStocksByWarehouse(warehouseId, storeId, matchId));
    }

    @GetMapping("/product/{productDetailId}")
    @Operation(summary = "根据商品ID获取库存信息")
    @Parameter(name = "productDetailId", description = "商品详情Id", required = true)
    @PermitAll
    public CommonResult<List<StockRespDTO>> getProductStocksByDetailId(
            @PathVariable Long productDetailId,
            @RequestParam Long storeId,
            @RequestParam Long matchId) {
        return success(stockService.getStocksByDetailId(productDetailId,storeId, matchId));
    }

    @GetMapping("/products")
    @Operation(summary = "获取所有商品对应的库存信息")
    @PermitAll
    public CommonResult<List<StockRespDTO>> getProductStocks(
            @RequestParam Long storeId,
            @RequestParam Long matchId) {
        return success(stockService.getProductStocks( storeId, matchId));
    }

}
