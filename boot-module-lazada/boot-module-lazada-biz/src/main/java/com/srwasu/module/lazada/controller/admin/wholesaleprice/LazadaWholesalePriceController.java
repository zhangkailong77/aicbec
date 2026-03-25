package com.srwasu.module.lazada.controller.admin.wholesaleprice;

import com.srwasu.module.lazada.controller.admin.wholesaleprice.vo.WholesalePricePageReqVO;
import com.srwasu.module.lazada.controller.admin.wholesaleprice.vo.WholesalePriceRespVO;
import com.srwasu.module.lazada.controller.admin.wholesaleprice.vo.WholesalePriceSaveReqVO;
import com.srwasu.module.lazada.dal.dataobject.wholesaleprice.LazadaWholesalePriceDO;
import com.srwasu.module.lazada.service.wholesaleprice.LazadaWholesalePriceService;
import com.srwasu.module.lazada.utils.LazadaUserUtil;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;
import java.util.List;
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
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - lazada批发价格")
@RestController
@RequestMapping("/lazada/wholesale-price")
@Validated
public class LazadaWholesalePriceController {

    @Resource
    private LazadaWholesalePriceService wholesalePriceService;

    @Resource
    private LazadaUserUtil userUtil;

    @PostMapping("/create")
    @Operation(summary = "创建lazada批发价格")
    public CommonResult<Long> createWholesalePrice(@Valid @RequestBody WholesalePriceSaveReqVO createReqVO) {
        System.out.println(createReqVO);
        createReqVO.setSId(userUtil.getSid());
        return success(wholesalePriceService.createWholesalePrice(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新lazada批发价格")
    public CommonResult<Boolean> updateWholesalePrice(@Valid @RequestBody WholesalePriceSaveReqVO updateReqVO) {
        wholesalePriceService.updateWholesalePrice(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除lazada批发价格")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteWholesalePrice(@RequestParam("id") Long id) {
        wholesalePriceService.deleteWholesalePrice(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得lazada批发价格")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<WholesalePriceRespVO> getWholesalePrice(@RequestParam("id") Long id) {
        LazadaWholesalePriceDO wholesalePrice = wholesalePriceService.getWholesalePrice(id);
        return success(BeanUtils.toBean(wholesalePrice, WholesalePriceRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得lazada批发价格分页")
    public CommonResult<PageResult<WholesalePriceRespVO>> getWholesalePricePage(@Valid WholesalePricePageReqVO pageReqVO) {
        pageReqVO.setSId(userUtil.getSid());
        PageResult<LazadaWholesalePriceDO> pageResult = wholesalePriceService.getWholesalePricePage(pageReqVO);
        System.out.println(pageResult);
        return success(BeanUtils.toBean(pageResult, WholesalePriceRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出lazada批发价格 Excel")
    @OperateLog(type = EXPORT)
    public void exportWholesalePriceExcel(@Valid WholesalePricePageReqVO pageReqVO,
                                          HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<LazadaWholesalePriceDO> list = wholesalePriceService.getWholesalePricePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "lazada批发价格.xls", "数据", WholesalePriceRespVO.class,
                BeanUtils.toBean(list, WholesalePriceRespVO.class));
    }
}
