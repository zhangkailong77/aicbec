package com.srwasu.module.tiktok.controller.admin.activity;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.tiktok.controller.admin.activity.vo.ActivityPageReqVO;
import com.srwasu.module.tiktok.controller.admin.activity.vo.ActivityRespVO;
import com.srwasu.module.tiktok.controller.admin.activity.vo.ActivitySaveReqVO;
import com.srwasu.module.tiktok.service.activity.TiktokActivityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

import static com.srwasu.framework.common.pojo.CommonResult.success;
import static com.srwasu.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - tiktok促销活动")
@RestController
@RequestMapping("/tiktok/activity")
@Validated
public class TiktokActivityController {

    @Resource
    private TiktokActivityService activityService;

    @PostMapping("/create")
    @Operation(summary = "创建tiktok促销活动")
    //@PreAuthorize("@ss.hasPermission('tiktok:activity:create')")
    @PermitAll
    public CommonResult<Long> createActivity(@Valid @RequestBody ActivitySaveReqVO createReqVO) {
        return success(activityService.createActivity(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新tiktok促销活动")
    //@PreAuthorize("@ss.hasPermission('tiktok:activity:update')")
    @PermitAll
    public CommonResult<Boolean> updateActivity(@Valid @RequestBody ActivitySaveReqVO updateReqVO) {
        activityService.updateActivity(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除tiktok促销活动")
    @Parameter(name = "id", description = "编号", required = true)
    //@PreAuthorize("@ss.hasPermission('tiktok:activity:delete')")
    @PermitAll
    public CommonResult<Boolean> deleteActivity(@RequestParam("id") Long id) {
        activityService.deleteActivity(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得tiktok促销活动")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    //@PreAuthorize("@ss.hasPermission('tiktok:activity:query')")
    @PermitAll
    public CommonResult<ActivityRespVO> getActivity(@RequestParam("id") Long id) {
        ActivityRespVO activity = activityService.getActivity(id);
        return success(BeanUtils.toBean(activity, ActivityRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得tiktok促销活动分页")
    //@PreAuthorize("@ss.hasPermission('tiktok:activity:query')")
    public CommonResult<PageResult<ActivityRespVO>> getActivityPage(@Valid ActivityPageReqVO pageReqVO) {
        PageResult<ActivityRespVO> pageResult = activityService.getActivityPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ActivityRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出tiktok促销活动 Excel")
    //@PreAuthorize("@ss.hasPermission('tiktok:activity:export')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportActivityExcel(@Valid ActivityPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ActivityRespVO> list = activityService.getActivityPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "tiktok促销活动.xls", "数据", ActivityRespVO.class,
                        BeanUtils.toBean(list, ActivityRespVO.class));
    }

}