package com.srwasu.module.amazon.controller.admin.attributes;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.amazon.controller.admin.attributes.vo.AttributesPageReqVO;
import com.srwasu.module.amazon.controller.admin.attributes.vo.AttributesRespVO;
import com.srwasu.module.amazon.controller.admin.attributes.vo.AttributesSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.attributes.AttributesDO;
import com.srwasu.module.amazon.service.attributes.AttributesService;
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

@Tag(name = "亚马逊管理后台 - 商品自定义属性")
@RestController
@RequestMapping("/amazon/attributes")
@Validated
public class AttributesController {

    @Resource
    private AttributesService attributesService;

    @PostMapping("/create")
    @Operation(summary = "创建商品自定义属性")
    @PreAuthorize("@ss.hasPermission('amazon:attributes:create')")
    public CommonResult<Integer> createAttributes(@Valid @RequestBody AttributesSaveReqVO createReqVO) {
        return success(attributesService.createAttributes(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新商品自定义属性")
    @PreAuthorize("@ss.hasPermission('amazon:attributes:update')")
    public CommonResult<Boolean> updateAttributes(@Valid @RequestBody AttributesSaveReqVO updateReqVO) {
        attributesService.updateAttributes(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除商品自定义属性")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('amazon:attributes:delete')")
    public CommonResult<Boolean> deleteAttributes(@RequestParam("id") Integer id) {
        attributesService.deleteAttributes(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得商品自定义属性")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('amazon:attributes:query')")
    public CommonResult<AttributesRespVO> getAttributes(@RequestParam("id") Integer id) {
        AttributesDO attributes = attributesService.getAttributes(id);
        return success(BeanUtils.toBean(attributes, AttributesRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得商品自定义属性分页")
    @PreAuthorize("@ss.hasPermission('amazon:attributes:query')")
    public CommonResult<PageResult<AttributesRespVO>> getAttributesPage(@Valid AttributesPageReqVO pageReqVO) {
        PageResult<AttributesDO> pageResult = attributesService.getAttributesPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AttributesRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出商品自定义属性 Excel")
    @PreAuthorize("@ss.hasPermission('amazon:attributes:export')")
    @OperateLog(type = EXPORT)
    public void exportAttributesExcel(@Valid AttributesPageReqVO pageReqVO,
                                      HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<AttributesDO> list = attributesService.getAttributesPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "商品自定义属性.xls", "数据", AttributesRespVO.class,
                BeanUtils.toBean(list, AttributesRespVO.class));
    }

}
