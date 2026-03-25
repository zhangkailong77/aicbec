package com.srwasu.module.ozon.controller.admin.order;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.module.ozon.controller.admin.order.dto.OrderRespDTO;
import com.srwasu.module.ozon.controller.admin.order.dto.OrderSaveReqDTO;
import com.srwasu.module.ozon.service.order.IOrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.validation.Valid;
import java.util.List;
import java.util.Map;

import static com.srwasu.framework.common.pojo.CommonResult.success;

/**
 * <p>
 * ozon订单表 前端控制器
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@RestController("OzonOrderController")
@RequestMapping("/ozon/orders")
@Tag(name = "ozon - 订单接口")
@Validated
public class OrderController {

    @Resource
    private IOrderService orderService;

    // 获取订单过滤选项
    @GetMapping("/filter-options")
    @Operation(summary = "获取订单过滤选项")
    @PermitAll
    public CommonResult<Map<String, List<Map<String, Object>>>> getOrderFilterOptions(
            @RequestParam Long storeId,
            @RequestParam Long matchId) {
        Map<String, List<Map<String, Object>>> options = orderService.getOrderFilterOptions(storeId, matchId);
        return success(options);
    }

    // 获取所有订单
    @GetMapping
    @Operation(summary = "获取所有订单")
    @PermitAll
    public CommonResult<List<OrderRespDTO>> getOrders(
            @RequestParam Long storeId,
            @RequestParam Long matchId) {
        return success(orderService.getAllOrders(storeId, matchId));
    }

    // 创建订单
    @PostMapping()
    @Operation(summary = "创建订单")
    @PermitAll
    public CommonResult<Boolean> createOrder(@Valid @RequestBody OrderSaveReqDTO newData) {
        orderService.createOrder(newData);
        return success(true);
    }

    // 获取指定订单的信息
    @GetMapping("/{id}")
    @Operation(summary = "获取指定订单的信息")
    @Parameter(name = "id", description = "订单ID", required = true)
    @PermitAll
    public CommonResult<OrderRespDTO> getOrderById(
            @PathVariable Long id,
            @RequestParam Long storeId,
            @RequestParam Long matchId) {
        return success(orderService.getOrderById(id, storeId, matchId));
    }

    // 指定订单追踪号码
    @PutMapping("/{id}/track")
    @Operation(summary = "指定订单追踪号码")
    @Parameter(name = "id", description = "订单ID", required = true)
    public CommonResult<Boolean> assignTraceNumber(
            @PathVariable Long id,
            @Valid @RequestBody OrderSaveReqDTO newData) {
        orderService.assignTraceNumber(id, newData, newData.getStoreId(), newData.getMatchId());
        return success(true);
    }
}
