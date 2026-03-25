package com.srwasu.module.tiktok.controller.admin.orders;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.tiktok.controller.admin.orders.vo.OrdersPageReqVO;
import com.srwasu.module.tiktok.controller.admin.orders.vo.OrdersRespVO;
import com.srwasu.module.tiktok.controller.admin.orders.vo.OrdersSaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.orders.TiktokOrdersDO;
import com.srwasu.module.tiktok.service.orders.TiktokOrdersService;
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

@Tag(name = "管理后台 - tiktok订单")
@RestController
@RequestMapping("/tiktok/orders")
@Validated
public class TiktokOrdersController {

    @Resource
    private TiktokOrdersService ordersService;

    @PostMapping("/create")
    @Operation(summary = "创建tiktok订单")
    //@PreAuthorize("@ss.hasPermission('tiktok:orders:create')")
    @PermitAll
    public CommonResult<Long> createOrders(@Valid @RequestBody OrdersSaveReqVO createReqVO) {
        return success(ordersService.createOrders(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新tiktok订单")
    //@PreAuthorize("@ss.hasPermission('tiktok:orders:update')")
    @PermitAll
    public CommonResult<Boolean> updateOrders(@Valid @RequestBody OrdersSaveReqVO updateReqVO) {
        ordersService.updateOrders(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除tiktok订单")
    @Parameter(name = "id", description = "编号", required = true)
    //@PreAuthorize("@ss.hasPermission('tiktok:orders:delete')")
    @PermitAll
    public CommonResult<Boolean> deleteOrders(@RequestParam("id") Long id) {
        ordersService.deleteOrders(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得tiktok订单")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    //@PreAuthorize("@ss.hasPermission('tiktok:orders:query')")
    @PermitAll
    public CommonResult<OrdersRespVO> getOrders(@RequestParam("id") Long id) {
        TiktokOrdersDO orders = ordersService.getOrders(id);
        return success(BeanUtils.toBean(orders, OrdersRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得tiktok订单分页")
    //@PreAuthorize("@ss.hasPermission('tiktok:orders:query')")
    @PermitAll
    public CommonResult<PageResult<OrdersRespVO>> getOrdersPage(@Valid OrdersPageReqVO pageReqVO) {
        PageResult<OrdersRespVO> pageResult = ordersService.getOrdersPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, OrdersRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出tiktok订单 Excel")
    //@PreAuthorize("@ss.hasPermission('tiktok:orders:export')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportOrdersExcel(@Valid OrdersPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<OrdersRespVO> list = ordersService.getOrdersPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "tiktok订单.xls", "数据", OrdersRespVO.class,
                        BeanUtils.toBean(list, OrdersRespVO.class));
    }

}