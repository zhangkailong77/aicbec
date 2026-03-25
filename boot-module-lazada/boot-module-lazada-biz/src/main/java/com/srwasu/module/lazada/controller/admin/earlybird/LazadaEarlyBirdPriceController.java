package com.srwasu.module.lazada.controller.admin.earlybird;

import com.srwasu.module.lazada.controller.admin.earlybird.vo.EarlyBirdPricePageReqVO;
import com.srwasu.module.lazada.controller.admin.earlybird.vo.EarlyBirdPriceRespVO;
import com.srwasu.module.lazada.controller.admin.earlybird.vo.EarlyBirdPriceSaveReqVO;
import com.srwasu.module.lazada.dal.dataobject.earlybird.LazadaEarlyBirdPriceDO;
import com.srwasu.module.lazada.service.earlybird.LazadaEarlyBirdPriceService;
import com.srwasu.module.lazada.utils.LazadaUserUtil;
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


import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - lazada早鸟价")
@RestController
@RequestMapping("/lazada/early-bird-price")
@Validated
public class LazadaEarlyBirdPriceController {

    @Resource
    private LazadaEarlyBirdPriceService lazadaEarlyBirdPriceService;

    @Resource
    private LazadaUserUtil userUtil;

    @PostMapping("/create")
    @Operation(summary = "创建lazada早鸟价")
    @PermitAll
    public CommonResult<List<Long>> createEarlyBirdPrice(@Valid @RequestBody EarlyBirdPriceSaveReqVO createReqVO) {
        createReqVO.setSId(userUtil.getSid());
        System.out.println(createReqVO);
        return success(lazadaEarlyBirdPriceService.createEarlyBirdPrice(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新lazada早鸟价")
    @PermitAll
    public CommonResult<Boolean> updateEarlyBirdPrice(@Valid @RequestBody EarlyBirdPriceSaveReqVO updateReqVO) {
        lazadaEarlyBirdPriceService.updateEarlyBirdPrice(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除lazada早鸟价")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteEarlyBirdPrice(@RequestParam("id") Long id) {
        lazadaEarlyBirdPriceService.deleteEarlyBirdPrice(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得lazada早鸟价")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<EarlyBirdPriceRespVO> getEarlyBirdPrice(@RequestParam("id") Long id) {
        LazadaEarlyBirdPriceDO earlyBirdPrice = lazadaEarlyBirdPriceService.getEarlyBirdPrice(id);
        return success(BeanUtils.toBean(earlyBirdPrice, EarlyBirdPriceRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得lazada早鸟价分页")
    @PermitAll
    public CommonResult<PageResult<EarlyBirdPriceRespVO>> getEarlyBirdPricePage(@Valid EarlyBirdPricePageReqVO pageReqVO) {
        System.out.println(pageReqVO);
        pageReqVO.setSId(userUtil.getSid());
        PageResult<LazadaEarlyBirdPriceDO> pageResult = lazadaEarlyBirdPriceService.getEarlyBirdPricePage(pageReqVO);
        System.out.println(pageResult);
        return success(BeanUtils.toBean(pageResult, EarlyBirdPriceRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出lazada早鸟价 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportEarlyBirdPriceExcel(@Valid EarlyBirdPricePageReqVO pageReqVO,
                                          HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<LazadaEarlyBirdPriceDO> list = lazadaEarlyBirdPriceService.getEarlyBirdPricePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "lazada早鸟价.xls", "数据", EarlyBirdPriceRespVO.class,
                BeanUtils.toBean(list, EarlyBirdPriceRespVO.class));
    }
}
