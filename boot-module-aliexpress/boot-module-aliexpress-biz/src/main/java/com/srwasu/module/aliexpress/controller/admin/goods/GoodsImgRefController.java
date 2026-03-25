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
import com.srwasu.module.aliexpress.dal.dataobject.goods.GoodsImgRefDO;
import com.srwasu.module.aliexpress.service.goods.GoodsImgRefService;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 速卖通-商品图片关联")
@RestController
@RequestMapping("/aliexpress/goods-img-ref")
@Validated
public class GoodsImgRefController {

    @Resource
    private GoodsImgRefService goodsImgRefService;

    @PostMapping("/create")
    @Operation(summary = "创建速卖通-商品图片关联")
    @PreAuthorize("@ss.hasPermission('aliexpress:goods-img-ref:create')")
    public CommonResult<Long> createGoodsImgRef(@Valid @RequestBody GoodsImgRefSaveReqVO createReqVO) {
        return success(goodsImgRefService.createGoodsImgRef(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新速卖通-商品图片关联")
    @PreAuthorize("@ss.hasPermission('aliexpress:goods-img-ref:update')")
    public CommonResult<Boolean> updateGoodsImgRef(@Valid @RequestBody GoodsImgRefSaveReqVO updateReqVO) {
        goodsImgRefService.updateGoodsImgRef(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除速卖通-商品图片关联")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('aliexpress:goods-img-ref:delete')")
    public CommonResult<Boolean> deleteGoodsImgRef(@RequestParam("id") Long id) {
        goodsImgRefService.deleteGoodsImgRef(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得速卖通-商品图片关联")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('aliexpress:goods-img-ref:query')")
    public CommonResult<GoodsImgRefRespVO> getGoodsImgRef(@RequestParam("id") Long id) {
        GoodsImgRefDO goodsImgRef = goodsImgRefService.getGoodsImgRef(id);
        return success(BeanUtils.toBean(goodsImgRef, GoodsImgRefRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得速卖通-商品图片关联分页")
    @PreAuthorize("@ss.hasPermission('aliexpress:goods-img-ref:query')")
    public CommonResult<PageResult<GoodsImgRefRespVO>> getGoodsImgRefPage(@Valid GoodsImgRefPageReqVO pageReqVO) {
        PageResult<GoodsImgRefDO> pageResult = goodsImgRefService.getGoodsImgRefPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, GoodsImgRefRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出速卖通-商品图片关联 Excel")
    @PreAuthorize("@ss.hasPermission('aliexpress:goods-img-ref:export')")
    @OperateLog(type = EXPORT)
    public void exportGoodsImgRefExcel(@Valid GoodsImgRefPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<GoodsImgRefDO> list = goodsImgRefService.getGoodsImgRefPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "速卖通-商品图片关联.xls", "数据", GoodsImgRefRespVO.class,
                        BeanUtils.toBean(list, GoodsImgRefRespVO.class));
    }

}