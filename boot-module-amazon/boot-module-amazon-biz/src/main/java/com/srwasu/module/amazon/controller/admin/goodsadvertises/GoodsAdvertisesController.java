package com.srwasu.module.amazon.controller.admin.goodsadvertises;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.amazon.controller.admin.goodsadvertises.vo.GoodsAdvertisesPageReqVO;
import com.srwasu.module.amazon.controller.admin.goodsadvertises.vo.GoodsAdvertisesRespVO;
import com.srwasu.module.amazon.controller.admin.goodsadvertises.vo.GoodsAdvertisesSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.goodsadvertises.GoodsAdvertisesDO;
import com.srwasu.module.amazon.service.goodsadvertises.GoodsAdvertisesService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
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

@Tag(name = "亚马逊管理后台 - 广告_商品关联")
@RestController
@RequestMapping("/amazon/goods-advertises")
@Validated
public class GoodsAdvertisesController {

    @Resource
    private GoodsAdvertisesService goodsAdvertisesService;

    @PostMapping("/create")
    @Operation(summary = "创建广告_商品关联")
//    @PreAuthorize("@ss.hasPermission('amazon:goods-advertises:create')")
    @PermitAll
    public CommonResult<Integer> createGoodsAdvertises(@Valid @RequestBody GoodsAdvertisesSaveReqVO createReqVO) {
        return success(goodsAdvertisesService.createGoodsAdvertises(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新广告_商品关联")
//    @PreAuthorize("@ss.hasPermission('amazon:goods-advertises:create')")
    @PermitAll
    public CommonResult<Boolean> updateGoodsAdvertises(@Valid @RequestBody GoodsAdvertisesSaveReqVO updateReqVO) {
        goodsAdvertisesService.updateGoodsAdvertises(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除广告_商品关联")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('amazon:goods-advertises:create')")
    @PermitAll
    public CommonResult<Boolean> deleteGoodsAdvertises(@RequestParam("id") Integer id) {
        goodsAdvertisesService.deleteGoodsAdvertises(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得广告_商品关联")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('amazon:goods-advertises:create')")
    @PermitAll
    public CommonResult<GoodsAdvertisesRespVO> getGoodsAdvertises(@RequestParam("id") Integer id) {
        GoodsAdvertisesDO goodsAdvertises = goodsAdvertisesService.getGoodsAdvertises(id);
        return success(BeanUtils.toBean(goodsAdvertises, GoodsAdvertisesRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得广告_商品关联分页")
//    @PreAuthorize("@ss.hasPermission('amazon:goods-advertises:create')")
    @PermitAll
    public CommonResult<PageResult<GoodsAdvertisesRespVO>> getGoodsAdvertisesPage(@Valid GoodsAdvertisesPageReqVO pageReqVO) {
        PageResult<GoodsAdvertisesDO> pageResult = goodsAdvertisesService.getGoodsAdvertisesPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, GoodsAdvertisesRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出广告_商品关联 Excel")
//    @PreAuthorize("@ss.hasPermission('amazon:goods-advertises:create')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportGoodsAdvertisesExcel(@Valid GoodsAdvertisesPageReqVO pageReqVO,
                                           HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<GoodsAdvertisesDO> list = goodsAdvertisesService.getGoodsAdvertisesPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "广告_商品关联.xls", "数据", GoodsAdvertisesRespVO.class,
                BeanUtils.toBean(list, GoodsAdvertisesRespVO.class));
    }

}
