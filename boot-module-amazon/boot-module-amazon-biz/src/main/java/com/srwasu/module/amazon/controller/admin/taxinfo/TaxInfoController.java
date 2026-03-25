package com.srwasu.module.amazon.controller.admin.taxinfo;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.amazon.controller.admin.taxinfo.vo.TaxInfoPageReqVO;
import com.srwasu.module.amazon.controller.admin.taxinfo.vo.TaxInfoRespVO;
import com.srwasu.module.amazon.controller.admin.taxinfo.vo.TaxInfoSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.taxinfo.TaxInfoDO;
import com.srwasu.module.amazon.service.taxinfo.TaxInfoService;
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

@Tag(name = "亚马逊管理后台 - 税务信息")
@RestController
@RequestMapping("/amazon/tax-info")
@Validated
public class TaxInfoController {

    @Resource
    private TaxInfoService taxInfoService;

    @PostMapping("/create")
    @Operation(summary = "创建税务信息")
//    @PreAuthorize("@ss.hasPermission('amazon:tax-info:export')")
    @PermitAll
    public CommonResult<Integer> createTaxInfo(@Valid @RequestBody TaxInfoSaveReqVO createReqVO) {
        return success(taxInfoService.createTaxInfo(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新税务信息")
//    @PreAuthorize("@ss.hasPermission('amazon:tax-info:export')")
    @PermitAll
    public CommonResult<Boolean> updateTaxInfo(@Valid @RequestBody TaxInfoSaveReqVO updateReqVO) {
        taxInfoService.updateTaxInfo(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除税务信息")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('amazon:tax-info:export')")
    @PermitAll
    public CommonResult<Boolean> deleteTaxInfo(@RequestParam("id") Integer id) {
        taxInfoService.deleteTaxInfo(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得税务信息")
    @Parameter(name = "id", description = "卖家id", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('amazon:tax-info:export')")
    @PermitAll
    public CommonResult<TaxInfoRespVO> getTaxInfo(@RequestParam("id") Integer id) {
        TaxInfoDO taxInfo = taxInfoService.getTaxInfo(id);
        return success(BeanUtils.toBean(taxInfo, TaxInfoRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得税务信息分页")
//    @PreAuthorize("@ss.hasPermission('amazon:tax-info:export')")
    @PermitAll
    public CommonResult<PageResult<TaxInfoRespVO>> getTaxInfoPage(@Valid TaxInfoPageReqVO pageReqVO) {
        PageResult<TaxInfoDO> pageResult = taxInfoService.getTaxInfoPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, TaxInfoRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出税务信息 Excel")
//    @PreAuthorize("@ss.hasPermission('amazon:tax-info:export')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportTaxInfoExcel(@Valid TaxInfoPageReqVO pageReqVO,
                                   HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<TaxInfoDO> list = taxInfoService.getTaxInfoPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "税务信息.xls", "数据", TaxInfoRespVO.class,
                BeanUtils.toBean(list, TaxInfoRespVO.class));
    }

}
