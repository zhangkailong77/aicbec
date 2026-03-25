package com.srwasu.module.shopee.controller.admin.store;

import com.srwasu.module.shopee.utils.ShopeeUserUtil;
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

import com.srwasu.module.shopee.controller.admin.store.vo.*;
import com.srwasu.module.shopee.dal.dataobject.store.StoreDO;
import com.srwasu.module.shopee.service.store.StoreService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - shopee-店铺")
@RestController
@RequestMapping("/shopee/store")
@Validated
public class StoreController {

    @Resource
    private StoreService storeService;


    @Resource
    private ShopeeUserUtil userUtil;

    @PostMapping("/create")
    @Operation(summary = "创建shopee-店铺")
    @PermitAll
    public CommonResult<Long> createStore(@Valid @RequestBody StoreSaveReqVO createReqVO) {
        createReqVO.setSId(userUtil.getSid());
        return success(storeService.createStore(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新shopee-店铺")
    @PermitAll
    public CommonResult<Boolean> updateStore(@Valid @RequestBody StoreSaveReqVO updateReqVO) {
        storeService.updateStore(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除shopee-店铺")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteStore(@RequestParam("id") Long id) {
        storeService.deleteStore(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得shopee-店铺")
    @PermitAll
    public CommonResult<StoreRespVO> getStore() {
        StoreDO store = storeService.getStore();
        return success(BeanUtils.toBean(store, StoreRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得shopee-店铺分页")
    @PermitAll
    public CommonResult<PageResult<StoreRespVO>> getStorePage(@Valid StorePageReqVO pageReqVO) {
        pageReqVO.setSId(userUtil.getSid());
        PageResult<StoreDO> pageResult = storeService.getStorePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StoreRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出shopee-店铺 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportStoreExcel(@Valid StorePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StoreDO> list = storeService.getStorePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "shopee-店铺.xls", "数据", StoreRespVO.class,
                        BeanUtils.toBean(list, StoreRespVO.class));
    }

}