package com.srwasu.module.tiktok.controller.admin.productbundles;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.tiktok.controller.admin.productbundles.vo.ProductBundlesPageReqVO;
import com.srwasu.module.tiktok.controller.admin.productbundles.vo.ProductBundlesRespVO;
import com.srwasu.module.tiktok.controller.admin.productbundles.vo.ProductBundlesSaveReqVO;
import com.srwasu.module.tiktok.service.productbundles.ProductBundlesService;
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

@Tag(name = "管理后台 - tiktok产品捆绑包")
@RestController
@RequestMapping("/tiktok/product-bundles")
@Validated
public class ProductBundlesController {

    @Resource
    private ProductBundlesService productBundlesService;

    @PostMapping("/create")
    @Operation(summary = "创建tiktok产品捆绑包")
    //@PreAuthorize("@ss.hasPermission('tiktok:product-bundles:create')")
    @PermitAll
    public CommonResult<Long> createProductBundles(@Valid @RequestBody ProductBundlesSaveReqVO createReqVO) {
        return success(productBundlesService.createProductBundles(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新tiktok产品捆绑包")
    //@PreAuthorize("@ss.hasPermission('tiktok:product-bundles:update')")
    @PermitAll
    public CommonResult<Boolean> updateProductBundles(@Valid @RequestBody ProductBundlesSaveReqVO updateReqVO) {
        productBundlesService.updateProductBundles(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除tiktok产品捆绑包")
    @Parameter(name = "id", description = "编号", required = true)
    //@PreAuthorize("@ss.hasPermission('tiktok:product-bundles:delete')")
    @PermitAll
    public CommonResult<Boolean> deleteProductBundles(@RequestParam("id") Long id) {
        productBundlesService.deleteProductBundles(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得tiktok产品捆绑包")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    //@PreAuthorize("@ss.hasPermission('tiktok:product-bundles:query')")
    @PermitAll
    public CommonResult<ProductBundlesRespVO> getProductBundles(@RequestParam("id") Long id) {
        ProductBundlesRespVO productBundles = productBundlesService.getProductBundles(id);
        return success(BeanUtils.toBean(productBundles, ProductBundlesRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得tiktok产品捆绑包分页")
    //@PreAuthorize("@ss.hasPermission('tiktok:product-bundles:query')")
    @PermitAll
    public CommonResult<PageResult<ProductBundlesRespVO>> getProductBundlesPage(@Valid ProductBundlesPageReqVO pageReqVO) {
        PageResult<ProductBundlesRespVO> pageResult = productBundlesService.getProductBundlesPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ProductBundlesRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出tiktok产品捆绑包 Excel")
    //@PreAuthorize("@ss.hasPermission('tiktok:product-bundles:export')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportProductBundlesExcel(@Valid ProductBundlesPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProductBundlesRespVO> list = productBundlesService.getProductBundlesPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "tiktok产品捆绑包.xls", "数据", ProductBundlesRespVO.class,
                        BeanUtils.toBean(list, ProductBundlesRespVO.class));
    }

}