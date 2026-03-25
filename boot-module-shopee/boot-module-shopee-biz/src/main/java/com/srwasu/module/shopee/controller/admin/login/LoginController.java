package com.srwasu.module.shopee.controller.admin.login;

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

import com.srwasu.module.shopee.controller.admin.login.vo.*;
import com.srwasu.module.shopee.dal.dataobject.login.LoginDO;
import com.srwasu.module.shopee.service.login.LoginService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 卖家中心登录")
@RestController
@RequestMapping("/shopee/login")
@Validated
public class LoginController {

    @Resource
    private LoginService loginService;

    @PostMapping("/create")
    @Operation(summary = "创建卖家中心登录")
    @PermitAll
    public CommonResult<Long> createLogin(@Valid @RequestBody LoginSaveReqVO createReqVO) {
        return success(loginService.createLogin(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新卖家中心登录")
    @PermitAll
    public CommonResult<Boolean> updateLogin(@Valid @RequestBody LoginSaveReqVO updateReqVO) {
        loginService.updateLogin(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除卖家中心登录")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteLogin(@RequestParam("id") Long id) {
        loginService.deleteLogin(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得卖家中心uid绑定的sid相关信息 如果有正在竞赛的sid返回数据没有返回空判定为竞赛练习")

    @PermitAll
    public CommonResult<LoginRespVO> getLogin() {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        LoginDO login = loginService.getLogin(loginUser.getId());
        return success(BeanUtils.toBean(login, LoginRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得卖家中心登录分页")
    @PermitAll
    public CommonResult<PageResult<LoginRespVO>> getLoginPage(@Valid LoginPageReqVO pageReqVO) {
        PageResult<LoginDO> pageResult = loginService.getLoginPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, LoginRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出卖家中心登录 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportLoginExcel(@Valid LoginPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<LoginDO> list = loginService.getLoginPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "卖家中心登录.xls", "数据", LoginRespVO.class,
                        BeanUtils.toBean(list, LoginRespVO.class));
    }

}