package com.srwasu.module.amazon.controller.admin.freighttemplatecarrier;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.amazon.controller.admin.freighttemplatecarrier.vo.FreightTemplateCarrierPageReqVO;
import com.srwasu.module.amazon.controller.admin.freighttemplatecarrier.vo.FreightTemplateCarrierRespVO;
import com.srwasu.module.amazon.controller.admin.freighttemplatecarrier.vo.FreightTemplateCarrierSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.freighttemplatecarrier.FreightTemplateCarrierDO;
import com.srwasu.module.amazon.service.freighttemplatecarrier.FreightTemplateCarrierService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

import static com.srwasu.framework.common.pojo.CommonResult.success;
import static com.srwasu.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "亚马逊管理后台 - 运费模板承运商")
@RestController
@RequestMapping("/amazon/freight-template-carrier")
@Validated
public class FreightTemplateCarrierController {

    @Resource
    private FreightTemplateCarrierService freightTemplateCarrierService;

    @PostMapping("/create")
    @Operation(summary = "创建运费模板承运商")
    @PreAuthorize("@ss.hasPermission('amazon:freight-template-carrier:create')")
    public CommonResult<Integer> createFreightTemplateCarrier(@Valid @RequestBody FreightTemplateCarrierSaveReqVO createReqVO) {
        return success(freightTemplateCarrierService.createFreightTemplateCarrier(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新运费模板承运商")
    @PreAuthorize("@ss.hasPermission('amazon:freight-template-carrier:update')")
    public CommonResult<Boolean> updateFreightTemplateCarrier(@Valid @RequestBody FreightTemplateCarrierSaveReqVO updateReqVO) {
        freightTemplateCarrierService.updateFreightTemplateCarrier(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除运费模板承运商")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('amazon:freight-template-carrier:delete')")
    public CommonResult<Boolean> deleteFreightTemplateCarrier(@RequestParam("id") Integer id) {
        freightTemplateCarrierService.deleteFreightTemplateCarrier(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得运费模板承运商")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('amazon:freight-template-carrier:query')")
    public CommonResult<FreightTemplateCarrierRespVO> getFreightTemplateCarrier(@RequestParam("id") Integer id) {
        FreightTemplateCarrierDO freightTemplateCarrier = freightTemplateCarrierService.getFreightTemplateCarrier(id);
        return success(BeanUtils.toBean(freightTemplateCarrier, FreightTemplateCarrierRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得运费模板承运商分页")
    @PreAuthorize("@ss.hasPermission('amazon:freight-template-carrier:query')")
    public CommonResult<PageResult<FreightTemplateCarrierRespVO>> getFreightTemplateCarrierPage(@Valid FreightTemplateCarrierPageReqVO pageReqVO) {
        PageResult<FreightTemplateCarrierDO> pageResult = freightTemplateCarrierService.getFreightTemplateCarrierPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, FreightTemplateCarrierRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出运费模板承运商 Excel")
    @PreAuthorize("@ss.hasPermission('amazon:freight-template-carrier:export')")
    @OperateLog(type = EXPORT)
    public void exportFreightTemplateCarrierExcel(@Valid FreightTemplateCarrierPageReqVO pageReqVO,
                                                  HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<FreightTemplateCarrierDO> list = freightTemplateCarrierService.getFreightTemplateCarrierPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "运费模板承运商.xls", "数据", FreightTemplateCarrierRespVO.class,
                BeanUtils.toBean(list, FreightTemplateCarrierRespVO.class));
    }

}
