package com.srwasu.module.b2b.controller.admin.promotionproduct;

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

import com.srwasu.module.b2b.controller.admin.promotionproduct.vo.*;
import com.srwasu.module.b2b.dal.dataobject.promotionproduct.PromotionProductDO;
import com.srwasu.module.b2b.service.promotionproduct.PromotionProductService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - b2b-外贸直通车-产品")
@RestController
@RequestMapping("/b2b/promotion-product")
@Validated
public class PromotionProductController {

    @Resource
    private PromotionProductService promotionProductService;

    @PostMapping("/create")
    @Operation(summary = "创建b2b-外贸直通车-产品")
    @PermitAll
    public CommonResult<Long> createPromotionProduct(@Valid @RequestBody List<PromotionProductSaveReqVO> createReqVO) {
        return success(promotionProductService.createPromotionProduct(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新b2b-外贸直通车-产品")
    @PermitAll
    public CommonResult<Boolean> updatePromotionProduct(@Valid @RequestBody List<PromotionProductSaveReqVO> updateReqVO) {
        promotionProductService.updatePromotionProduct(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除b2b-外贸直通车-产品")
    @Parameter(name = "ids", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deletePromotionProduct(@RequestParam("id") String ids) {
        promotionProductService.deletePromotionProduct(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得b2b-外贸直通车-产品")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<PromotionProductRespVO> getPromotionProduct(@RequestParam("id") Long id) {
        PromotionProductDO promotionProduct = promotionProductService.getPromotionProduct(id);
        return success(BeanUtils.toBean(promotionProduct, PromotionProductRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得b2b-外贸直通车-产品分页")
    @PermitAll
    public CommonResult<PageResult<PromotionProductRespVO>> getPromotionProductPage(@Valid PromotionProductPageReqVO pageReqVO) {
        PageResult<PromotionProductDO> pageResult = promotionProductService.getPromotionProductPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, PromotionProductRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出b2b-外贸直通车-产品 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportPromotionProductExcel(@Valid PromotionProductPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<PromotionProductDO> list = promotionProductService.getPromotionProductPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "b2b-外贸直通车-产品.xls", "数据", PromotionProductRespVO.class,
                        BeanUtils.toBean(list, PromotionProductRespVO.class));
    }

}