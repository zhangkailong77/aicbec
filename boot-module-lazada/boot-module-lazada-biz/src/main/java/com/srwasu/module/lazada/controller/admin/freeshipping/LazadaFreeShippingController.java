package com.srwasu.module.lazada.controller.admin.freeshipping;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.module.lazada.controller.admin.freeshipping.vo.FreeShippingPageReqVO;
import com.srwasu.module.lazada.controller.admin.freeshipping.vo.FreeShippingRespVO;
import com.srwasu.module.lazada.controller.admin.freeshipping.vo.FreeShippingSaveReqVO;
import com.srwasu.module.lazada.dal.dataobject.LazadaFreeShipping.LazadaFreeShippingDO;
import com.srwasu.module.lazada.service.freeshipping.LazadaFreeShippingService;
import com.srwasu.module.lazada.utils.LazadaUserUtil;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.validation.Valid;

import static com.srwasu.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - lazada包邮活动")
@RestController
@RequestMapping("/lazada/free-shipping")
@Validated
public class LazadaFreeShippingController {

    @Resource
    private LazadaFreeShippingService freeShippingService;

    @Resource
    private LazadaUserUtil userUtil;

    @PostMapping("/create")
    @Operation(summary = "创建lazada包邮活动")
    @PermitAll
    public CommonResult<Long> createFreeShipping(@Valid @RequestBody FreeShippingSaveReqVO createReqVO) {
        createReqVO.setSId(userUtil.getSid());
        return success(freeShippingService.createFreeShipping(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新lazada包邮活动")
    @PermitAll
    public CommonResult<Boolean> updateFreeShipping(@Valid @RequestBody FreeShippingSaveReqVO updateReqVO) {
        freeShippingService.updateFreeShipping(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除lazada包邮活动")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteFreeShipping(@RequestParam("id") Long id) {
        freeShippingService.deleteFreeShipping(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得lazada包邮活动")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<FreeShippingRespVO> getFreeShipping(@RequestParam("id") Long id) {
        LazadaFreeShippingDO freeShipping = freeShippingService.getFreeShipping(id);
        return success(BeanUtils.toBean(freeShipping, FreeShippingRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得lazada包邮活动分页")
    @PermitAll
    public CommonResult<PageResult<FreeShippingRespVO>> getFreeShippingPage(@Valid FreeShippingPageReqVO pageReqVO) {
        pageReqVO.setSId(userUtil.getSid());
        PageResult<LazadaFreeShippingDO> pageResult = freeShippingService.getFreeShippingPage(pageReqVO);
        System.out.println(pageResult);
        return success(BeanUtils.toBean(pageResult, FreeShippingRespVO.class));
    }
    @PutMapping("/toggle-status")
    @Operation(summary = "切换lazada新客优惠券状态")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> toggleNewCustomerCouponStatus(@RequestParam("id") Long id) {
        System.out.println(id);
        freeShippingService.toggleFanCouponStatus(id);
        return success(true);
    }
}
