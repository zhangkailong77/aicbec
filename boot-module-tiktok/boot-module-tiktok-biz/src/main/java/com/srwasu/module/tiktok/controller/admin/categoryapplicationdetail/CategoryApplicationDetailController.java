package com.srwasu.module.tiktok.controller.admin.categoryapplicationdetail;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.tiktok.controller.admin.categoryapplicationdetail.vo.CategoryApplicationDetailPageReqVO;
import com.srwasu.module.tiktok.controller.admin.categoryapplicationdetail.vo.CategoryApplicationDetailRespVO;
import com.srwasu.module.tiktok.controller.admin.categoryapplicationdetail.vo.CategoryApplicationDetailSaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.categoryapplicationdetail.CategoryApplicationDetailDO;
import com.srwasu.module.tiktok.service.categoryapplicationdetail.CategoryApplicationDetailService;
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

@Tag(name = "管理后台 - tiktok商品分类资质申请详细")
@RestController
@RequestMapping("/tiktok/category-application-detail")
@Validated
public class CategoryApplicationDetailController {

    @Resource
    private CategoryApplicationDetailService categoryApplicationDetailService;

    @PostMapping("/create")
    @Operation(summary = "创建tiktok商品分类资质申请详细")
    @PreAuthorize("@ss.hasPermission('tiktok:category-application-detail:create')")
    public CommonResult<Long> createCategoryApplicationDetail(@Valid @RequestBody CategoryApplicationDetailSaveReqVO createReqVO) {
        return success(categoryApplicationDetailService.createCategoryApplicationDetail(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新tiktok商品分类资质申请详细")
    @PreAuthorize("@ss.hasPermission('tiktok:category-application-detail:update')")
    public CommonResult<Boolean> updateCategoryApplicationDetail(@Valid @RequestBody CategoryApplicationDetailSaveReqVO updateReqVO) {
        categoryApplicationDetailService.updateCategoryApplicationDetail(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除tiktok商品分类资质申请详细")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('tiktok:category-application-detail:delete')")
    public CommonResult<Boolean> deleteCategoryApplicationDetail(@RequestParam("id") Long id) {
        categoryApplicationDetailService.deleteCategoryApplicationDetail(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得tiktok商品分类资质申请详细")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('tiktok:category-application-detail:query')")
    public CommonResult<CategoryApplicationDetailRespVO> getCategoryApplicationDetail(@RequestParam("id") Long id) {
        CategoryApplicationDetailDO categoryApplicationDetail = categoryApplicationDetailService.getCategoryApplicationDetail(id);
        return success(BeanUtils.toBean(categoryApplicationDetail, CategoryApplicationDetailRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得tiktok商品分类资质申请详细分页")
    @PreAuthorize("@ss.hasPermission('tiktok:category-application-detail:query')")
    public CommonResult<PageResult<CategoryApplicationDetailRespVO>> getCategoryApplicationDetailPage(@Valid CategoryApplicationDetailPageReqVO pageReqVO) {
        PageResult<CategoryApplicationDetailDO> pageResult = categoryApplicationDetailService.getCategoryApplicationDetailPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CategoryApplicationDetailRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出tiktok商品分类资质申请详细 Excel")
    @PreAuthorize("@ss.hasPermission('tiktok:category-application-detail:export')")
    @OperateLog(type = EXPORT)
    public void exportCategoryApplicationDetailExcel(@Valid CategoryApplicationDetailPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CategoryApplicationDetailDO> list = categoryApplicationDetailService.getCategoryApplicationDetailPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "tiktok商品分类资质申请详细.xls", "数据", CategoryApplicationDetailRespVO.class,
                        BeanUtils.toBean(list, CategoryApplicationDetailRespVO.class));
    }

}