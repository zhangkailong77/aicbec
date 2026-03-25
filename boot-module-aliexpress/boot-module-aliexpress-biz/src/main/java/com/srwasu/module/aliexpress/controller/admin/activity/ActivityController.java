package com.srwasu.module.aliexpress.controller.admin.activity;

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

import com.srwasu.module.aliexpress.controller.admin.activity.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.activity.ActivityDO;
import com.srwasu.module.aliexpress.service.activity.ActivityService;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 速卖通-店铺活动")
@RestController
@RequestMapping("/aliexpress/activity")
@Validated
public class ActivityController {

    @Resource
    private ActivityService activityService;

    @PostMapping("/create")
    @Operation(summary = "创建速卖通-店铺活动")
//    @PreAuthorize("@ss.hasPermission('aliexpress:activity:create')")
    public CommonResult<Long> createActivity(@Valid @RequestBody ActivitySaveReqVO createReqVO) {
        return success(activityService.createActivity(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新速卖通-店铺活动")
//    @PreAuthorize("@ss.hasPermission('aliexpress:activity:update')")
    public CommonResult<Boolean> updateActivity(@Valid @RequestBody ActivitySaveReqVO updateReqVO) {
        activityService.updateActivity(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除速卖通-店铺活动")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('aliexpress:activity:delete')")
    public CommonResult<Boolean> deleteActivity(@PathVariable("id") Long id) {
        activityService.deleteActivity(id);
        return success(true);
    }

    @GetMapping("/get/{id}")
    @Operation(summary = "获得速卖通-店铺活动")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('aliexpress:activity:query')")
    public CommonResult<ActivityRespVO> getActivity(@PathVariable("id") Long id) {
        ActivityDO activity = activityService.getActivity(id);
        return success(BeanUtils.toBean(activity, ActivityRespVO.class));
    }

    @PostMapping("/getActivityGoods")
    @Operation(summary = "获得速卖通-店铺活动对应产品")
//    @PreAuthorize("@ss.hasPermission('aliexpress:activity:query')")
    public CommonResult<PageResult<ActivityGoodsRefRespVO>> getActivityGoods(@RequestBody ActivityPageReqVO pageReqVO) {
        return success(activityService.getActivityGoods(pageReqVO));
    }


    @PostMapping("/page")
    @Operation(summary = "获得速卖通-店铺活动分页")
//    @PreAuthorize("@ss.hasPermission('aliexpress:activity:query')")
    public CommonResult<PageResult<ActivityRespVO>> getActivityPage(@Valid @RequestBody ActivityPageReqVO pageReqVO) {
        PageResult<ActivityDO> pageResult = activityService.getActivityPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ActivityRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出速卖通-店铺活动 Excel")
//    @PreAuthorize("@ss.hasPermission('aliexpress:activity:export')")
    @OperateLog(type = EXPORT)
    public void exportActivityExcel(@Valid ActivityPageReqVO pageReqVO,
                                    HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ActivityDO> list = activityService.getActivityPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "速卖通-店铺活动.xls", "数据", ActivityRespVO.class,
                BeanUtils.toBean(list, ActivityRespVO.class));
    }

}