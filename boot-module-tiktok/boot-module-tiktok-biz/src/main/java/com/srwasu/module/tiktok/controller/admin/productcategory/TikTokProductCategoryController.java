package com.srwasu.module.tiktok.controller.admin.productcategory;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.tiktok.controller.admin.productcategory.vo.TikTokProductCategoryPageReqVO;
import com.srwasu.module.tiktok.controller.admin.productcategory.vo.TikTokProductCategoryRespVO;
import com.srwasu.module.tiktok.controller.admin.productcategory.vo.TikTokProductCategorySaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.productcategory.TikTokProductCategoryDO;
import com.srwasu.module.tiktok.service.productcategory.TikTokProductCategoryService;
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

@Tag(name = "管理后台 - TikTok -商品分类")
@RestController
@RequestMapping("/tiktok/productCategory")
@Validated
public class TikTokProductCategoryController {

    @Resource
    private TikTokProductCategoryService productCategoryService;

    @PostMapping("/create")
    @Operation(summary = "TikTok-创建商品分类")
    //@PreAuthorize("@ss.hasPermission('tiktok:product-category:create')")
    @PermitAll
    public CommonResult<Long> createProductCategory(@Valid @RequestBody TikTokProductCategorySaveReqVO createReqVO) {
        return success(productCategoryService.createProductCategory(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "TikTok-更新商品分类")
    //@PreAuthorize("@ss.hasPermission('tiktok:product-category:update')")
    @PermitAll
    public CommonResult<Boolean> updateProductCategory(@Valid @RequestBody TikTokProductCategorySaveReqVO updateReqVO) {
        productCategoryService.updateProductCategory(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "TikTok-删除商品分类")
    @Parameter(name = "id", description = "编号", required = true)
    //@PreAuthorize("@ss.hasPermission('tiktok:product-category:delete')")
    @PermitAll
    public CommonResult<Boolean> deleteProductCategory(@RequestParam("id") Long id) {
        productCategoryService.deleteProductCategory(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "TikTok-获得商品分类")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    //@PreAuthorize("@ss.hasPermission('tiktok:product-category:query')")
    @PermitAll
    public CommonResult<TikTokProductCategoryRespVO> getProductCategory(@RequestParam("id") Long id) {
        TikTokProductCategoryDO productCategory = productCategoryService.getProductCategory(id);
        return success(BeanUtils.toBean(productCategory, TikTokProductCategoryRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "TikTok-获得商品分类分页")
    //@PreAuthorize("@ss.hasPermission('tiktok:product-category:query')")
    @PermitAll
    public CommonResult<PageResult<TikTokProductCategoryRespVO>> getProductCategoryPage(@Valid TikTokProductCategoryPageReqVO pageReqVO) {
        PageResult<TikTokProductCategoryDO> pageResult = productCategoryService.getProductCategoryPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, TikTokProductCategoryRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "TikTok-导出商品分类 Excel")
    //@PreAuthorize("@ss.hasPermission('tiktok:product-category:export')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportProductCategoryExcel(@Valid TikTokProductCategoryPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<TikTokProductCategoryDO> list = productCategoryService.getProductCategoryPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "商品分类.xls", "数据", TikTokProductCategoryRespVO.class,
                        BeanUtils.toBean(list, TikTokProductCategoryRespVO.class));
    }

    @GetMapping("queryProductCategorys")
    @Operation(summary = "TikTok-获取所有商品分类")
    public CommonResult<List<TikTokProductCategoryRespVO>> queryProductCategorys(){
        return success(productCategoryService.queryProductCategorys());
    }


}