package com.srwasu.module.aliexpress.controller.admin.goods;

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

import com.srwasu.module.aliexpress.controller.admin.goods.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.goods.GoodsSpecsDO;
import com.srwasu.module.aliexpress.service.goods.GoodsSpecsService;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 速卖通-商品规格")
@RestController
@RequestMapping("/aliexpress/goods-specs")
@Validated
public class GoodsSpecsController {

    @Resource
    private GoodsSpecsService goodsSpecsService;

    @PostMapping("/create")
    @Operation(summary = "创建速卖通-商品规格")
    @PreAuthorize("@ss.hasPermission('aliexpress:goods-specs:create')")
    public CommonResult<Long> createGoodsSpecs(@Valid @RequestBody GoodsSpecsSaveReqVO createReqVO) {
        return success(goodsSpecsService.createGoodsSpecs(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新速卖通-商品规格")
    @PreAuthorize("@ss.hasPermission('aliexpress:goods-specs:update')")
    public CommonResult<Boolean> updateGoodsSpecs(@Valid @RequestBody GoodsSpecsSaveReqVO updateReqVO) {
        goodsSpecsService.updateGoodsSpecs(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除速卖通-商品规格")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('aliexpress:goods-specs:delete')")
    public CommonResult<Boolean> deleteGoodsSpecs(@RequestParam("id") Long id) {
        goodsSpecsService.deleteGoodsSpecs(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得速卖通-商品规格")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('aliexpress:goods-specs:query')")
    public CommonResult<GoodsSpecsRespVO> getGoodsSpecs(@RequestParam("id") Long id) {
        GoodsSpecsDO goodsSpecs = goodsSpecsService.getGoodsSpecs(id);
        return success(BeanUtils.toBean(goodsSpecs, GoodsSpecsRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得速卖通-商品规格分页")
    @PreAuthorize("@ss.hasPermission('aliexpress:goods-specs:query')")
    public CommonResult<PageResult<GoodsSpecsRespVO>> getGoodsSpecsPage(@Valid GoodsSpecsPageReqVO pageReqVO) {
        PageResult<GoodsSpecsDO> pageResult = goodsSpecsService.getGoodsSpecsPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, GoodsSpecsRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出速卖通-商品规格 Excel")
    @PreAuthorize("@ss.hasPermission('aliexpress:goods-specs:export')")
    @OperateLog(type = EXPORT)
    public void exportGoodsSpecsExcel(@Valid GoodsSpecsPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<GoodsSpecsDO> list = goodsSpecsService.getGoodsSpecsPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "速卖通-商品规格.xls", "数据", GoodsSpecsRespVO.class,
                        BeanUtils.toBean(list, GoodsSpecsRespVO.class));
    }

}