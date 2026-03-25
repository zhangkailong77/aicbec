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
import com.srwasu.module.aliexpress.dal.dataobject.imagebank.ImageBankInfoDO;
import com.srwasu.module.aliexpress.service.imagebank.ImageBankInfoService;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 速卖通-图片银行-详情")
@RestController
@RequestMapping("/aliexpress/image-bank-info")
@Validated
public class ImageBankInfoController {

    @Resource
    private ImageBankInfoService imageBankInfoService;

    @PostMapping("/create")
    @Operation(summary = "创建速卖通-图片银行-详情")
//    @PreAuthorize("@ss.hasPermission('aliexpress:image-bank-info:create')")
    public CommonResult<Boolean> createImageBankInfo(@Valid @RequestBody List<ImageBankInfoSaveReqVO> createReqVO) {
        return success(imageBankInfoService.createImageBankInfo(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新速卖通-图片银行-详情")
//    @PreAuthorize("@ss.hasPermission('aliexpress:image-bank-info:update')")
    public CommonResult<Boolean> updateImageBankInfo(@Valid @RequestBody ImageBankInfoSaveReqVO updateReqVO) {
        imageBankInfoService.updateImageBankInfo(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除速卖通-图片银行-详情")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('aliexpress:image-bank-info:delete')")
    public CommonResult<Boolean> deleteImageBankInfo(@RequestParam("id") Long id) {
        imageBankInfoService.deleteImageBankInfo(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得速卖通-图片银行-详情")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('aliexpress:image-bank-info:query')")
    public CommonResult<ImageBankInfoRespVO> getImageBankInfo(@RequestParam("id") Long id) {
        ImageBankInfoDO imageBankInfo = imageBankInfoService.getImageBankInfo(id);
        return success(BeanUtils.toBean(imageBankInfo, ImageBankInfoRespVO.class));
    }

    @PostMapping("/page")
    @Operation(summary = "获得速卖通-图片银行-详情分页")
//    @PreAuthorize("@ss.hasPermission('aliexpress:image-bank-info:query')")
    public CommonResult<PageResult<ImageBankInfoRespVO>> getImageBankInfoPage(@Valid @RequestBody ImageBankInfoPageReqVO pageReqVO) {
        PageResult<ImageBankInfoDO> pageResult = imageBankInfoService.getImageBankInfoPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ImageBankInfoRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出速卖通-图片银行-详情 Excel")
//    @PreAuthorize("@ss.hasPermission('aliexpress:image-bank-info:export')")
    @OperateLog(type = EXPORT)
    public void exportImageBankInfoExcel(@Valid ImageBankInfoPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ImageBankInfoDO> list = imageBankInfoService.getImageBankInfoPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "速卖通-图片银行-详情.xls", "数据", ImageBankInfoRespVO.class,
                        BeanUtils.toBean(list, ImageBankInfoRespVO.class));
    }

    @PostMapping("/deleteBatch")
    @Operation(summary = "批量删除速卖通-图片银行-图片")
    @Parameter(name = "ids", description = "ids", required = true)
//    @PreAuthorize("@ss.hasPermission('aliexpress:image-bank-info:delete')")
    public CommonResult<Boolean> deleteBatch(@RequestBody List<String> ids) {
        imageBankInfoService.deleteBatch(ids);
        return success(true);
    }

}