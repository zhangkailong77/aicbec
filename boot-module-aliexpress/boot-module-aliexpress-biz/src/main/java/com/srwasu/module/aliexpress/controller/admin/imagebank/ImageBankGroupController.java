package com.srwasu.module.aliexpress.controller.admin.imagebank;

import org.springframework.web.bind.annotation.*;

import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;


import java.util.*;
import java.io.IOException;

import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import static com.srwasu.framework.common.pojo.CommonResult.success;

import com.srwasu.framework.excel.core.util.ExcelUtils;

import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import static com.srwasu.framework.operatelog.core.enums.OperateTypeEnum.*;

import com.srwasu.module.aliexpress.controller.admin.imagebank.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.imagebank.ImageBankGroupDO;
import com.srwasu.module.aliexpress.service.imagebank.ImageBankGroupService;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 速卖通-图片银行-分组")
@RestController
@RequestMapping("/aliexpress/image-bank-group")
@Validated
public class ImageBankGroupController {

    @Resource
    private ImageBankGroupService imageBankGroupService;

    @PostMapping("/create")
    @Operation(summary = "创建速卖通-图片银行-分组")
//    @PreAuthorize("@ss.hasPermission('aliexpress:image-bank-group:create')")
    public CommonResult<Long> createImageBankGroup(@Valid @RequestBody ImageBankGroupSaveReqVO createReqVO) {
        return success(imageBankGroupService.createImageBankGroup(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新速卖通-图片银行-分组")
//    @PreAuthorize("@ss.hasPermission('aliexpress:image-bank-group:update')")
    public CommonResult<Boolean> updateImageBankGroup(@Valid @RequestBody ImageBankGroupSaveReqVO updateReqVO) {
        imageBankGroupService.updateImageBankGroup(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete/{id}")
    @Operation(summary = "删除速卖通-图片银行-分组")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('aliexpress:image-bank-group:delete')")
    public CommonResult<Boolean> deleteImageBankGroup(@PathVariable("id") Long id) {
        imageBankGroupService.deleteImageBankGroup(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得速卖通-图片银行-分组")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('aliexpress:image-bank-group:query')")
    public CommonResult<ImageBankGroupRespVO> getImageBankGroup(@RequestParam("id") Long id) {
        ImageBankGroupDO imageBankGroup = imageBankGroupService.getImageBankGroup(id);
        return success(BeanUtils.toBean(imageBankGroup, ImageBankGroupRespVO.class));
    }

    @PostMapping("/page")
    @Operation(summary = "获得速卖通-图片银行-分组分页")
//    @PreAuthorize("@ss.hasPermission('aliexpress:image-bank-group:query')")
    public CommonResult<PageResult<ImageBankGroupRespVO>> getImageBankGroupPage(@Valid @RequestBody ImageBankGroupPageReqVO pageReqVO) {
        PageResult<ImageBankGroupDO> pageResult = imageBankGroupService.getImageBankGroupPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ImageBankGroupRespVO.class));
    }
    @GetMapping("/queryAll")
    @Operation(summary = "获得速卖通-图片银行-获取所有分组")
//    @PreAuthorize("@ss.hasPermission('aliexpress:image-bank-group:query')")
    public CommonResult<List<ImageBankGroupRespVO>> queryAll() {
        List<ImageBankGroupDO> list = imageBankGroupService.queryAll();
        return success(BeanUtils.toBean(list, ImageBankGroupRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出速卖通-图片银行-分组 Excel")
//    @PreAuthorize("@ss.hasPermission('aliexpress:image-bank-group:export')")
    @OperateLog(type = EXPORT)
    public void exportImageBankGroupExcel(@Valid ImageBankGroupPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ImageBankGroupDO> list = imageBankGroupService.getImageBankGroupPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "速卖通-图片银行-分组.xls", "数据", ImageBankGroupRespVO.class,
                        BeanUtils.toBean(list, ImageBankGroupRespVO.class));
    }



}