package com.srwasu.module.lazada.controller.admin.coupon;

import com.srwasu.module.lazada.utils.LazadaUserUtil;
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

import com.srwasu.module.lazada.controller.admin.coupon.vo.*;
import com.srwasu.module.lazada.dal.dataobject.coupon.LazadaCouponDO;
import com.srwasu.module.lazada.service.coupon.LazadaCouponService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - lazada优惠券")
@RestController
@RequestMapping("/lazada/coupon")
@Validated
public class LazadaCouponController {

    @Resource
    private LazadaCouponService lazadaCouponService;

    @Resource
    private LazadaUserUtil userUtil;

    @PostMapping("/create")
    @Operation(summary = "创建lazada优惠券")
    @PermitAll
    public CommonResult<Long> createCoupon(@Valid @RequestBody CouponSaveReqVO createReqVO) {
        createReqVO.setSId(userUtil.getSid());
        System.out.println(createReqVO);
        return success(lazadaCouponService.createCoupon(createReqVO));

    }

    @PutMapping("/update")
    @Operation(summary = "更新lazada优惠券")
    @PermitAll
    public CommonResult<Boolean> updateCoupon(@Valid @RequestBody CouponSaveReqVO updateReqVO) {
        lazadaCouponService.updateCoupon(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除lazada优惠券")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteCoupon(@RequestParam("id") Long id) {
        lazadaCouponService.deleteCoupon(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得lazada优惠券")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<CouponRespVO> getCoupon(@RequestParam("id") Long id) {
        LazadaCouponDO coupon = lazadaCouponService.getCoupon(id);
        return success(BeanUtils.toBean(coupon, CouponRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得lazada优惠券分页")
    @PermitAll
    public CommonResult<PageResult<CouponRespVO>> getCouponPage(@Valid CouponPageReqVO pageReqVO) {
        System.out.println(pageReqVO);
        pageReqVO.setSId(userUtil.getSid());
        PageResult<LazadaCouponDO> pageResult = lazadaCouponService.getCouponPage(pageReqVO);
        System.out.println(pageResult);
        return success(BeanUtils.toBean(pageResult, CouponRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出lazada优惠券 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportCouponExcel(@Valid CouponPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<LazadaCouponDO> list = lazadaCouponService.getCouponPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "lazada优惠券.xls", "数据", CouponRespVO.class,
                        BeanUtils.toBean(list, CouponRespVO.class));
    }

}