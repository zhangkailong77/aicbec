package com.srwasu.module.tiktok.controller.admin.vouchersetting;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.tiktok.controller.admin.vouchersetting.vo.VoucherSettingPageReqVO;
import com.srwasu.module.tiktok.controller.admin.vouchersetting.vo.VoucherSettingRespVO;
import com.srwasu.module.tiktok.controller.admin.vouchersetting.vo.VoucherSettingSaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.vouchersetting.VoucherSettingDO;
import com.srwasu.module.tiktok.service.vouchersetting.VoucherSettingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

import static com.srwasu.framework.common.pojo.CommonResult.success;
import static com.srwasu.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - tiktok优惠券设置")
@RestController
@RequestMapping("/tiktok/voucher-setting")
@Validated
public class VoucherSettingController {

    @Resource
    private VoucherSettingService voucherSettingService;

    @PostMapping("/create")
    @Operation(summary = "创建tiktok优惠券设置")
    //@PreAuthorize("@ss.hasPermission('tiktok:voucher-setting:create')")
    @PermitAll
    public CommonResult<Integer> createVoucherSetting(@Valid @RequestBody VoucherSettingSaveReqVO createReqVO) {
        return success(voucherSettingService.createVoucherSetting(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新tiktok优惠券设置")
    //@PreAuthorize("@ss.hasPermission('tiktok:voucher-setting:update')")
    @PermitAll
    public CommonResult<Boolean> updateVoucherSetting(@Valid @RequestBody VoucherSettingSaveReqVO updateReqVO) {
        voucherSettingService.updateVoucherSetting(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除tiktok优惠券设置")
    @Parameter(name = "id", description = "编号", required = true)
    //@PreAuthorize("@ss.hasPermission('tiktok:voucher-setting:delete')")
    @PermitAll
    public CommonResult<Boolean> deleteVoucherSetting(@RequestParam("id") Integer id) {
        voucherSettingService.deleteVoucherSetting(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得tiktok优惠券设置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    //@PreAuthorize("@ss.hasPermission('tiktok:voucher-setting:query')")
    @PermitAll
    public CommonResult<VoucherSettingRespVO> getVoucherSetting(@RequestParam("id") Integer id) {
        VoucherSettingDO voucherSetting = voucherSettingService.getVoucherSetting(id);
        return success(BeanUtils.toBean(voucherSetting, VoucherSettingRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得tiktok优惠券设置分页")
    //@PreAuthorize("@ss.hasPermission('tiktok:voucher-setting:query')")
    @PermitAll
    public CommonResult<PageResult<VoucherSettingRespVO>> getVoucherSettingPage(@Valid VoucherSettingPageReqVO pageReqVO) {
        PageResult<VoucherSettingDO> pageResult = voucherSettingService.getVoucherSettingPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, VoucherSettingRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出tiktok优惠券设置 Excel")
    //@PreAuthorize("@ss.hasPermission('tiktok:voucher-setting:export')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportVoucherSettingExcel(@Valid VoucherSettingPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<VoucherSettingDO> list = voucherSettingService.getVoucherSettingPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "tiktok优惠券设置.xls", "数据", VoucherSettingRespVO.class,
                        BeanUtils.toBean(list, VoucherSettingRespVO.class));
    }

}