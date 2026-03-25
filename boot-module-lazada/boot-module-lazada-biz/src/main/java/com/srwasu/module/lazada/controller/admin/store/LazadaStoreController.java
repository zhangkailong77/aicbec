package com.srwasu.module.lazada.controller.admin.store;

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

import com.srwasu.module.lazada.controller.admin.store.vo.*;
import com.srwasu.module.lazada.dal.dataobject.store.LazadaStoreDO;
import com.srwasu.module.lazada.service.store.LazadaStoreService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - lazada-店铺")
@RestController
@RequestMapping("/lazada/store")
@Validated
public class LazadaStoreController {

    @Resource
    private LazadaStoreService lazadaStoreService;

    @PostMapping("/create")
    @Operation(summary = "创建lazada-店铺")
    @PermitAll
    public CommonResult<Long> createStore(@Valid @RequestBody LazadaStoreSaveReqVO createReqVO) {
        return success(lazadaStoreService.createStore(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新lazada-店铺")
    @PermitAll
    public CommonResult<Boolean> updateStore(@Valid @RequestBody LazadaStoreSaveReqVO updateReqVO) {
        lazadaStoreService.updateStore(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除lazada-店铺")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteStore(@RequestParam("id") Long id) {
        lazadaStoreService.deleteStore(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得lazada-店铺")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<LazadaStoreRespVO> getStore(@RequestParam("id") Long id) {
        LazadaStoreDO store = lazadaStoreService.getStore(id);
        return success(BeanUtils.toBean(store, LazadaStoreRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得lazada-店铺分页")
    @PermitAll
    public CommonResult<PageResult<LazadaStoreRespVO>> getStorePage(@Valid LazadaStorePageReqVO pageReqVO) {
        PageResult<LazadaStoreDO> pageResult = lazadaStoreService.getStorePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, LazadaStoreRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出lazada-店铺 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportStoreExcel(@Valid LazadaStorePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<LazadaStoreDO> list = lazadaStoreService.getStorePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "lazada-店铺.xls", "数据", LazadaStoreRespVO.class,
                        BeanUtils.toBean(list, LazadaStoreRespVO.class));
    }

}