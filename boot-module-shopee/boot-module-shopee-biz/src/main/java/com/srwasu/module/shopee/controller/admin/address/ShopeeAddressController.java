package com.srwasu.module.shopee.controller.admin.address;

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

import com.srwasu.module.shopee.controller.admin.address.vo.*;
import com.srwasu.module.shopee.dal.dataobject.address.AddressDO;
import com.srwasu.module.shopee.service.address.ShopeeAddressService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - shioee发货地址")
@RestController
@RequestMapping("/shopee/address")
@Validated
public class ShopeeAddressController {

    @Resource
    private ShopeeAddressService shopeeAddressService;

    @Resource
    private ShopeeUserUtil userUtil;

    @PostMapping("/create")
    @Operation(summary = "创建shioee发货地址")
    @PermitAll
    public CommonResult<Long> createAddress(@Valid @RequestBody AddressSaveReqVO createReqVO) {

        createReqVO.setSId(userUtil.getSid());
        return success(shopeeAddressService.createAddress(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新shioee发货地址")
    @PermitAll
    public CommonResult<Boolean> updateAddress(@Valid @RequestBody AddressSaveReqVO updateReqVO) {
        shopeeAddressService.updateAddress(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除shioee发货地址")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteAddress(@RequestParam("id") Long id) {
        shopeeAddressService.deleteAddress(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得shioee发货地址")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<AddressRespVO> getAddress(@RequestParam("id") Long id) {
        AddressDO address = shopeeAddressService.getAddress(id);
        return success(BeanUtils.toBean(address, AddressRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得shioee发货地址分页")
    @PermitAll
    public CommonResult<PageResult<AddressRespVO>> getAddressPage(@Valid AddressPageReqVO pageReqVO) {

        pageReqVO.setSId(userUtil.getSid());
        PageResult<AddressDO> pageResult = shopeeAddressService.getAddressPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AddressRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出shioee发货地址 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportAddressExcel(@Valid AddressPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<AddressDO> list = shopeeAddressService.getAddressPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "shioee发货地址.xls", "数据", AddressRespVO.class,
                        BeanUtils.toBean(list, AddressRespVO.class));
    }

}