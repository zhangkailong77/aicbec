package com.srwasu.module.ozon.controller.admin.warehouse;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.module.ozon.controller.admin.warehouse.vo.WarehouseOptionVO;
import com.srwasu.module.ozon.controller.admin.warehouse.dto.WarehouseRespDTO;
import com.srwasu.module.ozon.controller.admin.warehouse.dto.WarehouseSaveReqDTO;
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
 * ozon仓库表 前端控制器
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@RestController("OzonWarehouseController")
@RequestMapping("/ozon/warehouses")
@Tag(name = "ozon - 仓库接口")
@Validated
public class WarehouseController {

    @Resource
    private IWarehouseService warehousesService;

    // 获取用户的所有仓库
    @GetMapping
    @Operation(summary = "获取用户的所有仓库")
    @PermitAll
    public CommonResult<List<WarehouseRespDTO>> getWarehouses(
            @RequestParam Long storeId,
            @RequestParam Long matchId) {
        return success(warehousesService.getAllWarehouses(storeId, matchId));
    }

    // 根据ID获取仓库
    @GetMapping("/{id}")
    @Operation(summary = "根据ID获取仓库")
    @Parameter(name = "id", description = "仓库ID", required = true)
    @PermitAll
    public CommonResult<WarehouseRespDTO> getWarehouseById(
            @PathVariable Long id,
            @RequestParam Long storeId,
            @RequestParam Long matchId) {
        return success(warehousesService.getWarehouseById(id, storeId, matchId));
    }

    // 创建仓库
    @PostMapping
    @Operation(summary = "创建仓库")
    @PermitAll
    public CommonResult<Long> createWarehouse(@Valid @RequestBody WarehouseSaveReqDTO newData) {

        return success(warehousesService.createWarehouse(newData));
    }

    // 更新仓库
    @PutMapping("/{id}")
    @Operation(summary = "更新仓库")
    @Parameter(name = "id", description = "仓库ID", required = true)
    @PermitAll
    public CommonResult<Boolean> updateWarehouse(@PathVariable Long id, @Valid @RequestBody WarehouseSaveReqDTO newData) {
        warehousesService.updateWarehouse(id, newData);
        return success(true);
    }

    // 删除仓库
    @DeleteMapping("/{id}")
    @Operation(summary = "删除仓库")
    @Parameter(name = "id", description = "仓库ID", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteWarehouse(
            @PathVariable Long id,
            @RequestParam Long storeId,
            @RequestParam Long matchId) {
        warehousesService.deleteWarehouse(id, storeId, matchId);
        return success(true);
    }

    // 归档仓库
    @PutMapping("/{id}/archive")
    @Operation(summary = "归档仓库")
    @Parameter(name = "id", description = "仓库ID", required = true)
    @PermitAll
    public CommonResult<Boolean> archiveWarehouse(
            @PathVariable Long id,
            @RequestParam Long storeId,
            @RequestParam Long matchId) {
        warehousesService.archiveWarehouse(id, storeId, matchId);
        return success(true);
    }

    // 从归档中恢复仓库
    @PutMapping("/{id}/active")
    @Operation(summary = "从归档中恢复仓库")
    @Parameter(name = "id", description = "仓库ID", required = true)
    @PermitAll
    public CommonResult<Boolean> activeWarehouse(
            @PathVariable Long id,
            @RequestParam Long storeId,
            @RequestParam Long matchId) {
        warehousesService.activeWarehouse(id, storeId, matchId);
        return success(true);
    }

    // 获取仓库选项
    @GetMapping("/options")
    @Operation(summary = "获取仓库选项")
    @PermitAll
    public CommonResult<List<WarehouseOptionVO>> getWarehouseOptions(
            @RequestParam Long storeId,
            @RequestParam Long matchId) {
        List<WarehouseOptionVO> options = warehousesService.getWarehouseOptions(storeId, matchId);
        return success(options);
    }
}

