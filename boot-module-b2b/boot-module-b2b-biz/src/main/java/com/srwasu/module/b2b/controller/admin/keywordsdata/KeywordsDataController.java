package com.srwasu.module.b2b.controller.admin.keywordsdata;

import org.springframework.web.bind.annotation.*;

import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;



import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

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

import com.srwasu.module.b2b.controller.admin.keywordsdata.vo.*;
import com.srwasu.module.b2b.dal.dataobject.keywordsdata.KeywordsDataDO;
import com.srwasu.module.b2b.service.keywordsdata.KeywordsDataService;

@Tag(name = "管理后台 - b2b-外贸直通车关键字数据")
@RestController
@RequestMapping("/b2b/keywords-data")
@Validated
public class KeywordsDataController {

    @Resource
    private KeywordsDataService keywordsDataService;

    @PostMapping("/create")
    @Operation(summary = "创建b2b-外贸直通车关键字数据")
    @PermitAll
    public CommonResult<Long> createKeywordsData(@Valid @RequestBody KeywordsDataSaveReqVO createReqVO) {
        return success(keywordsDataService.createKeywordsData(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新b2b-外贸直通车关键字数据")
    @PermitAll
    public CommonResult<Boolean> updateKeywordsData(@Valid @RequestBody KeywordsDataSaveReqVO updateReqVO) {
        keywordsDataService.updateKeywordsData(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除b2b-外贸直通车关键字数据")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteKeywordsData(@RequestParam("id") Long id) {
        keywordsDataService.deleteKeywordsData(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得b2b-外贸直通车关键字数据")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<KeywordsDataRespVO> getKeywordsData(@RequestParam("id") Long id) {
        KeywordsDataDO keywordsData = keywordsDataService.getKeywordsData(id);
        return success(BeanUtils.toBean(keywordsData, KeywordsDataRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得b2b-外贸直通车关键字数据分页")
    @PermitAll
    public CommonResult<PageResult<KeywordsDataRespVO>> getKeywordsDataPage(@Valid KeywordsDataPageReqVO pageReqVO) {
        PageResult<KeywordsDataDO> pageResult = keywordsDataService.getKeywordsDataPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, KeywordsDataRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出b2b-外贸直通车关键字数据 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportKeywordsDataExcel(@Valid KeywordsDataPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<KeywordsDataDO> list = keywordsDataService.getKeywordsDataPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "b2b-外贸直通车关键字数据.xls", "数据", KeywordsDataRespVO.class,
                        BeanUtils.toBean(list, KeywordsDataRespVO.class));
    }

}