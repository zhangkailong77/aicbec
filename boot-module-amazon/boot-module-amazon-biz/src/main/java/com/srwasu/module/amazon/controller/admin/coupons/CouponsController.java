package com.srwasu.module.amazon.controller.admin.coupons;

import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;


import javax.annotation.security.PermitAll;
import javax.validation.Valid;
import javax.servlet.http.HttpServletResponse;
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

import com.srwasu.module.amazon.controller.admin.coupons.vo.*;
import com.srwasu.module.amazon.dal.dataobject.coupons.CouponsDO;
import com.srwasu.module.amazon.service.coupons.CouponsService;

@Tag(name = "亚马逊管理后台 - 优惠券")
@RestController
@RequestMapping("/amazon/coupons")
@Validated
public class CouponsController {

    @Resource
    private CouponsService couponsService;

    @PostMapping("/create")
    @Operation(summary = "创建优惠券")
//    @PreAuthorize("@ss.hasPermission('amazon:coupons:create')")
    @PermitAll
    public CommonResult<CouponsRespVO> createCoupons(@Valid @RequestBody CouponsSaveReqVO createReqVO) {
        System.out.println(createReqVO);
        return success(couponsService.createCoupons(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新优惠券")
//    @PreAuthorize("@ss.hasPermission('amazon:coupons:create')")
    @PermitAll
    public CommonResult<Boolean> updateCoupons(@Valid @RequestBody CouponsSaveReqVO updateReqVO) {
        couponsService.updateCoupons(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除优惠券")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('amazon:coupons:create')")
    @PermitAll
    public CommonResult<Boolean> deleteCoupons(@RequestParam("id") Integer id) {
        couponsService.deleteCoupons(id);
        return success(true);
    }
    @DeleteMapping("/deleteIds")
    @Operation(summary = "删除优惠券")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('amazon:coupons:create')")
    @PermitAll
    public CommonResult<Boolean> deleteIds(@RequestParam("ids") Integer[] ids) {
        couponsService.deleteIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得优惠券")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('amazon:coupons:create')")
    @PermitAll
    public CommonResult<CouponsRespVO> getCoupons(@RequestParam("id") Integer id) {
        CouponsRespVO coupons= couponsService.getCoupons(id);
        return success(coupons);
    }

    @GetMapping("/page")
    @Operation(summary = "获得优惠券分页")
//    @PreAuthorize("@ss.hasPermission('amazon:coupons:create')")
    @PermitAll
    public CommonResult<PageResult<CouponsRespVO>> getCouponsPage(@Valid CouponsPageReqVO pageReqVO) {
        PageResult<CouponsDO> pageResult = couponsService.getCouponsPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CouponsRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出优惠券 Excel")
//    @PreAuthorize("@ss.hasPermission('amazon:coupons:create')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportCouponsExcel(@Valid CouponsPageReqVO pageReqVO,
                                   HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CouponsDO> list = couponsService.getCouponsPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "优惠券.xls", "数据", CouponsRespVO.class,
                BeanUtils.toBean(list, CouponsRespVO.class));
    }

}
