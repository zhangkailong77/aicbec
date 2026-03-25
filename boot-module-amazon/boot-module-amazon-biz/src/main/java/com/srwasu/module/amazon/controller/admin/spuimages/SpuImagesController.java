package com.srwasu.module.amazon.controller.admin.spuimages;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.amazon.controller.admin.spuimages.vo.SpuImagesPageReqVO;
import com.srwasu.module.amazon.controller.admin.spuimages.vo.SpuImagesRespVO;
import com.srwasu.module.amazon.controller.admin.spuimages.vo.SpuImagesSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.spuimages.SpuImagesDO;
import com.srwasu.module.amazon.service.spuimages.SpuImagesService;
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

@Tag(name = "亚马逊管理后台 - 商品图片")
@RestController
@RequestMapping("/amazon/spu-images")
@Validated
public class SpuImagesController {

    @Resource
    private SpuImagesService spuImagesService;

    @PostMapping("/create")
    @Operation(summary = "创建商品图片")
    @PreAuthorize("@ss.hasPermission('amazon:spu-images:create')")
    public CommonResult<Integer> createSpuImages(@Valid @RequestBody SpuImagesSaveReqVO createReqVO) {
        return success(spuImagesService.createSpuImages(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新商品图片")
    @PreAuthorize("@ss.hasPermission('amazon:spu-images:update')")
    public CommonResult<Boolean> updateSpuImages(@Valid @RequestBody SpuImagesSaveReqVO updateReqVO) {
        spuImagesService.updateSpuImages(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除商品图片")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('amazon:spu-images:delete')")
    public CommonResult<Boolean> deleteSpuImages(@RequestParam("id") Integer id) {
        spuImagesService.deleteSpuImages(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得商品图片")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('amazon:spu-images:query')")
    public CommonResult<SpuImagesRespVO> getSpuImages(@RequestParam("id") Integer id) {
        SpuImagesDO spuImages = spuImagesService.getSpuImages(id);
        return success(BeanUtils.toBean(spuImages, SpuImagesRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得商品图片分页")
    @PreAuthorize("@ss.hasPermission('amazon:spu-images:query')")
    public CommonResult<PageResult<SpuImagesRespVO>> getSpuImagesPage(@Valid SpuImagesPageReqVO pageReqVO) {
        PageResult<SpuImagesDO> pageResult = spuImagesService.getSpuImagesPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SpuImagesRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出商品图片 Excel")
    @PreAuthorize("@ss.hasPermission('amazon:spu-images:export')")
    @OperateLog(type = EXPORT)
    public void exportSpuImagesExcel(@Valid SpuImagesPageReqVO pageReqVO,
                                     HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SpuImagesDO> list = spuImagesService.getSpuImagesPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "商品图片.xls", "数据", SpuImagesRespVO.class,
                BeanUtils.toBean(list, SpuImagesRespVO.class));
    }

}
