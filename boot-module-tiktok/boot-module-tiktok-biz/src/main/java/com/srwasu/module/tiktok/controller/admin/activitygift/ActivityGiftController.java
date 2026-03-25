package com.srwasu.module.tiktok.controller.admin.activitygift;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.tiktok.controller.admin.activitygift.vo.ActivityGiftPageReqVO;
import com.srwasu.module.tiktok.controller.admin.activitygift.vo.ActivityGiftRespVO;
import com.srwasu.module.tiktok.controller.admin.activitygift.vo.ActivityGiftSaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.activitygift.ActivityGiftDO;
import com.srwasu.module.tiktok.service.activitygift.ActivityGiftService;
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

@Tag(name = "管理后台 - tiktok促销活动创建赠送礼物关联")
@RestController
@RequestMapping("/tiktok/activity-gift")
@Validated
public class ActivityGiftController {

    @Resource
    private ActivityGiftService activityGiftService;

    @PostMapping("/create")
    @Operation(summary = "创建tiktok促销活动创建赠送礼物关联")
    //@PreAuthorize("@ss.hasPermission('tiktok:activity-gift:create')")
    @PermitAll
    public CommonResult<Integer> createActivityGift(@Valid @RequestBody ActivityGiftSaveReqVO createReqVO) {
        return success(activityGiftService.createActivityGift(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新tiktok促销活动创建赠送礼物关联")
    //@PreAuthorize("@ss.hasPermission('tiktok:activity-gift:update')")
    @PermitAll
    public CommonResult<Boolean> updateActivityGift(@Valid @RequestBody ActivityGiftSaveReqVO updateReqVO) {
        activityGiftService.updateActivityGift(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除tiktok促销活动创建赠送礼物关联")
    @Parameter(name = "id", description = "编号", required = true)
    //@PreAuthorize("@ss.hasPermission('tiktok:activity-gift:delete')")
    @PermitAll
    public CommonResult<Boolean> deleteActivityGift(@RequestParam("id") Integer id) {
        activityGiftService.deleteActivityGift(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得tiktok促销活动创建赠送礼物关联")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    //@PreAuthorize("@ss.hasPermission('tiktok:activity-gift:query')")
    @PermitAll
    public CommonResult<ActivityGiftRespVO> getActivityGift(@RequestParam("id") Integer id) {
        ActivityGiftDO activityGift = activityGiftService.getActivityGift(id);
        return success(BeanUtils.toBean(activityGift, ActivityGiftRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得tiktok促销活动创建赠送礼物关联分页")
    //@PreAuthorize("@ss.hasPermission('tiktok:activity-gift:query')")
    @PermitAll
    public CommonResult<PageResult<ActivityGiftRespVO>> getActivityGiftPage(@Valid ActivityGiftPageReqVO pageReqVO) {
        PageResult<ActivityGiftDO> pageResult = activityGiftService.getActivityGiftPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ActivityGiftRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出tiktok促销活动创建赠送礼物关联 Excel")
    //@PreAuthorize("@ss.hasPermission('tiktok:activity-gift:export')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportActivityGiftExcel(@Valid ActivityGiftPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ActivityGiftDO> list = activityGiftService.getActivityGiftPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "tiktok促销活动创建赠送礼物关联.xls", "数据", ActivityGiftRespVO.class,
                        BeanUtils.toBean(list, ActivityGiftRespVO.class));
    }

}