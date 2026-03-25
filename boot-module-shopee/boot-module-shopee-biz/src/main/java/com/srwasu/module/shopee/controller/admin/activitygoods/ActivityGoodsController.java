package com.srwasu.module.shopee.controller.admin.activitygoods;

import com.srwasu.framework.security.core.LoginUser;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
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

import com.srwasu.module.shopee.controller.admin.activitygoods.vo.*;
import com.srwasu.module.shopee.dal.dataobject.activitygoods.ActivityGoodsDO;
import com.srwasu.module.shopee.service.activitygoods.ActivityGoodsService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - shopee促销关联商品")
@RestController
@RequestMapping("/shopee/activity-goods")
@Validated
public class ActivityGoodsController {

    @Resource
    private ActivityGoodsService activityGoodsService;

    @PostMapping("/create")
    @Operation(summary = "创建shopee促销关联商品")
    @PermitAll
    public CommonResult<Long> createActivityGoods(@Valid @RequestBody List<ActivityGoodsSaveReqVO> createReqVO) {

        return success(activityGoodsService.createActivityGoods(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新shopee促销关联商品")
    @PermitAll
    public CommonResult<Boolean> updateActivityGoods(@Valid @RequestBody List<ActivityGoodsSaveReqVO> updateReqVO) {
        activityGoodsService.updateActivityGoods(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除shopee促销关联商品")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteActivityGoods(@RequestParam("id") String id) {
        activityGoodsService.deleteActivityGoods(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得shopee促销关联商品")
    @Parameter(name = "ids", description = "编号", required = true, example = "1024s")
    @PermitAll
    public CommonResult<Object> getActivityGoods(@RequestParam("ids") String ids) {
        List<ActivityGoodsDO> activityGoods = activityGoodsService.getActivityGoods(ids);
        return success(activityGoods);
    }

    @GetMapping("/page")
    @Operation(summary = "获得shopee促销关联商品分页")
    @PermitAll
    public CommonResult<PageResult<ActivityGoodsRespVO>> getActivityGoodsPage(@Valid ActivityGoodsPageReqVO pageReqVO) {

        PageResult<ActivityGoodsDO> pageResult = activityGoodsService.getActivityGoodsPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ActivityGoodsRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出shopee促销关联商品 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportActivityGoodsExcel(@Valid ActivityGoodsPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ActivityGoodsDO> list = activityGoodsService.getActivityGoodsPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "shopee促销关联商品.xls", "数据", ActivityGoodsRespVO.class,
                        BeanUtils.toBean(list, ActivityGoodsRespVO.class));
    }

}