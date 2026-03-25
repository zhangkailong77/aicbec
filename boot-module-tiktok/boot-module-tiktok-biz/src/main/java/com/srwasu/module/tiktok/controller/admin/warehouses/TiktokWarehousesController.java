package com.srwasu.module.tiktok.controller.admin.warehouses;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.tiktok.controller.admin.warehouses.vo.WarehousesPageReqVO;
import com.srwasu.module.tiktok.controller.admin.warehouses.vo.WarehousesRespVO;
import com.srwasu.module.tiktok.controller.admin.warehouses.vo.WarehousesSaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.warehouses.TiktokWarehousesDO;
import com.srwasu.module.tiktok.service.warehouses.TiktokWarehousesService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

import static com.srwasu.framework.common.pojo.CommonResult.success;
import static com.srwasu.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - tiktok仓库")
@RestController
@RequestMapping("/tiktok/warehouses")
@Validated
public class TiktokWarehousesController {

    @Resource
    private TiktokWarehousesService warehousesService;

    @PostMapping("/create")
    @Operation(summary = "创建tiktok仓库")
    //@PreAuthorize("@ss.hasPermission('tiktok:warehouses:create')")
    @PermitAll
    public CommonResult<Integer> createWarehouses(@Valid @RequestBody WarehousesSaveReqVO createReqVO) {
        return success(warehousesService.createWarehouses(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新tiktok仓库")
    //@PreAuthorize("@ss.hasPermission('tiktok:warehouses:update')")
    @PermitAll
    public CommonResult<Boolean> updateWarehouses(@Valid @RequestBody WarehousesSaveReqVO updateReqVO) {
        warehousesService.updateWarehouses(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除tiktok仓库")
    @Parameter(name = "id", description = "编号", required = true)
    //@PreAuthorize("@ss.hasPermission('tiktok:warehouses:delete')")
    @PermitAll
    public CommonResult<Boolean> deleteWarehouses(@RequestParam("id") Integer id) {
        warehousesService.deleteWarehouses(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得tiktok仓库")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    //@PreAuthorize("@ss.hasPermission('tiktok:warehouses:query')")
    @PermitAll
    public CommonResult<WarehousesRespVO> getWarehouses(@RequestParam("id") Integer id) {
        TiktokWarehousesDO warehouses = warehousesService.getWarehouses(id);
        return success(BeanUtils.toBean(warehouses, WarehousesRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得tiktok仓库分页")
    //@PreAuthorize("@ss.hasPermission('tiktok:warehouses:query')")
    @PermitAll
    public CommonResult<PageResult<WarehousesRespVO>> getWarehousesPage(@Valid WarehousesPageReqVO pageReqVO) {
        PageResult<TiktokWarehousesDO> pageResult = warehousesService.getWarehousesPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, WarehousesRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出tiktok仓库 Excel")
    //@PreAuthorize("@ss.hasPermission('tiktok:warehouses:export')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportWarehousesExcel(@Valid WarehousesPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<TiktokWarehousesDO> list = warehousesService.getWarehousesPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "tiktok仓库.xls", "数据", WarehousesRespVO.class,
                        BeanUtils.toBean(list, WarehousesRespVO.class));
    }

}