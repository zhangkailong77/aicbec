package com.srwasu.module.shopee.controller.admin.order;

import com.srwasu.framework.security.core.LoginUser;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.shopee.utils.ShopeeUserUtil;
import org.springframework.web.bind.annotation.*;

import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;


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

import com.srwasu.module.shopee.controller.admin.order.vo.*;
import com.srwasu.module.shopee.dal.dataobject.order.ShopeeOrderDO;
import com.srwasu.module.shopee.service.order.ShopeeOrderService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - shopee-订单")
@RestController
@RequestMapping("/shopee/order")
@Validated
public class ShopeeOrderController {

    @Resource
    private ShopeeOrderService shopeeOrderService;

    @Resource
    private ShopeeUserUtil userUtil;

    @PostMapping("/create")
    @Operation(summary = "创建shopee-订单")
    @PermitAll
    public CommonResult<Long> createOrder(@Valid @RequestBody OrderSaveReqVO createReqVO) {
        createReqVO.setSId(userUtil.getSid());
        return success(shopeeOrderService.createOrder(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新shopee-订单")
    @PermitAll
    public CommonResult<Boolean> updateOrder(@Valid @RequestBody OrderSaveReqVO updateReqVO) {
        shopeeOrderService.updateOrder(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除shopee-订单")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteOrder(@RequestParam("id") Long id) {
        shopeeOrderService.deleteOrder(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得shopee-订单")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<OrderRespVO> getOrder(@RequestParam("id") Long id) {
        ShopeeOrderDO order = shopeeOrderService.getOrder(id);
        return success(BeanUtils.toBean(order, OrderRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得shopee-订单分页")
    @PermitAll
    public CommonResult<PageResult<OrderRespVO>> getOrderPage(@Valid OrderPageReqVO pageReqVO) {
        pageReqVO.setSId(userUtil.getSid());
        PageResult<ShopeeOrderDO> pageResult = shopeeOrderService.getOrderPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, OrderRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出shopee-订单 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportOrderExcel(@Valid OrderPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ShopeeOrderDO> list = shopeeOrderService.getOrderPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "shopee-订单.xls", "数据", OrderRespVO.class,
                        BeanUtils.toBean(list, OrderRespVO.class));
    }

}