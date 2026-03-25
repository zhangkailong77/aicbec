package com.srwasu.module.aliexpress.controller.admin.order;

import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import java.util.*;
import java.io.IOException;

import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.CommonResult;

import static com.srwasu.framework.common.pojo.CommonResult.success;

import com.srwasu.framework.excel.core.util.ExcelUtils;

import com.srwasu.framework.operatelog.core.annotations.OperateLog;

import static com.srwasu.framework.operatelog.core.enums.OperateTypeEnum.*;

import com.srwasu.module.aliexpress.controller.admin.order.vo.*;
import com.srwasu.module.aliexpress.service.order.AliexpressOrderService;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 速卖通-订单")
@RestController
@RequestMapping("/aliexpress/order")
@Validated
public class AliexpressOrderController {

    @Resource
    private AliexpressOrderService orderService;

    @PostMapping("/create")
    @Operation(summary = "创建速卖通-订单")
//    @PreAuthorize("@ss.hasPermission('aliexpress:order:create')")
    public CommonResult<Long> createOrder(@Valid @RequestBody OrderSaveReqVO createReqVO) {
        return success(orderService.createOrder(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新速卖通-订单")
//    @PreAuthorize("@ss.hasPermission('aliexpress:order:update')")
    public CommonResult<Boolean> updateOrder(@Valid @RequestBody OrderSaveReqVO updateReqVO) {
        orderService.updateOrder(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除速卖通-订单")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('aliexpress:order:delete')")
    public CommonResult<Boolean> deleteOrder(@RequestParam("id") Long id) {
        orderService.deleteOrder(id);
        return success(true);
    }

    @GetMapping("/get/{id}")
    @Operation(summary = "获得速卖通-订单")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('aliexpress:order:query')")
    public CommonResult<OrderRespVO> getOrder(@PathVariable("id") Long id) {
        OrderRespVO order = orderService.getOrder(id);
        return success(order);
    }

    @PostMapping("/page")
    @Operation(summary = "获得速卖通-订单分页")
//    @PreAuthorize("@ss.hasPermission('aliexpress:order:query')")
    public CommonResult<PageResult<OrderRespVO>> getOrderPage(@Valid @RequestBody OrderPageReqVO pageReqVO) {
        PageResult<OrderRespVO> pageResult = orderService.getOrderPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出速卖通-订单 Excel")
//    @PreAuthorize("@ss.hasPermission('aliexpress:order:export')")
    @OperateLog(type = EXPORT)
    public void exportOrderExcel(@Valid OrderPageReqVO pageReqVO,
                                 HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<OrderRespVO> list = orderService.getOrderPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "速卖通-订单.xls", "数据", OrderRespVO.class,
                list);
    }

    @GetMapping("/reminderDelivery/{id}/{templateId}")
    @Operation(summary = "速卖通- 交易订单提醒发货")
    @Parameter(name = "id", description = "订单ID", required = true, example = "1")
    @Parameter(name = "templateId", description = "物流模板ID", required = true, example = "1")
    public CommonResult<Boolean> reminderDelivery(@PathVariable("id") String id, @PathVariable("templateId") String templateId) {
        return success(orderService.reminderDelivery(id, templateId));
    }

    @GetMapping("/reminderReceive/{id}")
    @Operation(summary = "速卖通- 交易订单提醒收货")
    @Parameter(name = "id", description = "订单ID", required = true, example = "1")
    public CommonResult<Boolean> reminderReceive(@PathVariable("id") String id) {
        return success(orderService.reminderReceive(id));
    }


}