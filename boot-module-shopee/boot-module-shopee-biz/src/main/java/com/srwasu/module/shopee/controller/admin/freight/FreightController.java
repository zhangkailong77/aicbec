package com.srwasu.module.shopee.controller.admin.freight;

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

import com.srwasu.module.shopee.controller.admin.freight.vo.*;
import com.srwasu.module.shopee.dal.dataobject.freight.FreightDO;
import com.srwasu.module.shopee.service.freight.FreightService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - shopee-快递")
@RestController
@RequestMapping("/shopee/freight")
@Validated
public class FreightController {

    @Resource
    private FreightService freightService;


    @Resource
    private ShopeeUserUtil userUtil;

    @PostMapping("/create")
    @Operation(summary = "创建shopee-快递")
    @PermitAll
    public CommonResult<Long> createFreight(@Valid @RequestBody FreightSaveReqVO createReqVO) {
        createReqVO.setSId(userUtil.getSid());
        return success(freightService.createFreight(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新shopee-快递")
    @PermitAll
    public CommonResult<Boolean> updateFreight(@Valid @RequestBody FreightSaveReqVO updateReqVO) {
        freightService.updateFreight(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除shopee-快递")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteFreight(@RequestParam("id") Long id) {
        freightService.deleteFreight(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得shopee-快递")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<FreightRespVO> getFreight(@RequestParam("id") Long id) {
        FreightDO freight = freightService.getFreight(id);
        return success(BeanUtils.toBean(freight, FreightRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得shopee-快递分页")
    @PermitAll
    public CommonResult<PageResult<FreightRespVO>> getFreightPage(@Valid FreightPageReqVO pageReqVO) {
        pageReqVO.setSId(userUtil.getSid());
        PageResult<FreightDO> pageResult = freightService.getFreightPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, FreightRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出shopee-快递 Excel")
    @PreAuthorize("@ss.hasPermission('shopee:freight:export')")
    @OperateLog(type = EXPORT)
    public void exportFreightExcel(@Valid FreightPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<FreightDO> list = freightService.getFreightPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "shopee-快递.xls", "数据", FreightRespVO.class,
                        BeanUtils.toBean(list, FreightRespVO.class));
    }

}