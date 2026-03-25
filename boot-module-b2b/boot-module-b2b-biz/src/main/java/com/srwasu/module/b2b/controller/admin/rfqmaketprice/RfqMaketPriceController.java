package com.srwasu.module.b2b.controller.admin.rfqmaketprice;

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

import com.srwasu.module.b2b.controller.admin.rfqmaketprice.vo.*;
import com.srwasu.module.b2b.dal.dataobject.rfqmaketprice.RfqMaketPriceDO;
import com.srwasu.module.b2b.service.rfqmaketprice.RfqMaketPriceService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - b2b-rfq市场报价价格信息")
@RestController
@RequestMapping("/b2b/rfq-maket-price")
@Validated
public class RfqMaketPriceController {

    @Resource
    private RfqMaketPriceService rfqMaketPriceService;

    @PostMapping("/create")
    @Operation(summary = "创建b2b-rfq市场报价价格信息")
    @PermitAll
    public CommonResult<String> createRfqMaketPrice(@Valid @RequestBody List<RfqMaketPriceSaveReqVO> createReqVO) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        Long userId = loginUser.getId();
        createReqVO.stream().forEach(f->{
            f.setCreator(userId);
        });
        return success(rfqMaketPriceService.createRfqMaketPrice(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新b2b-rfq市场报价价格信息")
    @PermitAll
    public CommonResult<Boolean> updateRfqMaketPrice(@Valid @RequestBody List<RfqMaketPriceSaveReqVO> updateReqVO) {


        rfqMaketPriceService.updateRfqMaketPrice(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除b2b-rfq市场报价价格信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteRfqMaketPrice(@RequestParam("id") Long id) {
        rfqMaketPriceService.deleteRfqMaketPrice(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得b2b-rfq市场报价价格信息")
    @Parameter(name = "ids", description = "编号", required = true, example = "1024,123,666")
    @PermitAll
    public CommonResult<List<RfqMaketPriceDO>> getRfqMaketPrice(@RequestParam("ids") String id) {
        List<RfqMaketPriceDO> rfqMaketPrice = rfqMaketPriceService.getRfqMaketPrice(id);
        return success(rfqMaketPrice);
    }

    @GetMapping("/page")
    @Operation(summary = "获得b2b-rfq市场报价价格信息分页")
    @PermitAll
    public CommonResult<PageResult<RfqMaketPriceRespVO>> getRfqMaketPricePage(@Valid RfqMaketPricePageReqVO pageReqVO) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        Long userId = loginUser.getId();
        pageReqVO.setCreator(userId);
        PageResult<RfqMaketPriceDO> pageResult = rfqMaketPriceService.getRfqMaketPricePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, RfqMaketPriceRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出b2b-rfq市场报价价格信息 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportRfqMaketPriceExcel(@Valid RfqMaketPricePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<RfqMaketPriceDO> list = rfqMaketPriceService.getRfqMaketPricePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "b2b-rfq市场报价价格信息.xls", "数据", RfqMaketPriceRespVO.class,
                        BeanUtils.toBean(list, RfqMaketPriceRespVO.class));
    }

}