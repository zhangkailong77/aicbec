package com.srwasu.module.aliexpress.controller.admin.coupon;

import com.srwasu.module.aliexpress.controller.admin.buyerinfo.vo.BuyerInfoRespVO;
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
import com.srwasu.module.aliexpress.dal.dataobject.coupon.CouponDO;
import com.srwasu.module.aliexpress.service.coupon.CouponService;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 速卖通-店铺优惠券")
@RestController
@RequestMapping("/aliexpress/coupon")
@Validated
public class CouponController {

    @Resource
    private CouponService couponService;

    @PostMapping("/create")
    @Operation(summary = "创建速卖通-店铺优惠券")
//    @PreAuthorize("@ss.hasPermission('aliexpress:coupon:create')")
    public CommonResult<Long> createCoupon(@Valid @RequestBody CouponSaveReqVO createReqVO) {
        return success(couponService.createCoupon(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新速卖通-店铺优惠券")
//    @PreAuthorize("@ss.hasPermission('aliexpress:coupon:update')")
    public CommonResult<Boolean> updateCoupon(@Valid @RequestBody CouponSaveReqVO updateReqVO) {
        couponService.updateCoupon(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除速卖通-店铺优惠券")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('aliexpress:coupon:delete')")
    public CommonResult<Boolean> deleteCoupon(@PathVariable("id") Long id) {
        System.out.println(id);
        couponService.deleteCoupon(id);
        return success(true);
    }

    @GetMapping("/get/{id}")
    @Operation(summary = "获得速卖通-店铺优惠券")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('aliexpress:coupon:query')")
    public CommonResult<CouponRespVO> getCoupon(@PathVariable("id") Long id) {
        CouponDO coupon = couponService.getCoupon(id);
        return success(BeanUtils.toBean(coupon, CouponRespVO.class));
    }

    @PostMapping("/getCouponGoods")
    @Operation(summary = "获得速卖通-店铺优惠券绑定的商品")
//    @PreAuthorize("@ss.hasPermission('aliexpress:coupon:query')")
    public CommonResult<PageResult<CouponGoodsRefRespVO>> getCouponGoods(@RequestBody CouponPageReqVO pageReqVO) {

        return success(couponService.getCouponGoods(pageReqVO));
    }

    @PostMapping("/getCouponUsers")
    @Operation(summary = "获得速卖通-店铺优惠券绑定的定向用户")
//    @PreAuthorize("@ss.hasPermission('aliexpress:coupon:query')")
    public CommonResult<PageResult<BuyerInfoRespVO>> getCouponUsers(@RequestBody CouponPageReqVO pageReqVO) {

        return success(couponService.getCouponUsers(pageReqVO));
    }


    @PostMapping("/page")
    @Operation(summary = "获得速卖通-店铺优惠券分页")
//    @PreAuthorize("@ss.hasPermission('aliexpress:coupon:query')")
    public CommonResult<PageResult<CouponRespVO>> getCouponPage(@Valid @RequestBody CouponPageReqVO pageReqVO) {
        PageResult<CouponDO> pageResult = couponService.getCouponPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CouponRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出速卖通-店铺优惠券 Excel")
//    @PreAuthorize("@ss.hasPermission('aliexpress:coupon:export')")
    @OperateLog(type = EXPORT)
    public void exportCouponExcel(@Valid CouponPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CouponDO> list = couponService.getCouponPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "速卖通-店铺优惠券.xls", "数据", CouponRespVO.class,
                        BeanUtils.toBean(list, CouponRespVO.class));
    }

}