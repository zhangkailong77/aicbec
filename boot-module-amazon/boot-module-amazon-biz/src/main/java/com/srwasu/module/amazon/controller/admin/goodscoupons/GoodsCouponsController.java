package com.srwasu.module.amazon.controller.admin.goodscoupons;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.amazon.controller.admin.goodscoupons.vo.GoodsCouponsPageReqVO;
import com.srwasu.module.amazon.controller.admin.goodscoupons.vo.GoodsCouponsRespVO;
import com.srwasu.module.amazon.controller.admin.goodscoupons.vo.GoodsCouponsSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.goodscoupons.GoodsCouponsDO;
import com.srwasu.module.amazon.service.goodscoupons.GoodsCouponsService;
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

@Tag(name = "亚马逊管理后台 - 优惠券_商品关联")
@RestController
@RequestMapping("/amazon/goods-coupons")
@Validated
public class GoodsCouponsController {

    @Resource
    private GoodsCouponsService goodsCouponsService;

    @PostMapping("/create")
    @Operation(summary = "创建优惠券_商品关联")
//    @PreAuthorize("@ss.hasPermission('amazon:goods-coupons:query')")
    @PermitAll
    public CommonResult<Integer> createGoodsCoupons(@Valid @RequestBody GoodsCouponsSaveReqVO createReqVO) {
        return success(goodsCouponsService.createGoodsCoupons(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新优惠券_商品关联")
//    @PreAuthorize("@ss.hasPermission('amazon:goods-coupons:query')")
    @PermitAll
    public CommonResult<Boolean> updateGoodsCoupons(@Valid @RequestBody GoodsCouponsSaveReqVO updateReqVO) {
        goodsCouponsService.updateGoodsCoupons(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除优惠券_商品关联")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('amazon:goods-coupons:query')")
    @PermitAll
    public CommonResult<Boolean> deleteGoodsCoupons(@RequestParam("id") Integer id) {
        goodsCouponsService.deleteGoodsCoupons(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得优惠券_商品关联")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('amazon:goods-coupons:query')")
    @PermitAll
    public CommonResult<GoodsCouponsRespVO> getGoodsCoupons(@RequestParam("id") Integer id) {
        GoodsCouponsDO goodsCoupons = goodsCouponsService.getGoodsCoupons(id);
        return success(BeanUtils.toBean(goodsCoupons, GoodsCouponsRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得优惠券_商品关联分页")
//    @PreAuthorize("@ss.hasPermission('amazon:goods-coupons:query')")
    @PermitAll
    public CommonResult<PageResult<GoodsCouponsRespVO>> getGoodsCouponsPage(@Valid GoodsCouponsPageReqVO pageReqVO) {
        PageResult<GoodsCouponsDO> pageResult = goodsCouponsService.getGoodsCouponsPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, GoodsCouponsRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出优惠券_商品关联 Excel")
//    @PreAuthorize("@ss.hasPermission('amazon:goods-coupons:query')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportGoodsCouponsExcel(@Valid GoodsCouponsPageReqVO pageReqVO,
                                        HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<GoodsCouponsDO> list = goodsCouponsService.getGoodsCouponsPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "优惠券_商品关联.xls", "数据", GoodsCouponsRespVO.class,
                BeanUtils.toBean(list, GoodsCouponsRespVO.class));
    }

}
