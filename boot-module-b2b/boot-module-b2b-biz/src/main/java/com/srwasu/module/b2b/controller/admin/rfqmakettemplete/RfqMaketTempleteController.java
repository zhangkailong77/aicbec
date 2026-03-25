package com.srwasu.module.b2b.controller.admin.rfqmakettemplete;

import com.srwasu.framework.security.core.LoginUser;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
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

import com.srwasu.module.b2b.controller.admin.rfqmakettemplete.vo.*;
import com.srwasu.module.b2b.dal.dataobject.rfqmakettemplete.RfqMaketTempleteDO;
import com.srwasu.module.b2b.service.rfqmakettemplete.RfqMaketTempleteService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - b2b-rfq市场模板")
@RestController
@RequestMapping("/b2b/rfq-maket-templete")
@Validated
public class RfqMaketTempleteController {

    @Resource
    private RfqMaketTempleteService rfqMaketTempleteService;

    @PostMapping("/create")
    @Operation(summary = "创建b2b-rfq市场模板")
    @PermitAll
    public CommonResult<Long> createRfqMaketTemplete(@Valid @RequestBody RfqMaketTempleteSaveReqVO createReqVO) {
        return success(rfqMaketTempleteService.createRfqMaketTemplete(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新b2b-rfq市场模板")
    @PermitAll
    public CommonResult<Boolean> updateRfqMaketTemplete(@Valid @RequestBody RfqMaketTempleteSaveReqVO updateReqVO) {
        rfqMaketTempleteService.updateRfqMaketTemplete(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除b2b-rfq市场模板")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteRfqMaketTemplete(@RequestParam("id") Long id) {
        rfqMaketTempleteService.deleteRfqMaketTemplete(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得b2b-rfq市场模板")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<RfqMaketTempleteRespVO> getRfqMaketTemplete(@RequestParam("id") Long id) {
        RfqMaketTempleteDO rfqMaketTemplete = rfqMaketTempleteService.getRfqMaketTemplete(id);
        return success(BeanUtils.toBean(rfqMaketTemplete, RfqMaketTempleteRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得b2b-rfq市场模板分页")
    @PermitAll
    public CommonResult<PageResult<RfqMaketTempleteRespVO>> getRfqMaketTempletePage(@Valid RfqMaketTempletePageReqVO pageReqVO) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        pageReqVO.setCreateUser(loginUser.getId());
        PageResult<RfqMaketTempleteDO> pageResult = rfqMaketTempleteService.getRfqMaketTempletePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, RfqMaketTempleteRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出b2b-rfq市场模板 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportRfqMaketTempleteExcel(@Valid RfqMaketTempletePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<RfqMaketTempleteDO> list = rfqMaketTempleteService.getRfqMaketTempletePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "b2b-rfq市场模板.xls", "数据", RfqMaketTempleteRespVO.class,
                        BeanUtils.toBean(list, RfqMaketTempleteRespVO.class));
    }

}