package com.srwasu.module.lazada.controller.admin.othercoupon;

import com.srwasu.module.lazada.controller.admin.othercoupon.vo.OtherCouponSaveReqVO;
import com.srwasu.module.lazada.service.othercoupon.LazadaOtherCouponService;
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
@RequestMapping("/lazada/othercoupon")
@Validated
public class LazadaOtherCouponController {

    @Resource
    private LazadaOtherCouponService lazadaOtherCouponService;

    @Resource
    private LazadaUserUtil userUtil;

    @PostMapping("/create")
    @Operation(summary = "创建lazada优惠券")
    @PermitAll
    public CommonResult<Long> createCoupon(@Valid @RequestBody OtherCouponSaveReqVO createReqVO) {
        createReqVO.setSId(userUtil.getSid());
        System.out.println(createReqVO);
        return success(lazadaOtherCouponService.createCoupon(createReqVO));
    }


}