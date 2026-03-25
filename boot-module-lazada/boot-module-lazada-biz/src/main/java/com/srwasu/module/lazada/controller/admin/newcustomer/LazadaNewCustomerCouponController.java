package com.srwasu.module.lazada.controller.admin.newcustomer;

import com.srwasu.module.lazada.utils.LazadaUserUtil;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;
import java.util.List;
import java.io.IOException;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import static com.srwasu.framework.common.pojo.CommonResult.success;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import static com.srwasu.framework.operatelog.core.enums.OperateTypeEnum.*;
import com.srwasu.module.lazada.controller.admin.newcustomer.vo.*;
import com.srwasu.module.lazada.dal.dataobject.newcustomer.LazadaNewCustomerCouponDO;
import com.srwasu.module.lazada.service.newcustomer.LazadaNewCustomerCouponService;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - lazada新客优惠券")
@RestController
@RequestMapping("/lazada/newcustomer-coupon")
@Validated
public class LazadaNewCustomerCouponController {

    @Resource
    private LazadaNewCustomerCouponService newCustomerCouponService;

    @Resource
    private LazadaUserUtil userUtil;

    @PostMapping("/create")
    @Operation(summary = "创建lazada新客优惠券")
    public CommonResult<Long> createNewCustomerCoupon(@Valid @RequestBody NewCustomerCouponSaveReqVO createReqVO) {
        System.out.println(createReqVO);
        createReqVO.setSId(userUtil.getSid());
        return success(newCustomerCouponService.createNewCustomerCoupon(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新lazada新客优惠券")
    public CommonResult<Boolean> updateNewCustomerCoupon(@Valid @RequestBody NewCustomerCouponSaveReqVO updateReqVO) {
        newCustomerCouponService.updateNewCustomerCoupon(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除lazada新客优惠券")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteNewCustomerCoupon(@RequestParam("id") Long id) {
        newCustomerCouponService.deleteNewCustomerCoupon(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得lazada新客优惠券")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<NewCustomerCouponRespVO> getNewCustomerCoupon(@RequestParam("id") Long id) {
        LazadaNewCustomerCouponDO coupon = newCustomerCouponService.getNewCustomerCoupon(id);
        return success(BeanUtils.toBean(coupon, NewCustomerCouponRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得lazada新客优惠券分页")
    public CommonResult<PageResult<NewCustomerCouponRespVO>> getNewCustomerCouponPage(@Valid NewCustomerCouponPageReqVO pageReqVO) {
        pageReqVO.setSId(userUtil.getSid());
        PageResult<LazadaNewCustomerCouponDO> pageResult = newCustomerCouponService.getNewCustomerCouponPage(pageReqVO);
        System.out.println(pageResult);
        return success(BeanUtils.toBean(pageResult, NewCustomerCouponRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出lazada新客优惠券 Excel")
    @OperateLog(type = EXPORT)
    public void exportNewCustomerCouponExcel(@Valid NewCustomerCouponPageReqVO pageReqVO,
                                             HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<LazadaNewCustomerCouponDO> list = newCustomerCouponService.getNewCustomerCouponPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "lazada新客优惠券.xls", "数据", NewCustomerCouponRespVO.class,
                BeanUtils.toBean(list, NewCustomerCouponRespVO.class));
    }
    @PutMapping("/toggle-status")
    @Operation(summary = "切换lazada新客优惠券状态")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> toggleNewCustomerCouponStatus(@RequestParam("id") Long id) {
        System.out.println(id);
        newCustomerCouponService.toggleNewCustomerCouponStatus(id);
        return success(true);
    }
}
