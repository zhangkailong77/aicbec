package com.srwasu.module.b2b.controller.admin.dictinfo;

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

import com.srwasu.module.b2b.controller.admin.dictinfo.vo.*;
import com.srwasu.module.b2b.dal.dataobject.dictinfo.DictInfoDO;
import com.srwasu.module.b2b.service.dictinfo.DictInfoService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - b2b -字典值")
@RestController
@RequestMapping("/b2b/dict-info")
@Validated
public class DictInfoController {

    @Resource
    private DictInfoService dictInfoService;

    @PostMapping("/create")
    @Operation(summary = "创建b2b -字典值")
    @PermitAll
    public CommonResult<Integer> createDictInfo(@Valid @RequestBody DictInfoSaveReqVO createReqVO) {
        return success(dictInfoService.createDictInfo(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新b2b -字典值")
    @PermitAll
    public CommonResult<Boolean> updateDictInfo(@Valid @RequestBody DictInfoSaveReqVO updateReqVO) {
        dictInfoService.updateDictInfo(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除b2b -字典值")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteDictInfo(@RequestParam("id") Integer id) {
        dictInfoService.deleteDictInfo(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得b2b -字典值")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<DictInfoRespVO> getDictInfo(@RequestParam("id") Integer id) {
        DictInfoDO dictInfo = dictInfoService.getDictInfo(id);
        return success(BeanUtils.toBean(dictInfo, DictInfoRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得b2b -字典值分页")
    @PermitAll
    public CommonResult<PageResult<DictInfoRespVO>> getDictInfoPage(@Valid DictInfoPageReqVO pageReqVO) {
        PageResult<DictInfoDO> pageResult = dictInfoService.getDictInfoPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, DictInfoRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出b2b -字典值 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportDictInfoExcel(@Valid DictInfoPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<DictInfoDO> list = dictInfoService.getDictInfoPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "b2b -字典值.xls", "数据", DictInfoRespVO.class,
                        BeanUtils.toBean(list, DictInfoRespVO.class));
    }

}