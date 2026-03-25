package com.srwasu.module.tiktok.controller.admin.categoryapplication;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.tiktok.controller.admin.categoryapplication.vo.CategoryApplicationPageReqVO;
import com.srwasu.module.tiktok.controller.admin.categoryapplication.vo.CategoryApplicationRespVO;
import com.srwasu.module.tiktok.controller.admin.categoryapplication.vo.CategoryApplicationSaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.categoryapplication.CategoryApplicationDO;
import com.srwasu.module.tiktok.service.categoryapplication.CategoryApplicationService;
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

@Tag(name = "管理后台 - tiktok商品分类资质申请")
@RestController
@RequestMapping("/tiktok/category-application")
@Validated
public class CategoryApplicationController {

    @Resource
    private CategoryApplicationService categoryApplicationService;

    @PostMapping("/create")
    @Operation(summary = "创建tiktok商品分类资质申请")
    //@PreAuthorize("@ss.hasPermission('tiktok:category-application:create')")
    @PermitAll
    public CommonResult<Long> createCategoryApplication(@Valid @RequestBody CategoryApplicationSaveReqVO createReqVO) {
        return success(categoryApplicationService.createCategoryApplication(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新tiktok商品分类资质申请")
    //@PreAuthorize("@ss.hasPermission('tiktok:category-application:update')")
    @PermitAll
    public CommonResult<Boolean> updateCategoryApplication(@Valid @RequestBody CategoryApplicationSaveReqVO updateReqVO) {
        categoryApplicationService.updateCategoryApplication(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除tiktok商品分类资质申请")
    @Parameter(name = "id", description = "编号", required = true)
    //@PreAuthorize("@ss.hasPermission('tiktok:category-application:delete')")
    @PermitAll
    public CommonResult<Boolean> deleteCategoryApplication(@RequestParam("id") Long id) {
        categoryApplicationService.deleteCategoryApplication(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得tiktok商品分类资质申请")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    //@PreAuthorize("@ss.hasPermission('tiktok:category-application:query')")
    @PermitAll
    public CommonResult<CategoryApplicationRespVO> getCategoryApplication(@RequestParam("id") Long id) {
        CategoryApplicationDO categoryApplication = categoryApplicationService.getCategoryApplication(id);
        return success(BeanUtils.toBean(categoryApplication, CategoryApplicationRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得tiktok商品分类资质申请分页")
    //@PreAuthorize("@ss.hasPermission('tiktok:category-application:query')")
    @PermitAll
    public CommonResult<PageResult<CategoryApplicationRespVO>> getCategoryApplicationPage(@Valid CategoryApplicationPageReqVO pageReqVO) {
        PageResult<CategoryApplicationRespVO> pageResult = categoryApplicationService.getCategoryApplicationPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CategoryApplicationRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出tiktok商品分类资质申请 Excel")
    //@PreAuthorize("@ss.hasPermission('tiktok:category-application:export')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportCategoryApplicationExcel(@Valid CategoryApplicationPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CategoryApplicationRespVO> list = categoryApplicationService.getCategoryApplicationPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "tiktok商品分类资质申请.xls", "数据", CategoryApplicationRespVO.class,
                        BeanUtils.toBean(list, CategoryApplicationRespVO.class));
    }

}