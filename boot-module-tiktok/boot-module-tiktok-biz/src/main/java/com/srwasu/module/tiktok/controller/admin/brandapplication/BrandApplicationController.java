package com.srwasu.module.tiktok.controller.admin.brandapplication;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.tiktok.controller.admin.brandapplication.vo.BrandApplicationPageReqVO;
import com.srwasu.module.tiktok.controller.admin.brandapplication.vo.BrandApplicationRespVO;
import com.srwasu.module.tiktok.controller.admin.brandapplication.vo.BrandApplicationSaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.brandapplication.BrandApplicationDO;
import com.srwasu.module.tiktok.service.brandapplication.BrandApplicationService;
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

@Tag(name = "管理后台 - tiktok品牌授权申请")
@RestController
@RequestMapping("/tiktok/brand-application")
@Validated
public class BrandApplicationController {

    @Resource
    private BrandApplicationService brandApplicationService;

    @PostMapping("/create")
    @Operation(summary = "创建tiktok品牌授权申请")
    //@PreAuthorize("@ss.hasPermission('tiktok:brand-application:create')")
    @PermitAll
    public CommonResult<Integer> createBrandApplication(@Valid @RequestBody BrandApplicationSaveReqVO createReqVO) {
        return success(brandApplicationService.createBrandApplication(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新tiktok品牌授权申请")
    //@PreAuthorize("@ss.hasPermission('tiktok:brand-application:update')")
    @PermitAll
    public CommonResult<Boolean> updateBrandApplication(@Valid @RequestBody BrandApplicationSaveReqVO updateReqVO) {
        brandApplicationService.updateBrandApplication(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除tiktok品牌授权申请")
    @Parameter(name = "id", description = "编号", required = true)
    //@PreAuthorize("@ss.hasPermission('tiktok:brand-application:delete')")
    @PermitAll
    public CommonResult<Boolean> deleteBrandApplication(@RequestParam("id") Integer id) {
        brandApplicationService.deleteBrandApplication(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得tiktok品牌授权申请")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    //@PreAuthorize("@ss.hasPermission('tiktok:brand-application:query')")
    @PermitAll
    public CommonResult<BrandApplicationRespVO> getBrandApplication(@RequestParam("id") Integer id) {
        BrandApplicationDO brandApplication = brandApplicationService.getBrandApplication(id);
        return success(BeanUtils.toBean(brandApplication, BrandApplicationRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得tiktok品牌授权申请分页")
    //@PreAuthorize("@ss.hasPermission('tiktok:brand-application:query')")
    @PermitAll
    public CommonResult<PageResult<BrandApplicationRespVO>> getBrandApplicationPage(@Valid BrandApplicationPageReqVO pageReqVO) {
        PageResult<BrandApplicationDO> pageResult = brandApplicationService.getBrandApplicationPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, BrandApplicationRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出tiktok品牌授权申请 Excel")
    //@PreAuthorize("@ss.hasPermission('tiktok:brand-application:export')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportBrandApplicationExcel(@Valid BrandApplicationPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<BrandApplicationDO> list = brandApplicationService.getBrandApplicationPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "tiktok品牌授权申请.xls", "数据", BrandApplicationRespVO.class,
                        BeanUtils.toBean(list, BrandApplicationRespVO.class));
    }

}