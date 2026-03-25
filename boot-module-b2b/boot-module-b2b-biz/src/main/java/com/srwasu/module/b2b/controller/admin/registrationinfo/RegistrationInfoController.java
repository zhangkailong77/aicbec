package com.srwasu.module.b2b.controller.admin.registrationinfo;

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

import com.srwasu.module.b2b.controller.admin.registrationinfo.vo.*;
import com.srwasu.module.b2b.dal.dataobject.registrationinfo.RegistrationInfoDO;
import com.srwasu.module.b2b.service.registrationinfo.RegistrationInfoService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - b2b-AV认证")
@RestController
@RequestMapping("/b2b/registration-info")
@Validated
public class RegistrationInfoController {

    @Resource
    private RegistrationInfoService registrationInfoService;

    @PostMapping("/create")
    @Operation(summary = "创建b2b-AV认证")
    @PermitAll
    public CommonResult<Integer> createRegistrationInfo(@Valid @RequestBody RegistrationInfoSaveReqVO createReqVO) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        createReqVO.setCreator(loginUser.getId().intValue());
        return success(registrationInfoService.createRegistrationInfo(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新b2b-AV认证")
    @PermitAll
    public CommonResult<Boolean> updateRegistrationInfo(@Valid @RequestBody RegistrationInfoSaveReqVO updateReqVO) {
        registrationInfoService.updateRegistrationInfo(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除b2b-AV认证")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteRegistrationInfo(@RequestParam("id") Integer id) {
        registrationInfoService.deleteRegistrationInfo(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得b2b-AV认证")
    @PermitAll
    public CommonResult<RegistrationInfoRespVO> getRegistrationInfo() {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        RegistrationInfoDO registrationInfo = registrationInfoService.getRegistrationInfo(loginUser.getId().intValue());
        return success(BeanUtils.toBean(registrationInfo, RegistrationInfoRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得b2b-AV认证分页")
    @PermitAll
    public CommonResult<PageResult<RegistrationInfoRespVO>> getRegistrationInfoPage(@Valid RegistrationInfoPageReqVO pageReqVO) {
        PageResult<RegistrationInfoDO> pageResult = registrationInfoService.getRegistrationInfoPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, RegistrationInfoRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出b2b-AV认证 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportRegistrationInfoExcel(@Valid RegistrationInfoPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<RegistrationInfoDO> list = registrationInfoService.getRegistrationInfoPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "b2b-AV认证.xls", "数据", RegistrationInfoRespVO.class,
                        BeanUtils.toBean(list, RegistrationInfoRespVO.class));
    }

}