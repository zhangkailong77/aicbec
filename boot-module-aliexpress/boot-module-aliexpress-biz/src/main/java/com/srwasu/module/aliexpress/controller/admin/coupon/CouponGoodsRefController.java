package com.srwasu.module.aliexpress.controller.admin.coupon;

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

import com.srwasu.module.aliexpress.controller.admin.coupon.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.coupon.CouponGoodsRefDO;
import com.srwasu.module.aliexpress.service.coupon.CouponGoodsRefService;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 速卖通-优惠券-商品关联")
@RestController
@RequestMapping("/aliexpress/coupon-goods-ref")
@Validated
public class CouponGoodsRefController {

    @Resource
    private CouponGoodsRefService couponGoodsRefService;

    @PostMapping("/create")
    @Operation(summary = "创建速卖通-优惠券-商品关联")
//    @PreAuthorize("@ss.hasPermission('aliexpress:coupon-goods-ref:create')")
    public CommonResult<Long> createCouponGoodsRef(@Valid @RequestBody CouponGoodsRefSaveReqVO createReqVO) {
        return success(couponGoodsRefService.createCouponGoodsRef(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新速卖通-优惠券-商品关联")
//    @PreAuthorize("@ss.hasPermission('aliexpress:coupon-goods-ref:update')")
    public CommonResult<Boolean> updateCouponGoodsRef(@Valid @RequestBody CouponGoodsRefSaveReqVO updateReqVO) {
        couponGoodsRefService.updateCouponGoodsRef(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除速卖通-优惠券-商品关联")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('aliexpress:coupon-goods-ref:delete')")
    public CommonResult<Boolean> deleteCouponGoodsRef(@RequestParam("id") Long id) {
        couponGoodsRefService.deleteCouponGoodsRef(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得速卖通-优惠券-商品关联")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('aliexpress:coupon-goods-ref:query')")
    public CommonResult<CouponGoodsRefRespVO> getCouponGoodsRef(@RequestParam("id") Long id) {
        CouponGoodsRefDO couponGoodsRef = couponGoodsRefService.getCouponGoodsRef(id);
        return success(BeanUtils.toBean(couponGoodsRef, CouponGoodsRefRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得速卖通-优惠券-商品关联分页")
//    @PreAuthorize("@ss.hasPermission('aliexpress:coupon-goods-ref:query')")
    public CommonResult<PageResult<CouponGoodsRefRespVO>> getCouponGoodsRefPage(@Valid CouponGoodsRefPageReqVO pageReqVO) {
        PageResult<CouponGoodsRefDO> pageResult = couponGoodsRefService.getCouponGoodsRefPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CouponGoodsRefRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出速卖通-优惠券-商品关联 Excel")
//    @PreAuthorize("@ss.hasPermission('aliexpress:coupon-goods-ref:export')")
    @OperateLog(type = EXPORT)
    public void exportCouponGoodsRefExcel(@Valid CouponGoodsRefPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CouponGoodsRefDO> list = couponGoodsRefService.getCouponGoodsRefPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "速卖通-优惠券-商品关联.xls", "数据", CouponGoodsRefRespVO.class,
                        BeanUtils.toBean(list, CouponGoodsRefRespVO.class));
    }

}