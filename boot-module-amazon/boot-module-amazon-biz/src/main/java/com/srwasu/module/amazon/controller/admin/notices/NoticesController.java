package com.srwasu.module.amazon.controller.admin.notices;

import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;


import javax.annotation.security.PermitAll;
import javax.validation.Valid;
import javax.servlet.http.HttpServletResponse;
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

import com.srwasu.module.amazon.controller.admin.notices.vo.*;
import com.srwasu.module.amazon.dal.dataobject.notices.NoticesDO;
import com.srwasu.module.amazon.service.notices.NoticesService;

@Tag(name = "亚马逊管理后台 - 公告")
@RestController
@RequestMapping("/amazon/notices")
@Validated
public class NoticesController {

    @Resource
    private NoticesService noticesService;

    @PostMapping("/create")
    @Operation(summary = "创建公告")
//    @PreAuthorize("@ss.hasPermission('amazon:notices:create')")
    @PermitAll
    public CommonResult<Integer> createNotices(@Valid @RequestBody NoticesSaveReqVO createReqVO) {
        return success(noticesService.createNotices(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新公告")
//    @PreAuthorize("@ss.hasPermission('amazon:notices:create')")
    @PermitAll
    public CommonResult<Boolean> updateNotices(@Valid @RequestBody NoticesSaveReqVO updateReqVO) {
        noticesService.updateNotices(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除公告")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('amazon:notices:create')")
    @PermitAll
    public CommonResult<Boolean> deleteNotices(@RequestParam("id") Integer id) {
        noticesService.deleteNotices(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得公告")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('amazon:notices:query')")
    @PermitAll
    public CommonResult<NoticesRespVO> getNotices(@RequestParam("id") Integer id) {
        NoticesDO notices = noticesService.getNotices(id);
        return success(BeanUtils.toBean(notices, NoticesRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得公告分页")
//    @PreAuthorize("@ss.hasPermission('amazon:notices:create')")
    @PermitAll
    public CommonResult<PageResult<NoticesRespVO>> getNoticesPage(@Valid NoticesPageReqVO pageReqVO) {
        PageResult<NoticesDO> pageResult = noticesService.getNoticesPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, NoticesRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出公告 Excel")
//    @PreAuthorize("@ss.hasPermission('amazon:notices:create')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportNoticesExcel(@Valid NoticesPageReqVO pageReqVO,
                                   HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<NoticesDO> list = noticesService.getNoticesPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "公告.xls", "数据", NoticesRespVO.class,
                BeanUtils.toBean(list, NoticesRespVO.class));
    }

}
