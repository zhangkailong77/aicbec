package com.srwasu.module.aliexpress.controller.admin.cart;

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

import com.srwasu.module.aliexpress.controller.admin.cart.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.cart.CartDO;
import com.srwasu.module.aliexpress.service.cart.CartService;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 速卖通-我的购物车")
@RestController
@RequestMapping("/aliexpress/cart")
@Validated
public class CartController {

    @Resource
    private CartService cartService;

    @PostMapping("/create")
    @Operation(summary = "创建速卖通-我的购物车")
    @PreAuthorize("@ss.hasPermission('aliexpress:cart:create')")
    public CommonResult<Long> createCart(@Valid @RequestBody CartSaveReqVO createReqVO) {
        return success(cartService.createCart(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新速卖通-我的购物车")
    @PreAuthorize("@ss.hasPermission('aliexpress:cart:update')")
    public CommonResult<Boolean> updateCart(@Valid @RequestBody CartSaveReqVO updateReqVO) {
        cartService.updateCart(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除速卖通-我的购物车")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('aliexpress:cart:delete')")
    public CommonResult<Boolean> deleteCart(@RequestParam("id") Long id) {
        cartService.deleteCart(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得速卖通-我的购物车")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('aliexpress:cart:query')")
    public CommonResult<CartRespVO> getCart(@RequestParam("id") Long id) {
        CartDO cart = cartService.getCart(id);
        return success(BeanUtils.toBean(cart, CartRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得速卖通-我的购物车分页")
    @PreAuthorize("@ss.hasPermission('aliexpress:cart:query')")
    public CommonResult<PageResult<CartRespVO>> getCartPage(@Valid CartPageReqVO pageReqVO) {
        PageResult<CartDO> pageResult = cartService.getCartPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CartRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出速卖通-我的购物车 Excel")
    @PreAuthorize("@ss.hasPermission('aliexpress:cart:export')")
    @OperateLog(type = EXPORT)
    public void exportCartExcel(@Valid CartPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CartDO> list = cartService.getCartPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "速卖通-我的购物车.xls", "数据", CartRespVO.class,
                        BeanUtils.toBean(list, CartRespVO.class));
    }

}