package com.srwasu.module.amazon.controller.admin.orders;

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

import com.srwasu.module.amazon.controller.admin.orders.vo.*;
import com.srwasu.module.amazon.dal.dataobject.orders.OrdersDO;
import com.srwasu.module.amazon.service.orders.OrdersService;

@Tag(name = "亚马逊管理后台 - 物流订单")
@RestController
@RequestMapping("/amazon/orders")
@Validated
public class OrdersController {

    @Resource
    private OrdersService ordersService;

    @PostMapping("/create")
    @Operation(summary = "创建物流订单(亚马逊发货处理)")
//    @PreAuthorize("@ss.hasPermission('amazon:orders:create')")
    @PermitAll
    public CommonResult<Boolean> createOrders(@Valid @RequestBody OrdersSaveReqVO createReqVO) {
        return success(ordersService.createOrders(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新物流订单")
//    @PreAuthorize("@ss.hasPermission('amazon:orders:create')")
    @PermitAll
    public CommonResult<Boolean> updateOrders(@Valid @RequestBody OrdersSaveReqVO updateReqVO) {
        ordersService.updateOrders(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除物流订单")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('amazon:orders:create')")
    @PermitAll
    public CommonResult<Boolean> deleteOrders(@RequestParam("id") Integer id) {
        ordersService.deleteOrders(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得物流订单")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('amazon:orders:create')")
    @PermitAll
    public CommonResult<OrdersRespVO> getOrders(@RequestParam("id") Integer id) {
        OrdersDO orders = ordersService.getOrders(id);
        return success(BeanUtils.toBean(orders, OrdersRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得物流订单分页")
//    @PreAuthorize("@ss.hasPermission('amazon:orders:create')")
    @PermitAll
    public CommonResult<PageResult<OrdersRespVO>> getOrdersPage(@Valid OrdersPageReqVO pageReqVO) {
        PageResult<OrdersDO> pageResult = ordersService.getOrdersPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, OrdersRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出物流订单 Excel")
//    @PreAuthorize("@ss.hasPermission('amazon:orders:create')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportOrdersExcel(@Valid OrdersPageReqVO pageReqVO,
                                  HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<OrdersDO> list = ordersService.getOrdersPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "物流订单.xls", "数据", OrdersRespVO.class,
                BeanUtils.toBean(list, OrdersRespVO.class));
    }

}
