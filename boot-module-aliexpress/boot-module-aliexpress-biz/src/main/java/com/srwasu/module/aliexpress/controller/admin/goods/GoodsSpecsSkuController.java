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
import com.srwasu.module.aliexpress.dal.dataobject.goods.GoodsSpecsSkuDO;
import com.srwasu.module.aliexpress.service.goods.GoodsSpecsSkuService;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 速卖通-商品规格-最小存货单位")
@RestController
@RequestMapping("/aliexpress/goods-specs-sku")
@Validated
public class GoodsSpecsSkuController {

    @Resource
    private GoodsSpecsSkuService goodsSpecsSkuService;

    @PostMapping("/create")
    @Operation(summary = "创建速卖通-商品规格-最小存货单位")
//    @PreAuthorize("@ss.hasPermission('aliexpress:goods-specs-sku:create')")
    public CommonResult<Long> createGoodsSpecsSku(@Valid @RequestBody GoodsSpecsSkuSaveReqVO createReqVO) {
        return success(goodsSpecsSkuService.createGoodsSpecsSku(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新速卖通-商品规格-最小存货单位")
//    @PreAuthorize("@ss.hasPermission('aliexpress:goods-specs-sku:update')")
    public CommonResult<Boolean> updateGoodsSpecsSku(@Valid @RequestBody GoodsSpecsSkuSaveReqVO updateReqVO) {
        goodsSpecsSkuService.updateGoodsSpecsSku(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除速卖通-商品规格-最小存货单位")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('aliexpress:goods-specs-sku:delete')")
    public CommonResult<Boolean> deleteGoodsSpecsSku(@RequestParam("id") Long id) {
        goodsSpecsSkuService.deleteGoodsSpecsSku(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得速卖通-商品规格-最小存货单位")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('aliexpress:goods-specs-sku:query')")
    public CommonResult<GoodsSpecsSkuRespVO> getGoodsSpecsSku(@RequestParam("id") Long id) {
        GoodsSpecsSkuDO goodsSpecsSku = goodsSpecsSkuService.getGoodsSpecsSku(id);
        return success(BeanUtils.toBean(goodsSpecsSku, GoodsSpecsSkuRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得速卖通-商品规格-最小存货单位分页")
//    @PreAuthorize("@ss.hasPermission('aliexpress:goods-specs-sku:query')")
    public CommonResult<PageResult<GoodsSpecsSkuRespVO>> getGoodsSpecsSkuPage(@Valid GoodsSpecsSkuPageReqVO pageReqVO) {
        PageResult<GoodsSpecsSkuDO> pageResult = goodsSpecsSkuService.getGoodsSpecsSkuPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, GoodsSpecsSkuRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出速卖通-商品规格-最小存货单位 Excel")
//    @PreAuthorize("@ss.hasPermission('aliexpress:goods-specs-sku:export')")
    @OperateLog(type = EXPORT)
    public void exportGoodsSpecsSkuExcel(@Valid GoodsSpecsSkuPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<GoodsSpecsSkuDO> list = goodsSpecsSkuService.getGoodsSpecsSkuPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "速卖通-商品规格-最小存货单位.xls", "数据", GoodsSpecsSkuRespVO.class,
                        BeanUtils.toBean(list, GoodsSpecsSkuRespVO.class));
    }

}