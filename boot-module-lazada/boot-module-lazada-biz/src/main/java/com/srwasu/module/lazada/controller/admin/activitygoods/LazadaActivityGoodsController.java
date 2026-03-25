package com.srwasu.module.lazada.controller.admin.activitygoods;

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

import com.srwasu.module.lazada.controller.admin.activitygoods.vo.*;
import com.srwasu.module.lazada.dal.dataobject.activitygoods.LazadaActivityGoodsDO;
import com.srwasu.module.lazada.service.activitygoods.LazadaActivityGoodsService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - lazada促销关联商品")
@RestController
@RequestMapping("/lazada/activity-goods")
@Validated
public class LazadaActivityGoodsController {

    @Resource
    private LazadaActivityGoodsService lazadaActivityGoodsService;

    @PostMapping("/create")
    @Operation(summary = "创建lazada促销关联商品")
    @PermitAll
    public CommonResult<Long> createActivityGoods(@Valid @RequestBody List<ActivityGoodsSaveReqVO> createReqVO) {
        return success(lazadaActivityGoodsService.createActivityGoods(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新lazada促销关联商品")
    @PermitAll
    public CommonResult<Boolean> updateActivityGoods(@Valid @RequestBody List<ActivityGoodsSaveReqVO> updateReqVO) {
        lazadaActivityGoodsService.updateActivityGoods(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除lazada促销关联商品")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteActivityGoods(@RequestParam("id") String id) {
        lazadaActivityGoodsService.deleteActivityGoods(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得lazada促销关联商品")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public Object getActivityGoods(@RequestParam("ids") String id) {
        List<LazadaActivityGoodsDO> activityGoods = lazadaActivityGoodsService.getActivityGoods(id);
        return success(activityGoods);
    }

    @GetMapping("/page")
    @Operation(summary = "获得lazada促销关联商品分页")
    @PermitAll
    public CommonResult<PageResult<ActivityGoodsRespVO>> getActivityGoodsPage(@Valid ActivityGoodsPageReqVO pageReqVO) {
        PageResult<LazadaActivityGoodsDO> pageResult = lazadaActivityGoodsService.getActivityGoodsPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ActivityGoodsRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出lazada促销关联商品 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportActivityGoodsExcel(@Valid ActivityGoodsPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<LazadaActivityGoodsDO> list = lazadaActivityGoodsService.getActivityGoodsPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "lazada促销关联商品.xls", "数据", ActivityGoodsRespVO.class,
                        BeanUtils.toBean(list, ActivityGoodsRespVO.class));
    }

}