package com.srwasu.module.amazon.controller.admin.goods;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.framework.security.core.LoginUser;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.amazon.controller.admin.goods.vo.GoodsPageReqVO;
import com.srwasu.module.amazon.controller.admin.goods.vo.GoodsRespVO;
import com.srwasu.module.amazon.controller.admin.goods.vo.GoodsSaveReqVO;
import com.srwasu.module.amazon.service.goods.GoodsService;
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
import java.math.BigDecimal;
import java.util.List;

import static com.srwasu.framework.common.pojo.CommonResult.success;
import static com.srwasu.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "亚马逊管理后台 - 亚马逊库存商品")
@RestController
@RequestMapping("/amazon/goods")
@Validated
public class GoodsController {

    @Resource
    private GoodsService goodsService;

    @PostMapping("/create")
    @Operation(summary = "创建亚马逊库存商品")
//    @PreAuthorize("@ss.hasPermission('amazon:goods:create')")
    @PermitAll
    public CommonResult<Long> createGoods(@Valid @RequestBody GoodsSaveReqVO createReqVO) {
        return success(goodsService.createGoods(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "编辑更新亚马逊库存商品")
//    @PreAuthorize("@ss.hasPermission('amazon:goods:update')")
    @PermitAll
    public CommonResult<Boolean> updateGoods(@Valid @RequestBody GoodsSaveReqVO updateReqVO) {
        goodsService.updateGoods(updateReqVO);
        return success(true);
    }
    @PutMapping("/updateAgreement")
    @Operation(summary = "卖家自发")
//    @PreAuthorize("@ss.hasPermission('amazon:goods:update')")
    @Parameter(name = "id", description = "商品编号", required = true)
    @PermitAll
    public CommonResult<Boolean> updateAgreement(@RequestParam("id") Long id) {
        goodsService.updateAgreement(id);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除亚马逊库存商品")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('amazon:goods:delete')")
    @PermitAll
    public CommonResult<Boolean> deleteGoods(@RequestParam("id") Long id) {
        goodsService.deleteGoods(id);
        return success(true);
    }
    @DeleteMapping("/deleteIds")
    @Operation(summary = "批量删除亚马逊库存商品")
    @Parameter(name = "ids", description = "id数组", required = true)
//    @PreAuthorize("@ss.hasPermission('amazon:goods:delete')")
    @PermitAll
    public CommonResult<Boolean> deleteGoods(@RequestParam("ids") Long[] ids) {
        goodsService.deleteGoodsIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得亚马逊库存商品")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('amazon:goods:query')")
    @PermitAll
    public CommonResult<GoodsRespVO> getGoods(@RequestParam("id") Long id) {
        return success(goodsService.getGoods(id));
    }
//    @GetMapping("/getAllScore")
//    @Operation(summary = "获得当前用户亚马逊平台操作分数")
//    @PermitAll
//    public CommonResult<BigDecimal> getAllScore() {
//        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
//        Long userId = loginUser.getId();
//        return success(goodsService.getAllScore(userId));
//    }

    @GetMapping("/page")
    @Operation(summary = "获得亚马逊库存商品分页")
//    @PreAuthorize("@ss.hasPermission('amazon:goods:query')")
    @PermitAll
    public CommonResult<PageResult<GoodsRespVO>> getGoodsPage(@Valid GoodsPageReqVO pageReqVO) {
        PageResult<GoodsRespVO> pageResult = goodsService.getGoodsPage(pageReqVO);
        System.out.println(pageResult);
        return success(pageResult);
    }
    @GetMapping("/getPageIds")
    @Operation(summary = "根据ids获得亚马逊库存商品分页,卖家配送可查")
//    @PreAuthorize("@ss.hasPermission('amazon:goods:query')")
    @PermitAll
    public CommonResult<PageResult<GoodsRespVO>> getPageIds(@RequestParam("ids") Long[] ids) {
        PageResult<GoodsRespVO> pageResult = goodsService.getPageIds(ids);
        return success(pageResult);
    }
    @GetMapping("/getPageExceptId")
    @Operation(summary = "获得(除了当前id，并是自己配送)亚马逊库存商品分页")
//    @PreAuthorize("@ss.hasPermission('amazon:goods:query')")
    @PermitAll
    public CommonResult<PageResult<GoodsRespVO>> getPageExceptId(@Valid GoodsPageReqVO pageReqVO) {
        PageResult<GoodsRespVO> pageResult = goodsService.getPageExceptId(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出亚马逊库存商品 Excel")
//    @PreAuthorize("@ss.hasPermission('amazon:goods:export')")
    @OperateLog(type = EXPORT)
    @PermitAll
    public void exportGoodsExcel(@Valid GoodsPageReqVO pageReqVO,
                                 HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<GoodsRespVO> list = goodsService.getGoodsPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "亚马逊库存商品.xls", "数据", GoodsRespVO.class,
                BeanUtils.toBean(list, GoodsRespVO.class));
    }

}
