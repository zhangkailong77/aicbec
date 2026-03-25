package com.srwasu.module.aliexpress.controller.admin.goods;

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

import com.srwasu.module.aliexpress.controller.admin.goods.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.goods.AliExpGoodsDO;
import com.srwasu.module.aliexpress.service.goods.AliExpGoodsService;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 速卖通-商品")
@RestController
@RequestMapping("/aliexpress/goods")
@Validated
public class AliExpGoodsController {

    @Resource
    private AliExpGoodsService aliExpGoodsService;

    @PostMapping("/create")
    @Operation(summary = "创建速卖通-商品")
//    @PreAuthorize("@ss.hasPermission('aliexpress:goods:create')")
    public CommonResult<Long> createGoods(@Valid @RequestBody AliExpGoodsSaveReqVO createReqVO) {
        return success(aliExpGoodsService.createGoods(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新速卖通-商品")
//    @PreAuthorize("@ss.hasPermission('aliexpress:goods:update')")
    public CommonResult<Boolean> updateGoods(@Valid @RequestBody AliExpGoodsSaveReqVO updateReqVO) {
        aliExpGoodsService.updateGoods(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete/{id}")
    @Operation(summary = "删除速卖通-商品")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('aliexpress:goods:delete')")
    public CommonResult<Boolean> deleteGoods(@PathVariable("id") Long id) {
        aliExpGoodsService.deleteGoods(id);
        return success(true);
    }

    @GetMapping("/get/{id}")
    @Operation(summary = "获得速卖通-商品")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('aliexpress:goods:query')")
    public CommonResult<AliExpGoodsDetailsVO> getGoods(@PathVariable("id") Long id) {
        return success(aliExpGoodsService.getGoods(id));
    }

    @PostMapping("/page")
    @Operation(summary = "获得速卖通-商品分页")
//    @PreAuthorize("@ss.hasPermission('aliexpress:goods:query')")
    public CommonResult<PageResult<AliExpGoodsRespVO>> getGoodsPage(@Valid @RequestBody GoodsPageReqVO pageReqVO) {
        PageResult<AliExpGoodsRespVO> pageResult = aliExpGoodsService.getGoodsPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出速卖通-商品 Excel")
//    @PreAuthorize("@ss.hasPermission('aliexpress:goods:export')")
    @OperateLog(type = EXPORT)
    public void exportGoodsExcel(@Valid GoodsPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<AliExpGoodsRespVO> list = aliExpGoodsService.getGoodsPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "速卖通-商品.xls", "数据", AliExpGoodsRespVO.class,
                list);
    }
    @GetMapping("/productOnOffShelf/{id}/{status}")
    @Operation(summary = "速卖通-商品上下架")
    @Parameter(name = "id", description = "商品ID", required = true)
    @Parameter(name = "status", description = "是否上架： 1 是 0 否", required = true)
    public CommonResult<Boolean> productOnOffShelf(@PathVariable("id") String id,@PathVariable("status") String status){
        return success(aliExpGoodsService.productOnOffShelf(id,status));
    }
    @GetMapping("/productWindowRecommend/{id}/{status}")
    @Operation(summary = "速卖通-商品是否橱窗推荐")
    @Parameter(name = "id", description = "商品ID", required = true)
    @Parameter(name = "status", description = "是否橱窗推荐： 1 是 0 否", required = true)
    public CommonResult<Boolean> productWindowRecommend(@PathVariable("id") String id,@PathVariable("status") String status){
        return success(aliExpGoodsService.productWindowRecommend(id,status));
    }

    @PostMapping("batchDeleted")
    @Operation(summary = "速卖通-批量删除商品")
    @Parameter(name = "ids", description = "数组形式传递", required = true)
    public CommonResult<Boolean> batchDeleted(@RequestBody List<String> ids){
        return success(aliExpGoodsService.batchDeleted(ids));
    }

}