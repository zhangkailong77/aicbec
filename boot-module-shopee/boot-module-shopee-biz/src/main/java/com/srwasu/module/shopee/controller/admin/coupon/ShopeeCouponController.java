package com.srwasu.module.shopee.controller.admin.coupon;

import com.srwasu.framework.security.core.LoginUser;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.shopee.utils.ShopeeUserUtil;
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

import com.srwasu.module.shopee.controller.admin.coupon.vo.*;
import com.srwasu.module.shopee.dal.dataobject.coupon.ShopeeCouponDO;
import com.srwasu.module.shopee.service.coupon.ShopeeCouponService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 优惠券")
@RestController
@RequestMapping("/shopee/coupon")
@Validated
public class ShopeeCouponController {

    @Resource
    private ShopeeCouponService shopeeCouponService;


    @Resource
    private ShopeeUserUtil userUtil;

    @PostMapping("/create")
    @Operation(summary = "创建优惠券")
    @PermitAll
    public CommonResult<Long> createCoupon(@Valid @RequestBody CouponSaveReqVO createReqVO) {
        createReqVO.setSId(userUtil.getSid());
        return success(shopeeCouponService.createCoupon(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新优惠券")
    @PermitAll
    public CommonResult<Boolean> updateCoupon(@Valid @RequestBody CouponSaveReqVO updateReqVO) {
        shopeeCouponService.updateCoupon(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除优惠券")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteCoupon(@RequestParam("id") Long id) {
        shopeeCouponService.deleteCoupon(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得优惠券")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<CouponRespVO> getCoupon(@RequestParam("id") Long id) {
        ShopeeCouponDO coupon = shopeeCouponService.getCoupon(id);
        return success(BeanUtils.toBean(coupon, CouponRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得优惠券分页")
    @PermitAll
    public CommonResult<PageResult<CouponRespVO>> getCouponPage(@Valid CouponPageReqVO pageReqVO) {

        pageReqVO.setSId(userUtil.getSid());
        PageResult<ShopeeCouponDO> pageResult = shopeeCouponService.getCouponPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CouponRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出优惠券 Excel")
    @PreAuthorize("@ss.hasPermission('shopee:coupon:export')")
    @OperateLog(type = EXPORT)
    public void exportCouponExcel(@Valid CouponPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ShopeeCouponDO> list = shopeeCouponService.getCouponPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "优惠券.xls", "数据", CouponRespVO.class,
                        BeanUtils.toBean(list, CouponRespVO.class));
    }

}