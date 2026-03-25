package com.srwasu.module.lazada.controller.admin.product;

import com.srwasu.module.lazada.utils.LazadaUserUtil;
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
import com.srwasu.framework.common.util.object.BeanUtils;
import static com.srwasu.framework.common.pojo.CommonResult.success;

import com.srwasu.framework.excel.core.util.ExcelUtils;

import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import static com.srwasu.framework.operatelog.core.enums.OperateTypeEnum.*;

import com.srwasu.module.lazada.controller.admin.product.vo.*;
import com.srwasu.module.lazada.dal.dataobject.product.LazadaProductDO;
import com.srwasu.module.lazada.service.product.LazadaProductService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - lazada商品")
@RestController
@RequestMapping("/lazada/product")
@Validated
public class LazadaProductController {

    @Resource
    private LazadaUserUtil  userUtil;

    @Resource
    private LazadaProductService lazadaProductService;

    @PostMapping("/create")
    @Operation(summary = "创建lazada商品")
    @PermitAll
    public CommonResult<Long> createProduct(@Valid @RequestBody ProductSaveReqVO createReqVO) {
        createReqVO.setSId(userUtil.getSid());
        return success(lazadaProductService.createProduct(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新lazada商品")
    @PermitAll
    public CommonResult<Boolean> updateProduct(@Valid @RequestBody ProductSaveReqVO updateReqVO) {
        lazadaProductService.updateProduct(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除lazada商品")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteProduct(@RequestParam("id") Long id) {
        lazadaProductService.deleteProduct(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得lazada商品")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<ProductRespVO> getProduct(@RequestParam("id") Long id) {
        LazadaProductDO product = lazadaProductService.getProduct(id);
        return success(BeanUtils.toBean(product, ProductRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得lazada商品分页")
    @PermitAll
    public CommonResult<PageResult<ProductRespVO>> getProductPage(@Valid ProductPageReqVO pageReqVO) {
        pageReqVO.setSId(userUtil.getSid());
        PageResult<LazadaProductDO> pageResult = lazadaProductService.getProductPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ProductRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出lazada商品 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportProductExcel(@Valid ProductPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<LazadaProductDO> list = lazadaProductService.getProductPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "lazada商品.xls", "数据", ProductRespVO.class,
                        BeanUtils.toBean(list, ProductRespVO.class));
    }

}