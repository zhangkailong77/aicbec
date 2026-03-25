package com.srwasu.module.b2b.controller.admin.promotion;

import com.srwasu.framework.security.core.LoginUser;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.b2b.dal.dataobject.promotionproduct.PromotionProductDO;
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

import com.srwasu.module.b2b.controller.admin.promotion.vo.*;
import com.srwasu.module.b2b.dal.dataobject.promotion.PromotionDO;
import com.srwasu.module.b2b.service.promotion.PromotionService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - b2b-P4P外贸直通车")
@RestController
@RequestMapping("/b2b/promotion")
@Validated
public class PromotionController {

    @Resource
    private PromotionService promotionService;

    @PostMapping("/create")
    @Operation(summary = "创建b2b-P4P外贸直通车")
    @PermitAll
    public CommonResult<Long> createPromotion(@Valid @RequestBody PromotionSaveReqVO createReqVO) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        Long userId = loginUser.getId();
        createReqVO.setCreator(userId);
        return success(promotionService.createPromotion(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新b2b-P4P外贸直通车")
    @PermitAll
    public CommonResult<Boolean> updatePromotion(@Valid @RequestBody List<PromotionSaveReqVO> updateReqVO) {
        promotionService.updatePromotion(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除b2b-P4P外贸直通车")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deletePromotion(@RequestParam("id") Long id) {
        promotionService.deletePromotion(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得b2b-P4P外贸直通车")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult< List<PromotionProductDO> > getPromotion(@RequestParam(name = "id",required = false) Long id, @RequestParam(name = "status",required = false) String status, @RequestParam(name ="productName",required = false) String productName) {
        List<PromotionProductDO> promotion = promotionService.getPromotion(id,status,productName);
        return success(promotion);
    }

    @GetMapping("/page")
    @Operation(summary = "获得b2b-P4P外贸直通车分页")
    @PermitAll
    public CommonResult<PageResult<PromotionRespVO>> getPromotionPage(@Valid PromotionPageReqVO pageReqVO) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        Long userId = loginUser.getId();
        pageReqVO.setCreator(userId+"");
        PageResult<PromotionDO> pageResult = promotionService.getPromotionPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, PromotionRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出b2b-P4P外贸直通车 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportPromotionExcel(@Valid PromotionPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<PromotionDO> list = promotionService.getPromotionPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "b2b-P4P外贸直通车.xls", "数据", PromotionRespVO.class,
                        BeanUtils.toBean(list, PromotionRespVO.class));
    }

}