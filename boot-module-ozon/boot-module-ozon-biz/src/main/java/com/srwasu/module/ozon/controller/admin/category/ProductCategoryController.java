package com.srwasu.module.ozon.controller.admin.category;


import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.module.ozon.controller.admin.category.vo.CategoryVO;
import com.srwasu.module.ozon.service.category.IProductCategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.security.PermitAll;
import java.util.List;
import static com.srwasu.framework.common.pojo.CommonResult.success;

/**
 * <p>
 * ozon商品分类表 前端控制器
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@RestController("OzonProductCategoryController")
@RequestMapping("/ozon/productCategory")
@Tag(name = "ozon -分类接口")
@Validated
public class ProductCategoryController {

    @Autowired
    private IProductCategoryService categoryService;

    @GetMapping("/list")
    @Operation(summary = "获取所有分类")
    @PermitAll
    public CommonResult<List<CategoryVO>> getAllList(){
        return success(categoryService.getAllList());
    }

}
