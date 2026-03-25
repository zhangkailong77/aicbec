package com.srwasu.module.tiktok.controller.admin.productcategorybrand;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.tiktok.controller.admin.productcategorybrand.vo.TikTokProductCategoryBrandPageReqVO;
import com.srwasu.module.tiktok.controller.admin.productcategorybrand.vo.TikTokProductCategoryBrandRespVO;
import com.srwasu.module.tiktok.controller.admin.productcategorybrand.vo.TikTokProductCategoryBrandSaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.productcategorybrand.TikTokProductCategoryBrandDO;
import com.srwasu.module.tiktok.service.productcategorybrand.TikTokProductCategoryBrandService;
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

@Tag(name = "管理后台 - TikTok -商品分类品牌")
@RestController
@RequestMapping("/tiktok/productCategoryBrand")
@Validated
public class TikTokProductCategoryBrandController {

    @Resource
    private TikTokProductCategoryBrandService productCategoryBrandService;

    @PostMapping("/create")
    @Operation(summary = "TikTok-创建商品分类品牌")
    //@PreAuthorize("@ss.hasPermission('tiktok:product-category-brand:create')")
    @PermitAll
    public CommonResult<Long> createProductCategoryBrand(@Valid @RequestBody TikTokProductCategoryBrandSaveReqVO createReqVO) {
        return success(productCategoryBrandService.createProductCategoryBrand(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "TikTok-更新商品分类品牌")
    //@PreAuthorize("@ss.hasPermission('tiktok:product-category-brand:update')")
    @PermitAll
    public CommonResult<Boolean> updateProductCategoryBrand(@Valid @RequestBody TikTokProductCategoryBrandSaveReqVO updateReqVO) {
        productCategoryBrandService.updateProductCategoryBrand(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "TikTok-删除商品分类品牌")
    @Parameter(name = "id", description = "编号", required = true)
    //@PreAuthorize("@ss.hasPermission('tiktok:product-category-brand:delete')")
    @PermitAll
    public CommonResult<Boolean> deleteProductCategoryBrand(@RequestParam("id") Long id) {
        productCategoryBrandService.deleteProductCategoryBrand(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "TikTok-获得商品分类品牌")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    //@PreAuthorize("@ss.hasPermission('tiktok:product-category-brand:query')")
    @PermitAll
    public CommonResult<TikTokProductCategoryBrandRespVO> getProductCategoryBrand(@RequestParam("id") Long id) {
        TikTokProductCategoryBrandDO productCategoryBrand = productCategoryBrandService.getProductCategoryBrand(id);
        return success(BeanUtils.toBean(productCategoryBrand, TikTokProductCategoryBrandRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "TikTok-获得商品分类品牌分页")
    //@PreAuthorize("@ss.hasPermission('tiktok:product-category-brand:query')")
    @PermitAll
    public CommonResult<PageResult<TikTokProductCategoryBrandRespVO>> getProductCategoryBrandPage(@Valid TikTokProductCategoryBrandPageReqVO pageReqVO) {
        PageResult<TikTokProductCategoryBrandDO> pageResult = productCategoryBrandService.getProductCategoryBrandPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, TikTokProductCategoryBrandRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "TikTok-导出商品分类品牌 Excel")
    //@PreAuthorize("@ss.hasPermission('tiktok:product-category-brand:export')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportProductCategoryBrandExcel(@Valid TikTokProductCategoryBrandPageReqVO pageReqVO,
                                                HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<TikTokProductCategoryBrandDO> list = productCategoryBrandService.getProductCategoryBrandPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "商品分类品牌.xls", "数据", TikTokProductCategoryBrandRespVO.class,
                BeanUtils.toBean(list, TikTokProductCategoryBrandRespVO.class));
    }

    @GetMapping("/queryBrandListByCategory/{categoryId}")
    @Operation(summary = "TikTok- 通过分类ID获取品牌列表")
    @Parameter(name = "categoryId", description = "商品分类ID", required = true, example = "1")
    public CommonResult<List<TikTokProductCategoryBrandRespVO>> queryBrandListByCategory(@PathVariable("categoryId") String categoryId) {
        return success(productCategoryBrandService.queryBrandListByCategory(categoryId));
    }


}