package com.srwasu.module.amazon.controller.admin.goodscategory;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.module.amazon.controller.admin.goodscategory.vo.GoodsCategoryPageReqVO;
import com.srwasu.module.amazon.controller.admin.goodscategory.vo.GoodsCategoryRespVO;
import com.srwasu.module.amazon.dal.dataobject.goodscategory.GoodsCategoryDO;
import com.srwasu.module.amazon.service.goodscategory.GoodsCategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

import static com.srwasu.framework.common.pojo.CommonResult.success;

@Tag(name = "亚马逊管理后台 - 商品分类")
@RestController
@RequestMapping("/amazon/goods-category")
@Validated
public class GoodsCategoryController {

    @Resource
    private GoodsCategoryService goodsCategoryService;

//    @PostMapping("/create")
//    @Operation(summary = "创建商品分类")
//    @PreAuthorize("@ss.hasPermission('amazon:goods-category:create')")
//    public CommonResult<Integer> createGoodsCategory(@Valid @RequestBody GoodsCategorySaveReqVO createReqVO) {
//        return success(goodsCategoryService.createGoodsCategory(createReqVO));
//    }
//
//    @PutMapping("/update")
//    @Operation(summary = "更新商品分类")
//    @PreAuthorize("@ss.hasPermission('amazon:goods-category:update')")
//    public CommonResult<Boolean> updateGoodsCategory(@Valid @RequestBody GoodsCategorySaveReqVO updateReqVO) {
//        goodsCategoryService.updateGoodsCategory(updateReqVO);
//        return success(true);
//    }
//
//    @DeleteMapping("/delete")
//    @Operation(summary = "删除商品分类")
//    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('amazon:goods-category:delete')")
//    public CommonResult<Boolean> deleteGoodsCategory(@RequestParam("id") Integer id) {
//        goodsCategoryService.deleteGoodsCategory(id);
//        return success(true);
//    }
//
//    @GetMapping("/get")
//    @Operation(summary = "获得商品分类")
//    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('amazon:goods-category:query')")
//    public CommonResult<GoodsCategoryRespVO> getGoodsCategory(@RequestParam("id") Integer id) {
//        GoodsCategoryDO goodsCategory = goodsCategoryService.getGoodsCategory(id);
//        return success(BeanUtils.toBean(goodsCategory, GoodsCategoryRespVO.class));
//    }
//
    @GetMapping("/page")
    @Operation(summary = "获得商品分类分页")
//    @PreAuthorize("@ss.hasPermission('amazon:goods-category:query')")
    @PermitAll
    public CommonResult<PageResult<GoodsCategoryRespVO>> getGoodsCategoryPage(@Valid GoodsCategoryPageReqVO pageReqVO) {
        PageResult<GoodsCategoryDO> pageResult = goodsCategoryService.getGoodsCategoryPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, GoodsCategoryRespVO.class));
    }
//
//    @GetMapping("/export-excel")
//    @Operation(summary = "导出商品分类 Excel")
//    @PreAuthorize("@ss.hasPermission('amazon:goods-category:export')")
//    @OperateLog(type = EXPORT)
//    public void exportGoodsCategoryExcel(@Valid GoodsCategoryPageReqVO pageReqVO,
//                                         HttpServletResponse response) throws IOException {
//        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
//        List<GoodsCategoryDO> list = goodsCategoryService.getGoodsCategoryPage(pageReqVO).getList();
//        // 导出 Excel
//        ExcelUtils.write(response, "商品分类.xls", "数据", GoodsCategoryRespVO.class,
//                BeanUtils.toBean(list, GoodsCategoryRespVO.class));
//    }

    @GetMapping("/getTree")
    @Operation(summary = "获得亚马逊-商品类别树")
    @PermitAll
    public CommonResult<List<?>> getGoodsCategoryTree() {
        List<?> trees = goodsCategoryService.buildTree();
        return CommonResult.success(trees);
    }


    @GetMapping("/fill-child")
    @Operation(summary = "亚马逊-构建商品类别树")
    @Parameter(name = "id", description = "编号，id为null时全表填充", required = false, example = "1024")
    @PermitAll
    public CommonResult<Boolean> toFillChild(@RequestParam(value = "id",required = false) Long id) {
        Boolean isSuccess = goodsCategoryService.fillChild(id);
        return success(isSuccess);
    }
}
