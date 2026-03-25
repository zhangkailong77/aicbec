package com.srwasu.module.aliexpress.controller.admin.sellerinfo;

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

import com.srwasu.module.aliexpress.controller.admin.sellerinfo.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.sellerinfo.SellerInfoDO;
import com.srwasu.module.aliexpress.service.sellerinfo.SellerInfoService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 速卖通-卖家信息")
@RestController
@RequestMapping("/aliexpress/seller-info")
@Validated
public class SellerInfoController {

    @Resource
    private SellerInfoService sellerInfoService;

    @PostMapping("/create")
    @Operation(summary = "创建速卖通-卖家信息")
    @PermitAll
    public CommonResult<Long> createSellerInfo(@Valid @RequestBody SellerInfoSaveReqVO createReqVO) {
        return success(sellerInfoService.createSellerInfo(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新速卖通-卖家信息")
    @PermitAll
    public CommonResult<Boolean> updateSellerInfo(@Valid @RequestBody SellerInfoSaveReqVO updateReqVO) {
        sellerInfoService.updateSellerInfo(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除速卖通-卖家信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteSellerInfo(@RequestParam("id") Long id) {
        sellerInfoService.deleteSellerInfo(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得速卖通-卖家信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<SellerInfoRespVO> getSellerInfo(@RequestParam("id") Long id) {
        SellerInfoDO sellerInfo = sellerInfoService.getSellerInfo(id);
        return success(BeanUtils.toBean(sellerInfo, SellerInfoRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得速卖通-卖家信息分页")
    @PermitAll
    public CommonResult<PageResult<SellerInfoRespVO>> getSellerInfoPage(@Valid SellerInfoPageReqVO pageReqVO) {
        PageResult<SellerInfoDO> pageResult = sellerInfoService.getSellerInfoPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SellerInfoRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出速卖通-卖家信息 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportSellerInfoExcel(@Valid SellerInfoPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SellerInfoDO> list = sellerInfoService.getSellerInfoPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "速卖通-卖家信息.xls", "数据", SellerInfoRespVO.class,
                        BeanUtils.toBean(list, SellerInfoRespVO.class));
    }

    @GetMapping("/storeInfo")
    @Operation(summary = "获得速卖通-获取当前登录的卖家信息")
    public CommonResult<SellerInfoRespVO> storeInfo() {
        SellerInfoRespVO sellerInfo = sellerInfoService.storeInfo();
        return success(sellerInfo);
    }

}