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
import com.srwasu.module.aliexpress.dal.dataobject.coupon.CouponUserRefDO;
import com.srwasu.module.aliexpress.service.coupon.CouponUserRefService;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 速卖通-优惠券-定向用户关联")
@RestController
@RequestMapping("/aliexpress/coupon-user-ref")
@Validated
public class CouponUserRefController {

    @Resource
    private CouponUserRefService couponUserRefService;

    @PostMapping("/create")
    @Operation(summary = "创建速卖通-优惠券-定向用户关联")
//    @PreAuthorize("@ss.hasPermission('aliexpress:coupon-user-ref:create')")
    public CommonResult<Long> createCouponUserRef(@Valid @RequestBody CouponUserRefSaveReqVO createReqVO) {
        return success(couponUserRefService.createCouponUserRef(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新速卖通-优惠券-定向用户关联")
//    @PreAuthorize("@ss.hasPermission('aliexpress:coupon-user-ref:update')")
    public CommonResult<Boolean> updateCouponUserRef(@Valid @RequestBody CouponUserRefSaveReqVO updateReqVO) {
        couponUserRefService.updateCouponUserRef(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除速卖通-优惠券-定向用户关联")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('aliexpress:coupon-user-ref:delete')")
    public CommonResult<Boolean> deleteCouponUserRef(@RequestParam("id") Long id) {
        couponUserRefService.deleteCouponUserRef(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得速卖通-优惠券-定向用户关联")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('aliexpress:coupon-user-ref:query')")
    public CommonResult<CouponUserRefRespVO> getCouponUserRef(@RequestParam("id") Long id) {
        CouponUserRefDO couponUserRef = couponUserRefService.getCouponUserRef(id);
        return success(BeanUtils.toBean(couponUserRef, CouponUserRefRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得速卖通-优惠券-定向用户关联分页")
//    @PreAuthorize("@ss.hasPermission('aliexpress:coupon-user-ref:query')")
    public CommonResult<PageResult<CouponUserRefRespVO>> getCouponUserRefPage(@Valid CouponUserRefPageReqVO pageReqVO) {
        PageResult<CouponUserRefDO> pageResult = couponUserRefService.getCouponUserRefPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CouponUserRefRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出速卖通-优惠券-定向用户关联 Excel")
//    @PreAuthorize("@ss.hasPermission('aliexpress:coupon-user-ref:export')")
    @OperateLog(type = EXPORT)
    public void exportCouponUserRefExcel(@Valid CouponUserRefPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CouponUserRefDO> list = couponUserRefService.getCouponUserRefPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "速卖通-优惠券-定向用户关联.xls", "数据", CouponUserRefRespVO.class,
                        BeanUtils.toBean(list, CouponUserRefRespVO.class));
    }

}