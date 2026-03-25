package com.srwasu.module.b2b.controller.admin.productinfo;

import com.srwasu.framework.security.core.LoginUser;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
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

import com.srwasu.module.b2b.controller.admin.productinfo.vo.*;
import com.srwasu.module.b2b.dal.dataobject.productinfo.ProductInfoDO;
import com.srwasu.module.b2b.service.productinfo.ProductInfoService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - b2b 产品基本信息")
@RestController
@RequestMapping("/b2b/product-info")
@Validated
public class ProductInfoController {

    @Resource
    private ProductInfoService productInfoService;



    @PostMapping("/create")
    @Operation(summary = "创建b2b 产品基本信息")
    @PermitAll
    public CommonResult<Long> createProductInfo(@Valid @RequestBody ProductInfoSaveReqVO createReqVO) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        createReqVO.setCreateUser(loginUser.getId()+"");
        return success(productInfoService.createProductInfo(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新b2b 产品基本信息")
    @PermitAll
    public CommonResult<Boolean> updateProductInfo(@Valid @RequestBody ProductInfoSaveReqVO updateReqVO) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        updateReqVO.setUpdateUser(loginUser.getId()+"");
        productInfoService.updateProductInfo(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除b2b 产品基本信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteProductInfo(@RequestParam("id") Long id) {
        productInfoService.deleteProductInfo(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得b2b 产品基本信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<ProductInfoRespVO> getProductInfo(@RequestParam(name = "id",required = false) Long id) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        Long userId = loginUser.getId();

        ProductInfoDO productInfo = productInfoService.getProductInfo(userId,id);
        return success(BeanUtils.toBean(productInfo, ProductInfoRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得b2b 产品基本信息分页")
    @PermitAll
    public CommonResult<PageResult<ProductInfoRespVO>> getProductInfoPage(@Valid ProductInfoPageReqVO pageReqVO) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        Long userId = loginUser.getId();
        pageReqVO.setCreator(userId+"");
        PageResult<ProductInfoDO> pageResult = productInfoService.getProductInfoPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ProductInfoRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出b2b 产品基本信息 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportProductInfoExcel(@Valid ProductInfoPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProductInfoDO> list = productInfoService.getProductInfoPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "b2b 产品基本信息.xls", "数据", ProductInfoRespVO.class,
                        BeanUtils.toBean(list, ProductInfoRespVO.class));
    }


    @PutMapping("/batchUpdate")
    @Operation(summary = "更新b2b 产品基本信息批量")
    @PermitAll
    public CommonResult<Boolean> batchUpdateProductInfo(@Valid @RequestBody List<ProductInfoSaveReqVO> updateReqVO) {
        return  success(productInfoService.batchUpdate(updateReqVO));

    }

    @GetMapping("/count")
    @Operation(summary = "获取产品各种状态统计")
    @PermitAll
    public CommonResult<List<Map<String, Object>>> culProductStatusCount() throws IOException {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        Long userId = loginUser.getId();

        CommonResult result=new CommonResult();

        result.setData( productInfoService.culProductStatusCount(userId));
        return  result;
    }

}