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
import com.srwasu.module.aliexpress.dal.dataobject.goods.GoodsBasicAttrDO;
import com.srwasu.module.aliexpress.service.goods.GoodsBasicAttrService;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 速卖通-商品基本属性")
@RestController
@RequestMapping("/aliexpress/goods-basic-attr")
@Validated
public class GoodsBasicAttrController {

    @Resource
    private GoodsBasicAttrService goodsBasicAttrService;

    @PostMapping("/create")
    @Operation(summary = "创建速卖通-商品基本属性")
    @PreAuthorize("@ss.hasPermission('aliexpress:goods-basic-attr:create')")
    public CommonResult<Long> createGoodsBasicAttr(@Valid @RequestBody GoodsBasicAttrSaveReqVO createReqVO) {
        return success(goodsBasicAttrService.createGoodsBasicAttr(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新速卖通-商品基本属性")
    @PreAuthorize("@ss.hasPermission('aliexpress:goods-basic-attr:update')")
    public CommonResult<Boolean> updateGoodsBasicAttr(@Valid @RequestBody GoodsBasicAttrSaveReqVO updateReqVO) {
        goodsBasicAttrService.updateGoodsBasicAttr(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除速卖通-商品基本属性")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('aliexpress:goods-basic-attr:delete')")
    public CommonResult<Boolean> deleteGoodsBasicAttr(@RequestParam("id") Long id) {
        goodsBasicAttrService.deleteGoodsBasicAttr(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得速卖通-商品基本属性")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('aliexpress:goods-basic-attr:query')")
    public CommonResult<GoodsBasicAttrRespVO> getGoodsBasicAttr(@RequestParam("id") Long id) {
        GoodsBasicAttrDO goodsBasicAttr = goodsBasicAttrService.getGoodsBasicAttr(id);
        return success(BeanUtils.toBean(goodsBasicAttr, GoodsBasicAttrRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得速卖通-商品基本属性分页")
    @PreAuthorize("@ss.hasPermission('aliexpress:goods-basic-attr:query')")
    public CommonResult<PageResult<GoodsBasicAttrRespVO>> getGoodsBasicAttrPage(@Valid GoodsBasicAttrPageReqVO pageReqVO) {
        PageResult<GoodsBasicAttrDO> pageResult = goodsBasicAttrService.getGoodsBasicAttrPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, GoodsBasicAttrRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出速卖通-商品基本属性 Excel")
    @PreAuthorize("@ss.hasPermission('aliexpress:goods-basic-attr:export')")
    @OperateLog(type = EXPORT)
    public void exportGoodsBasicAttrExcel(@Valid GoodsBasicAttrPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<GoodsBasicAttrDO> list = goodsBasicAttrService.getGoodsBasicAttrPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "速卖通-商品基本属性.xls", "数据", GoodsBasicAttrRespVO.class,
                        BeanUtils.toBean(list, GoodsBasicAttrRespVO.class));
    }

}