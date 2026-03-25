package com.srwasu.module.shopee.controller.admin.sellerinfo;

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

import com.srwasu.module.shopee.controller.admin.sellerinfo.vo.*;
import com.srwasu.module.shopee.dal.dataobject.sellerinfo.ShopeeSellerInfoDO;
import com.srwasu.module.shopee.service.sellerinfo.ShopeeSellerInfoService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - shopee注册信息")
@RestController
@RequestMapping("/shopee/seller-info")
@Validated
public class ShopeeSellerInfoController {

    @Resource
    private ShopeeSellerInfoService shopeeSellerInfoService;




    @PostMapping("/create")
    @Operation(summary = "创建shopee注册信息")
    @PermitAll
    public CommonResult<Long> createSellerInfo(@Valid @RequestBody SellerInfoSaveReqVO createReqVO) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        createReqVO.setUid(loginUser.getId());
        return success(shopeeSellerInfoService.createSellerInfo(createReqVO));
    }



    @PutMapping("/update")
    @Operation(summary = "更新shopee注册信息")
    @PermitAll
    public CommonResult<Boolean> updateSellerInfo(@Valid @RequestBody SellerInfoSaveReqVO updateReqVO) {
        shopeeSellerInfoService.updateSellerInfo(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除shopee注册信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteSellerInfo(@RequestParam("id") Long id) {
        shopeeSellerInfoService.deleteSellerInfo(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得shopee注册信息")
    @PermitAll
    public CommonResult<SellerInfoRespVO> getSellerInfo() {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        ShopeeSellerInfoDO sellerInfo = shopeeSellerInfoService.getSellerInfo(loginUser.getId());
        return success(BeanUtils.toBean(sellerInfo, SellerInfoRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得shopee注册信息分页")
    @PermitAll
    public CommonResult<PageResult<SellerInfoRespVO>> getSellerInfoPage(@Valid SellerInfoPageReqVO pageReqVO) {

        PageResult<ShopeeSellerInfoDO> pageResult = shopeeSellerInfoService.getSellerInfoPage(pageReqVO);

        return success(BeanUtils.toBean(pageResult, SellerInfoRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出shopee注册信息 Excel")
    @PreAuthorize("@ss.hasPermission('shopee:seller-info:export')")
    @OperateLog(type = EXPORT)
    public void exportSellerInfoExcel(@Valid SellerInfoPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ShopeeSellerInfoDO> list = shopeeSellerInfoService.getSellerInfoPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "shopee注册信息.xls", "数据", SellerInfoRespVO.class,
                        BeanUtils.toBean(list, SellerInfoRespVO.class));
    }

}