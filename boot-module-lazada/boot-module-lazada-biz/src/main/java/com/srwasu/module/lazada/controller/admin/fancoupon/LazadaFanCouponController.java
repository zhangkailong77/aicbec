package com.srwasu.module.lazada.controller.admin.fancoupon;

import com.srwasu.module.lazada.service.fancoupon.LazadaFanCouponService;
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

import com.srwasu.module.lazada.controller.admin.fancoupon.vo.*;
import com.srwasu.module.lazada.dal.dataobject.fancoupon.LazadaFanCouponDO;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 店铺粉丝券")
@RestController
@RequestMapping("/lazada/fan-coupon")
@Validated
public class LazadaFanCouponController {

    @Resource
    private LazadaFanCouponService fanCouponService;

    @Resource
    private LazadaUserUtil userUtil;

    @PostMapping("/create")
    @Operation(summary = "创建店铺粉丝券")
    @PermitAll
    public CommonResult<Long> createFanCoupon(@Valid @RequestBody FanCouponSaveReqVO createReqVO) {
        System.out.println(createReqVO);
        createReqVO.setSId(userUtil.getSid());
        System.out.println(createReqVO);
        return success(fanCouponService.createFanCoupon(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新店铺粉丝券")
    @PermitAll
    public CommonResult<Boolean> updateFanCoupon(@Valid @RequestBody FanCouponSaveReqVO updateReqVO) {
        fanCouponService.updateFanCoupon(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除店铺粉丝券")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteFanCoupon(@RequestParam("id") Long id) {
        fanCouponService.deleteFanCoupon(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得店铺粉丝券")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<FanCouponRespVO> getFanCoupon(@RequestParam("id") Long id) {
        LazadaFanCouponDO coupon = fanCouponService.getFanCoupon(id);
        return success(BeanUtils.toBean(coupon, FanCouponRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得店铺粉丝券分页")
    @PermitAll
    public CommonResult<PageResult<FanCouponRespVO>> getFanCouponPage(@Valid FanCouponPageReqVO pageReqVO) {
        System.out.println(pageReqVO);
        pageReqVO.setSId(userUtil.getSid());
        PageResult<LazadaFanCouponDO> pageResult = fanCouponService.getFanCouponPage(pageReqVO);
        System.out.println(pageResult);
        return success(BeanUtils.toBean(pageResult, FanCouponRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出店铺粉丝券 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportFanCouponExcel(@Valid FanCouponPageReqVO pageReqVO, HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<LazadaFanCouponDO> list = fanCouponService.getFanCouponPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "店铺粉丝券.xls", "数据", FanCouponRespVO.class,
                BeanUtils.toBean(list, FanCouponRespVO.class));
    }
    @PutMapping("/toggle-status")
    @Operation(summary = "切换lazada新客优惠券状态")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> toggleNewCustomerCouponStatus(@RequestParam("id") Long id) {
        System.out.println(id);
        fanCouponService.toggleFanCouponStatus(id);
        return success(true);
    }
}
