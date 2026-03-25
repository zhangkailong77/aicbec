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
import com.srwasu.module.aliexpress.dal.dataobject.activity.ActivityGoodsRefDO;
import com.srwasu.module.aliexpress.service.activity.ActivityGoodsRefService;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 速卖通-店铺活动")
@RestController
@RequestMapping("/aliexpress/activity-goods-ref")
@Validated
public class ActivityGoodsRefController {

    @Resource
    private ActivityGoodsRefService activityGoodsRefService;

    @PostMapping("/create")
    @Operation(summary = "创建速卖通-店铺活动")
//    @PreAuthorize("@ss.hasPermission('aliexpress:activity-goods-ref:create')")
    public CommonResult<Long> createActivityGoodsRef(@Valid @RequestBody ActivityGoodsRefSaveReqVO createReqVO) {
        return success(activityGoodsRefService.createActivityGoodsRef(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新速卖通-店铺活动")
//    @PreAuthorize("@ss.hasPermission('aliexpress:activity-goods-ref:update')")
    public CommonResult<Boolean> updateActivityGoodsRef(@Valid @RequestBody ActivityGoodsRefSaveReqVO updateReqVO) {
        activityGoodsRefService.updateActivityGoodsRef(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除速卖通-店铺活动")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('aliexpress:activity-goods-ref:delete')")
    public CommonResult<Boolean> deleteActivityGoodsRef(@RequestParam("id") Long id) {
        activityGoodsRefService.deleteActivityGoodsRef(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得速卖通-店铺活动")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('aliexpress:activity-goods-ref:query')")
    public CommonResult<ActivityGoodsRefRespVO> getActivityGoodsRef(@RequestParam("id") Long id) {
        ActivityGoodsRefDO activityGoodsRef = activityGoodsRefService.getActivityGoodsRef(id);
        return success(BeanUtils.toBean(activityGoodsRef, ActivityGoodsRefRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得速卖通-店铺活动分页")
//    @PreAuthorize("@ss.hasPermission('aliexpress:activity-goods-ref:query')")
    public CommonResult<PageResult<ActivityGoodsRefRespVO>> getActivityGoodsRefPage(@Valid ActivityGoodsRefPageReqVO pageReqVO) {
        PageResult<ActivityGoodsRefDO> pageResult = activityGoodsRefService.getActivityGoodsRefPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ActivityGoodsRefRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出速卖通-店铺活动 Excel")
//    @PreAuthorize("@ss.hasPermission('aliexpress:activity-goods-ref:export')")
    @OperateLog(type = EXPORT)
    public void exportActivityGoodsRefExcel(@Valid ActivityGoodsRefPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ActivityGoodsRefDO> list = activityGoodsRefService.getActivityGoodsRefPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "速卖通-店铺活动.xls", "数据", ActivityGoodsRefRespVO.class,
                        BeanUtils.toBean(list, ActivityGoodsRefRespVO.class));
    }

}