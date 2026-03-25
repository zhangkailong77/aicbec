package com.srwasu.module.tiktok.controller.admin.productspecdetail;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.tiktok.controller.admin.productspecdetail.vo.TikTokProductSpecDetailPageReqVO;
import com.srwasu.module.tiktok.controller.admin.productspecdetail.vo.TikTokProductSpecDetailRespVO;
import com.srwasu.module.tiktok.controller.admin.productspecdetail.vo.TikTokProductSpecDetailSaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.productspecdetail.TikTokProductSpecDetailDO;
import com.srwasu.module.tiktok.service.productspecdetail.TikTokProductSpecDetailService;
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

@Tag(name = "管理后台 - 商品规格详情")
@RestController
@RequestMapping("/tiktok/product-spec-detail")
@Validated
public class TikTokProductSpecDetailController {

    @Resource
    private TikTokProductSpecDetailService productSpecDetailService;

    @PostMapping("/create")
    @Operation(summary = "创建商品规格详情")
    //@PreAuthorize("@ss.hasPermission('tiktok:product-spec-detail:create')")
    @PermitAll
    public CommonResult<Long> createProductSpecDetail(@Valid @RequestBody TikTokProductSpecDetailSaveReqVO createReqVO) {
        return success(productSpecDetailService.createProductSpecDetail(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新商品规格详情")
    //@PreAuthorize("@ss.hasPermission('tiktok:product-spec-detail:update')")
    @PermitAll
    public CommonResult<Boolean> updateProductSpecDetail(@Valid @RequestBody TikTokProductSpecDetailSaveReqVO updateReqVO) {
        productSpecDetailService.updateProductSpecDetail(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除商品规格详情")
    @Parameter(name = "id", description = "编号", required = true)
    //@PreAuthorize("@ss.hasPermission('tiktok:product-spec-detail:delete')")
    @PermitAll
    public CommonResult<Boolean> deleteProductSpecDetail(@RequestParam("id") Integer id) {
        productSpecDetailService.deleteProductSpecDetail(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得商品规格详情")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    //@PreAuthorize("@ss.hasPermission('tiktok:product-spec-detail:query')")
    @PermitAll
    public CommonResult<TikTokProductSpecDetailRespVO> getProductSpecDetail(@RequestParam("id") Integer id) {
        TikTokProductSpecDetailDO productSpecDetail = productSpecDetailService.getProductSpecDetail(id);
        return success(BeanUtils.toBean(productSpecDetail, TikTokProductSpecDetailRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得商品规格详情分页")
    //@PreAuthorize("@ss.hasPermission('tiktok:product-spec-detail:query')")
    @PermitAll
    public CommonResult<PageResult<TikTokProductSpecDetailRespVO>> getProductSpecDetailPage(@Valid TikTokProductSpecDetailPageReqVO pageReqVO) {
        PageResult<TikTokProductSpecDetailDO> pageResult = productSpecDetailService.getProductSpecDetailPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, TikTokProductSpecDetailRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出商品规格详情 Excel")
    //@PreAuthorize("@ss.hasPermission('tiktok:product-spec-detail:export')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportProductSpecDetailExcel(@Valid TikTokProductSpecDetailPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<TikTokProductSpecDetailDO> list = productSpecDetailService.getProductSpecDetailPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "商品规格详情.xls", "数据", TikTokProductSpecDetailRespVO.class,
                        BeanUtils.toBean(list, TikTokProductSpecDetailRespVO.class));
    }

}