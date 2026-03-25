package com.srwasu.module.lazada.controller.admin.activity;

import com.srwasu.module.lazada.utils.LazadaUserUtil;
import org.springframework.beans.factory.annotation.Autowired;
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

import com.srwasu.module.lazada.controller.admin.activity.vo.*;
import com.srwasu.module.lazada.dal.dataobject.activity.LazadaActivityDO;
import com.srwasu.module.lazada.service.activity.LazadaActivityService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - lazada折扣")
@RestController
@RequestMapping("/lazada/activity")
@Validated
public class LazadaActivityController {

    @Resource
    private LazadaActivityService lazadaActivityService;

    @Autowired
    private LazadaUserUtil userUtil;

    @PostMapping("/create")
    @Operation(summary = "创建lazada折扣")
    @PermitAll
    public CommonResult<Long> createActivity(@Valid @RequestBody ActivitySaveReqVO createReqVO) {
        createReqVO.setSId(userUtil.getSid());
        return success(lazadaActivityService.createActivity(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新lazada折扣")
    @PermitAll
    public CommonResult<Boolean> updateActivity(@Valid @RequestBody ActivitySaveReqVO updateReqVO) {
        lazadaActivityService.updateActivity(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除lazada折扣")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteActivity(@RequestParam("id") Long id) {
        lazadaActivityService.deleteActivity(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得lazada折扣")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<ActivityRespVO> getActivity(@RequestParam("id") Long id) {
        LazadaActivityDO activity = lazadaActivityService.getActivity(id);
        return success(BeanUtils.toBean(activity, ActivityRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得lazada折扣分页")
    @PermitAll
    public CommonResult<PageResult<ActivityRespVO>> getActivityPage(@Valid ActivityPageReqVO pageReqVO) {
        pageReqVO.setSId(userUtil.getSid());
        PageResult<LazadaActivityDO> pageResult = lazadaActivityService.getActivityPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ActivityRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出lazada折扣 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportActivityExcel(@Valid ActivityPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<LazadaActivityDO> list = lazadaActivityService.getActivityPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "lazada折扣.xls", "数据", ActivityRespVO.class,
                        BeanUtils.toBean(list, ActivityRespVO.class));
    }

}