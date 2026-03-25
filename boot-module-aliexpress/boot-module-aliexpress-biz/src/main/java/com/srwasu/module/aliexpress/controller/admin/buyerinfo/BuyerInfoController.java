package com.srwasu.module.aliexpress.controller.admin.buyerinfo;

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

import com.srwasu.module.aliexpress.controller.admin.buyerinfo.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.buyerinfo.BuyerInfoDO;
import com.srwasu.module.aliexpress.service.buyerinfo.BuyerInfoService;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 速卖通-买家信息")
@RestController
@RequestMapping("/aliexpress/buyer-info")
@Validated
public class BuyerInfoController {

    @Resource
    private BuyerInfoService buyerInfoService;

    @PostMapping("/create")
    @Operation(summary = "创建速卖通-买家信息")
//    @PreAuthorize("@ss.hasPermission('aliexpress:buyer-info:create')")
    public CommonResult<Long> createBuyerInfo(@Valid @RequestBody BuyerInfoSaveReqVO createReqVO) {
        return success(buyerInfoService.createBuyerInfo(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新速卖通-买家信息")
//    @PreAuthorize("@ss.hasPermission('aliexpress:buyer-info:update')")
    public CommonResult<Boolean> updateBuyerInfo(@Valid @RequestBody BuyerInfoSaveReqVO updateReqVO) {
        buyerInfoService.updateBuyerInfo(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除速卖通-买家信息")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('aliexpress:buyer-info:delete')")
    public CommonResult<Boolean> deleteBuyerInfo(@RequestParam("id") Long id) {
        buyerInfoService.deleteBuyerInfo(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得速卖通-买家信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('aliexpress:buyer-info:query')")
    public CommonResult<BuyerInfoRespVO> getBuyerInfo(@RequestParam("id") Long id) {
        BuyerInfoDO buyerInfo = buyerInfoService.getBuyerInfo(id);
        return success(BeanUtils.toBean(buyerInfo, BuyerInfoRespVO.class));
    }

    @PostMapping("/page")
    @Operation(summary = "获得速卖通-买家信息分页")
//    @PreAuthorize("@ss.hasPermission('aliexpress:buyer-info:query')")
    public CommonResult<PageResult<BuyerInfoRespVO>> getBuyerInfoPage(@Valid @RequestBody BuyerInfoPageReqVO pageReqVO) {
        PageResult<BuyerInfoDO> pageResult = buyerInfoService.getBuyerInfoPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, BuyerInfoRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出速卖通-买家信息 Excel")
//    @PreAuthorize("@ss.hasPermission('aliexpress:buyer-info:export')")
    @OperateLog(type = EXPORT)
    public void exportBuyerInfoExcel(@Valid BuyerInfoPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<BuyerInfoDO> list = buyerInfoService.getBuyerInfoPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "速卖通-买家信息.xls", "数据", BuyerInfoRespVO.class,
                        BeanUtils.toBean(list, BuyerInfoRespVO.class));
    }

}