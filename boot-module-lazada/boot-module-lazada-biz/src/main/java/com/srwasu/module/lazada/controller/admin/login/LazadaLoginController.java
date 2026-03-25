package com.srwasu.module.lazada.controller.admin.login;

import com.srwasu.framework.security.core.LoginUser;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import org.springframework.web.bind.annotation.*;

import org.springframework.validation.annotation.Validated;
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

import com.srwasu.module.lazada.controller.admin.login.vo.*;
import com.srwasu.module.lazada.dal.dataobject.login.LazadaLoginDO;
import com.srwasu.module.lazada.service.login.LazadaLoginService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - lazada卖家中心登录")
@RestController
@RequestMapping("/lazada/login")
@Validated
public class LazadaLoginController {

    @Resource
    private LazadaLoginService lazadaLoginService;

    @PostMapping("/create")
    @Operation(summary = "创建lazada卖家中心登录")
    @PermitAll
    public CommonResult<Long> createLogin(@Valid @RequestBody LoginSaveReqVO createReqVO) {
        return success(lazadaLoginService.createLogin(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新lazada卖家中心登录")
    @PermitAll
    public CommonResult<Boolean> updateLogin(@Valid @RequestBody LoginSaveReqVO updateReqVO) {
        lazadaLoginService.updateLogin(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除lazada卖家中心登录")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteLogin(@RequestParam("id") Long id) {
        lazadaLoginService.deleteLogin(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得lazada卖家中心登录")

    @PermitAll
    public CommonResult<LoginRespVO> getLogin() {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        LazadaLoginDO login = lazadaLoginService.getLogin(loginUser.getId());
        return success(BeanUtils.toBean(login, LoginRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得lazada卖家中心登录分页")
    @PermitAll
    public CommonResult<PageResult<LoginRespVO>> getLoginPage(@Valid LoginPageReqVO pageReqVO) {
        PageResult<LazadaLoginDO> pageResult = lazadaLoginService.getLoginPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, LoginRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出lazada卖家中心登录 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportLoginExcel(@Valid LoginPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<LazadaLoginDO> list = lazadaLoginService.getLoginPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "lazada卖家中心登录.xls", "数据", LoginRespVO.class,
                        BeanUtils.toBean(list, LoginRespVO.class));
    }

}