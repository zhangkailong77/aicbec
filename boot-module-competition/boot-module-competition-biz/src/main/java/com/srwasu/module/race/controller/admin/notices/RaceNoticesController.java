package com.srwasu.module.race.controller.admin.notices;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.race.controller.admin.notices.vo.RaceNoticesPageReqVO;
import com.srwasu.module.race.controller.admin.notices.vo.RaceNoticesRespVO;
import com.srwasu.module.race.controller.admin.notices.vo.RaceNoticesSaveReqVO;
import com.srwasu.module.race.dal.dataobject.notices.RaceNoticesDO;
import com.srwasu.module.race.service.notices.RaceNoticesService;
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

@Tag(name = " 竞赛管理后台 - 通知公告")
@RestController
@RequestMapping("/race/notices")
@Validated
public class RaceNoticesController {

    @Resource
    private RaceNoticesService noticesService;

    @PostMapping("/create")
    @Operation(summary = "创建通知公告")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<Integer> createNotices(@Valid @RequestBody RaceNoticesSaveReqVO createReqVO) {
        return success(noticesService.createNotices(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新通知公告")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<Boolean> updateNotices(@Valid @RequestBody RaceNoticesSaveReqVO updateReqVO) {
        noticesService.updateNotices(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除通知公告")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<Boolean> deleteNotices(@RequestParam("id") Integer id) {
        noticesService.deleteNotices(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得通知公告")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<RaceNoticesRespVO> getNotices(@RequestParam("id") Integer id) {
        RaceNoticesDO notices = noticesService.getNotices(id);
        return success(BeanUtils.toBean(notices, RaceNoticesRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得通知公告分页")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<PageResult<RaceNoticesRespVO>> getNoticesPage(@Valid RaceNoticesPageReqVO pageReqVO) {
        PageResult<RaceNoticesDO> pageResult = noticesService.getNoticesPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, RaceNoticesRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出通知公告 Excel")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportNoticesExcel(@Valid RaceNoticesPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<RaceNoticesDO> list = noticesService.getNoticesPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "通知公告.xls", "数据", RaceNoticesRespVO.class,
                        BeanUtils.toBean(list, RaceNoticesRespVO.class));
    }

}