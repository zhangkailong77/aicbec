package com.srwasu.module.aliexpress.controller.admin.collect;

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

import com.srwasu.module.aliexpress.controller.admin.collect.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.collect.CollectDO;
import com.srwasu.module.aliexpress.service.collect.CollectService;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 速卖通-我的收藏")
@RestController
@RequestMapping("/aliexpress/collect")
@Validated
public class CollectController {

    @Resource
    private CollectService collectService;

    @PostMapping("/create")
    @Operation(summary = "创建速卖通-我的收藏")
//    @PreAuthorize("@ss.hasPermission('aliexpress:collect:create')")
    public CommonResult<Long> createCollect(@Valid @RequestBody CollectSaveReqVO createReqVO) {
        return success(collectService.createCollect(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新速卖通-我的收藏")
//    @PreAuthorize("@ss.hasPermission('aliexpress:collect:update')")
    public CommonResult<Boolean> updateCollect(@Valid @RequestBody CollectSaveReqVO updateReqVO) {
        collectService.updateCollect(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除速卖通-我的收藏")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('aliexpress:collect:delete')")
    public CommonResult<Boolean> deleteCollect(@RequestParam("id") Long id) {
        collectService.deleteCollect(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得速卖通-我的收藏")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('aliexpress:collect:query')")
    public CommonResult<CollectRespVO> getCollect(@RequestParam("id") Long id) {
        CollectDO collect = collectService.getCollect(id);
        return success(BeanUtils.toBean(collect, CollectRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得速卖通-我的收藏分页")
//    @PreAuthorize("@ss.hasPermission('aliexpress:collect:query')")
    public CommonResult<PageResult<CollectRespVO>> getCollectPage(@Valid CollectPageReqVO pageReqVO) {
        PageResult<CollectDO> pageResult = collectService.getCollectPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CollectRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出速卖通-我的收藏 Excel")
//    @PreAuthorize("@ss.hasPermission('aliexpress:collect:export')")
    @OperateLog(type = EXPORT)
    public void exportCollectExcel(@Valid CollectPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CollectDO> list = collectService.getCollectPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "速卖通-我的收藏.xls", "数据", CollectRespVO.class,
                        BeanUtils.toBean(list, CollectRespVO.class));
    }

}