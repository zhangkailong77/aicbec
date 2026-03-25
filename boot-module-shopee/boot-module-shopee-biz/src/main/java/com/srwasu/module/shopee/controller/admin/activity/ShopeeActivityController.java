package com.srwasu.module.shopee.controller.admin.activity;

import com.srwasu.framework.security.core.LoginUser;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.shopee.utils.ShopeeUserUtil;
import org.apache.commons.lang3.ObjectUtils;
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

import com.srwasu.module.shopee.controller.admin.activity.vo.*;
import com.srwasu.module.shopee.dal.dataobject.shopeeactivity.ShopeeActivityDO;
import com.srwasu.module.shopee.service.activity.ShopeeActivityService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 折扣")
@RestController
@RequestMapping("/shopee/activity")
@Validated
public class ShopeeActivityController {

    @Resource(name = "shopeeActivity")
    private ShopeeActivityService shopeeActivityService;
    @Resource
    private ShopeeUserUtil  userUtil;
    @PostMapping("/create")
    @Operation(summary = "创建折扣")
    @PermitAll
    public CommonResult<Long> createActivity(@Valid @RequestBody ShopeeActivitySaveReqVO createReqVO) {

        createReqVO.setSId(userUtil.getSid());
        return success(shopeeActivityService.createActivity(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新折扣")
    @PermitAll
    public CommonResult<Boolean> updateActivity(@Valid @RequestBody List<ShopeeActivitySaveReqVO> updateReqVO) {
        shopeeActivityService.updateActivity(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除折扣")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteActivity(@RequestParam("id") Integer id) {
        shopeeActivityService.deleteActivity(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得折扣")
    @Parameter(name = "ids", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<Object> getActivity(@RequestParam("id") Integer id) {

        ShopeeActivityDO activity = shopeeActivityService.getActivity(id);
        return success(activity);
    }

    @GetMapping("/page")
    @Operation(summary = "获得折扣分页")
    @PermitAll
    public CommonResult<PageResult<ShopeeActivityRespVO>> getActivityPage(@Valid ShopeeActivityPageReqVO pageReqVO) {
        pageReqVO.setSId(userUtil.getSid());
        PageResult<ShopeeActivityDO> pageResult = shopeeActivityService.getActivityPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ShopeeActivityRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出折扣 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportActivityExcel(@Valid ShopeeActivityPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ShopeeActivityDO> list = shopeeActivityService.getActivityPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "折扣.xls", "数据", ShopeeActivityRespVO.class,
                        BeanUtils.toBean(list, ShopeeActivityRespVO.class));
    }

}