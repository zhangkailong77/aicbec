package com.srwasu.module.b2b.controller.admin;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.b2b.controller.admin.vo.SiteCertificationPageReqVO;
import com.srwasu.module.b2b.controller.admin.vo.SiteCertificationRespVO;
import com.srwasu.module.b2b.controller.admin.vo.SiteCertificationSaveReqVO;
import com.srwasu.module.b2b.dal.dataobject.sitecertification.SiteCertificationDO;
import com.srwasu.module.b2b.service.sitecertification.SiteCertificationService;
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

@Tag(name = "管理后台 - 公司实地认证")
@RestController
@RequestMapping("/b2b/site-certification")
@Validated
public class SiteCertificationController {

    @Resource
    private SiteCertificationService siteCertificationService;

    @PostMapping("/create")
    @Operation(summary = "创建公司实地认证")
    @PreAuthorize("@ss.hasPermission('b2b:site-certification:create')")
    public CommonResult<Long> createSiteCertification(@Valid @RequestBody SiteCertificationSaveReqVO createReqVO) {
        return success(siteCertificationService.createSiteCertification(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新公司实地认证")
    @PreAuthorize("@ss.hasPermission('b2b:site-certification:update')")
    public CommonResult<Boolean> updateSiteCertification(@Valid @RequestBody SiteCertificationSaveReqVO updateReqVO) {
        siteCertificationService.updateSiteCertification(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除公司实地认证")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('b2b:site-certification:delete')")
    public CommonResult<Boolean> deleteSiteCertification(@RequestParam("id") Long id) {
        siteCertificationService.deleteSiteCertification(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得公司实地认证")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('b2b:site-certification:query')")
    public CommonResult<SiteCertificationRespVO> getSiteCertification(@RequestParam("id") Long id) {
        SiteCertificationDO siteCertification = siteCertificationService.getSiteCertification(id);
        return success(BeanUtils.toBean(siteCertification, SiteCertificationRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得公司实地认证分页")
    @PreAuthorize("@ss.hasPermission('b2b:site-certification:query')")
    public CommonResult<PageResult<SiteCertificationRespVO>> getSiteCertificationPage(@Valid SiteCertificationPageReqVO pageReqVO) {
        PageResult<SiteCertificationDO> pageResult = siteCertificationService.getSiteCertificationPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SiteCertificationRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出公司实地认证 Excel")
    @PreAuthorize("@ss.hasPermission('b2b:site-certification:export')")
    @OperateLog(type = EXPORT)
    public void exportSiteCertificationExcel(@Valid SiteCertificationPageReqVO pageReqVO,
                                             HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SiteCertificationDO> list = siteCertificationService.getSiteCertificationPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "公司实地认证.xls", "数据", SiteCertificationRespVO.class,
                BeanUtils.toBean(list, SiteCertificationRespVO.class));
    }

}
