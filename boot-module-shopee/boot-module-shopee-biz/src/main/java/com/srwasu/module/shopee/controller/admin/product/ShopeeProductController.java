package com.srwasu.module.shopee.controller.admin.product;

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

import com.srwasu.module.shopee.controller.admin.product.vo.*;
import com.srwasu.module.shopee.dal.dataobject.product.ShopeeProductDO;
import com.srwasu.module.shopee.service.product.ShopeeProductService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - shopee商品")
@RestController
@RequestMapping("/shopee/product")
@Validated
public class ShopeeProductController {

    @Resource
    private ShopeeProductService shopeeProductService;

    @Resource
    private ShopeeUserUtil userUtil;

    @PostMapping("/create")
    @Operation(summary = "创建shopee商品")
    @PermitAll
    public CommonResult<Long> createProduct(@Valid @RequestBody ShopeeProductSaveReqVO createReqVO) {
        createReqVO.setSId(userUtil.getSid());
        return success(shopeeProductService.createProduct(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新shopee商品")
    @PermitAll
    public CommonResult<Boolean> updateProduct(@Valid @RequestBody ShopeeProductSaveReqVO updateReqVO) {
        shopeeProductService.updateProduct(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除shopee商品")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteProduct(@RequestParam("id") String id) {
        shopeeProductService.deleteProduct(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得shopee商品")
    @Parameter(name = "ids", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<Object> getProduct(@RequestParam("ids") String ids) {
        List<ShopeeProductDO> product = shopeeProductService.getProduct(ids);
        return success(product);
    }


    @GetMapping("/getProduct")
    @Operation(summary = "获得shopee商品")
    @Parameter(name = "ids", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<Object>getProductData(@RequestParam("id") Long ids) {
        ShopeeProductDO product = shopeeProductService.getProductData(ids);
        return success(product);
    }

    @DeleteMapping("/upswept")
    @Operation(summary = "批量shopee商品上架")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult upsweptProducts(@RequestParam("id") String id,@RequestParam("status")Integer status) {
        shopeeProductService.upsweptProducts(id,status);
        return success(true);
    }
    @GetMapping("/page")
    @Operation(summary = "获得shopee商品分页")
    @PermitAll
    public CommonResult<PageResult<ShopeeProductRespVO>> getProductPage(@Valid ShopeeProductPageReqVO pageReqVO) {
        pageReqVO.setSId(userUtil.getSid());
        PageResult<ShopeeProductDO> pageResult = shopeeProductService.getProductPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ShopeeProductRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出shopee商品 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportProductExcel(@Valid ShopeeProductPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ShopeeProductDO> list = shopeeProductService.getProductPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "shopee商品.xls", "数据", ShopeeProductRespVO.class,
                        BeanUtils.toBean(list, ShopeeProductRespVO.class));
    }

}