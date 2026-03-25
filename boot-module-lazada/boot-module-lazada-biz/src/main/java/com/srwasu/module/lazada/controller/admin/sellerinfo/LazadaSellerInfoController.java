package com.srwasu.module.lazada.controller.admin.sellerinfo;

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

import com.srwasu.module.lazada.controller.admin.sellerinfo.vo.*;
import com.srwasu.module.lazada.dal.dataobject.sellerinfo.LazadaSellerInfoDO;
import com.srwasu.module.lazada.service.sellerinfo.LazadaSellerInfoService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - lazada注册信息")
@RestController
@RequestMapping("/lazada/seller-info")
@Validated
public class LazadaSellerInfoController {

    @Resource
    private LazadaSellerInfoService lazadaSellerInfoService;

    @PostMapping("/create")
    @Operation(summary = "创建lazada注册信息")
    @PermitAll
    public CommonResult<Long> createSellerInfo(@Valid @RequestBody SellerInfoSaveReqVO createReqVO) {
        return success(lazadaSellerInfoService.createSellerInfo(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新lazada注册信息")
    @PermitAll
    public CommonResult<Boolean> updateSellerInfo(@Valid @RequestBody SellerInfoSaveReqVO updateReqVO) {
        lazadaSellerInfoService.updateSellerInfo(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除lazada注册信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteSellerInfo(@RequestParam("id") Long id) {
        lazadaSellerInfoService.deleteSellerInfo(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得lazada注册信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<SellerInfoRespVO> getSellerInfo(@RequestParam("id") Long id) {
        LazadaSellerInfoDO sellerInfo = lazadaSellerInfoService.getSellerInfo(id);
        return success(BeanUtils.toBean(sellerInfo, SellerInfoRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得lazada注册信息分页")
    @PermitAll
    public CommonResult<PageResult<SellerInfoRespVO>> getSellerInfoPage(@Valid SellerInfoPageReqVO pageReqVO) {
        PageResult<LazadaSellerInfoDO> pageResult = lazadaSellerInfoService.getSellerInfoPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SellerInfoRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出lazada注册信息 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportSellerInfoExcel(@Valid SellerInfoPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<LazadaSellerInfoDO> list = lazadaSellerInfoService.getSellerInfoPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "lazada注册信息.xls", "数据", SellerInfoRespVO.class,
                        BeanUtils.toBean(list, SellerInfoRespVO.class));
    }

}