package com.srwasu.module.aliexpress.controller.admin.goodscategory;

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

import com.srwasu.module.aliexpress.controller.admin.goodscategory.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.goodscategory.AliExpGoodsCategoryDO;
import com.srwasu.module.aliexpress.service.goodscategory.AliExpGoodsCategoryService;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 速卖通-商品类别")
@RestController
@RequestMapping("/aliexpress/goods-category")
@Validated
public class AliExpGoodsCategoryController {

    @Resource
    private AliExpGoodsCategoryService aliExpGoodsCategoryService;

    @PostMapping("/create")
    @Operation(summary = "创建速卖通-商品类别")
//    @PreAuthorize("@ss.hasPermission('aliexpress:goods-category:create')")
    public CommonResult<Long> createGoodsCategory(@Valid @RequestBody AliExpGoodsCategorySaveReqVO createReqVO) {
        return success(aliExpGoodsCategoryService.createGoodsCategory(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新速卖通-商品类别")
//    @PreAuthorize("@ss.hasPermission('aliexpress:goods-category:update')")
    public CommonResult<Boolean> updateGoodsCategory(@Valid @RequestBody AliExpGoodsCategorySaveReqVO updateReqVO) {
        aliExpGoodsCategoryService.updateGoodsCategory(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除速卖通-商品类别")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('aliexpress:goods-category:delete')")
    public CommonResult<Boolean> deleteGoodsCategory(@RequestParam("id") Long id) {
        aliExpGoodsCategoryService.deleteGoodsCategory(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得速卖通-商品类别")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('aliexpress:goods-category:query')")
    public CommonResult<AliExpGoodsCategoryRespVO> getGoodsCategory(@RequestParam("id") Long id) {
        AliExpGoodsCategoryDO goodsCategory = aliExpGoodsCategoryService.getGoodsCategory(id);
        return success(BeanUtils.toBean(goodsCategory, AliExpGoodsCategoryRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得速卖通-商品类别分页")
//    @PreAuthorize("@ss.hasPermission('aliexpress:goods-category:query')")
    public CommonResult<PageResult<AliExpGoodsCategoryRespVO>> getGoodsCategoryPage(@Valid AliExpGoodsCategoryPageReqVO pageReqVO) {
        PageResult<AliExpGoodsCategoryDO> pageResult = aliExpGoodsCategoryService.getGoodsCategoryPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AliExpGoodsCategoryRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出速卖通-商品类别 Excel")
//    @PreAuthorize("@ss.hasPermission('aliexpress:goods-category:export')")
    @OperateLog(type = EXPORT)
    public void exportGoodsCategoryExcel(@Valid AliExpGoodsCategoryPageReqVO pageReqVO,
                                         HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<AliExpGoodsCategoryDO> list = aliExpGoodsCategoryService.getGoodsCategoryPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "速卖通-商品类别.xls", "数据", AliExpGoodsCategoryRespVO.class,
                BeanUtils.toBean(list, AliExpGoodsCategoryRespVO.class));
    }

    @GetMapping("/getTree")
    @Operation(summary = "获得速卖通-商品类别树")
    public CommonResult<List<?>> getGoodsCategoryTree(@RequestParam(value = "param",required = false)String param) {
        List trees = aliExpGoodsCategoryService.buildTree(param);
        return success(trees);
    }


    @GetMapping("/fill-child")
    @Operation(summary = "速卖通-构建商品类别树")
    @Parameter(name = "id", description = "编号，id为null时全表填充", required = false, example = "1024")
    public CommonResult<Boolean> toFillChild(@RequestParam(value = "id",required = false) Long id) {
        Boolean isSuccess = aliExpGoodsCategoryService.fillChild(id);
        return success(isSuccess);
    }

}