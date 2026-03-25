package com.srwasu.module.tiktok.controller.admin.activityproducts;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.tiktok.controller.admin.activityproducts.vo.ActivityProductsPageReqVO;
import com.srwasu.module.tiktok.controller.admin.activityproducts.vo.ActivityProductsRespVO;
import com.srwasu.module.tiktok.controller.admin.activityproducts.vo.ActivityProductsSaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.activityproducts.ActivityProductsDO;
import com.srwasu.module.tiktok.service.activityproducts.ActivityProductsService;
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

@Tag(name = "管理后台 - tiktok促销关联商品")
@RestController
@RequestMapping("/tiktok/activity-products")
@Validated
public class ActivityProductsController {

    @Resource
    private ActivityProductsService activityProductsService;

    @PostMapping("/create")
    @Operation(summary = "创建tiktok促销关联商品")
    //@PreAuthorize("@ss.hasPermission('tiktok:activity-products:create')")
    @PermitAll
    public CommonResult<Long> createActivityProducts(@Valid @RequestBody ActivityProductsSaveReqVO createReqVO) {
        return success(activityProductsService.createActivityProducts(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新tiktok促销关联商品")
    //@PreAuthorize("@ss.hasPermission('tiktok:activity-products:update')")
    @PermitAll
    public CommonResult<Boolean> updateActivityProducts(@Valid @RequestBody ActivityProductsSaveReqVO updateReqVO) {
        activityProductsService.updateActivityProducts(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除tiktok促销关联商品")
    @Parameter(name = "id", description = "编号", required = true)
    //@PreAuthorize("@ss.hasPermission('tiktok:activity-products:delete')")
    @PermitAll
    public CommonResult<Boolean> deleteActivityProducts(@RequestParam("id") Long id) {
        activityProductsService.deleteActivityProducts(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得tiktok促销关联商品")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    //@PreAuthorize("@ss.hasPermission('tiktok:activity-products:query')")
    @PermitAll
    public CommonResult<ActivityProductsRespVO> getActivityProducts(@RequestParam("id") Long id) {
        ActivityProductsDO activityProducts = activityProductsService.getActivityProducts(id);
        return success(BeanUtils.toBean(activityProducts, ActivityProductsRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得tiktok促销关联商品分页")
    //@PreAuthorize("@ss.hasPermission('tiktok:activity-products:query')")
    @PermitAll
    public CommonResult<PageResult<ActivityProductsRespVO>> getActivityProductsPage(@Valid ActivityProductsPageReqVO pageReqVO) {
        PageResult<ActivityProductsDO> pageResult = activityProductsService.getActivityProductsPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ActivityProductsRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出tiktok促销关联商品 Excel")
    //@PreAuthorize("@ss.hasPermission('tiktok:activity-products:export')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportActivityProductsExcel(@Valid ActivityProductsPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ActivityProductsDO> list = activityProductsService.getActivityProductsPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "tiktok促销关联商品.xls", "数据", ActivityProductsRespVO.class,
                        BeanUtils.toBean(list, ActivityProductsRespVO.class));
    }

}