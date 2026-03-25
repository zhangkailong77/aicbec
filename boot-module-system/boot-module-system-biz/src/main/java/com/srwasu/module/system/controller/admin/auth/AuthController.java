package com.srwasu.module.system.controller.admin.auth;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.srwasu.framework.common.enums.CommonStatusEnum;
import com.srwasu.framework.common.enums.UserTypeEnum;
import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.framework.security.config.SecurityProperties;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.system.controller.admin.auth.vo.*;
import com.srwasu.module.system.convert.auth.AuthConvert;
import com.srwasu.module.system.dal.dataobject.permission.MenuDO;
import com.srwasu.module.system.dal.dataobject.permission.RoleDO;
import com.srwasu.module.system.dal.dataobject.user.AdminUserDO;
import com.srwasu.module.system.enums.logger.LoginLogTypeEnum;
import com.srwasu.module.system.service.auth.AdminAuthService;
import com.srwasu.module.system.service.permission.MenuService;
import com.srwasu.module.system.service.permission.PermissionService;
import com.srwasu.module.system.service.permission.RoleService;
import com.srwasu.module.system.service.social.SocialClientService;
import com.srwasu.module.system.service.user.AdminUserService;
import com.srwasu.module.system.util.JwtUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import static com.srwasu.framework.common.exception.enums.GlobalErrorCodeConstants.*;
import static com.srwasu.framework.common.pojo.CommonResult.success;
import static com.srwasu.framework.common.util.collection.CollectionUtils.convertSet;
import static com.srwasu.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - 认证")
@RestController
@RequestMapping("/system/auth")
@Validated
@Slf4j
public class AuthController {

    @Resource
    private AdminAuthService authService;
    @Resource
    private AdminUserService userService;
    @Resource
    private RoleService roleService;
    @Resource
    private MenuService menuService;
    @Resource
    private PermissionService permissionService;
    @Resource
    private SocialClientService socialClientService;

    @Resource
    private SecurityProperties securityProperties;

    @PostMapping("/login")
    @PermitAll
    @Operation(summary = "使用账号密码登录")
    @OperateLog(enable = false) // 避免 Post 请求被记录操作日志
    public CommonResult<AuthLoginRespVO> login(@RequestBody @Valid AuthLoginReqVO reqVO) {
        return success(authService.login(reqVO));
    }

    @PostMapping("/logout")
    @PermitAll
    @Operation(summary = "登出系统")
    @OperateLog(enable = false) // 避免 Post 请求被记录操作日志
    public CommonResult<Boolean> logout(HttpServletRequest request) {
        String token = SecurityFrameworkUtils.obtainAuthorization(request,
                securityProperties.getTokenHeader(), securityProperties.getTokenParameter());
        if (StrUtil.isNotBlank(token)) {
            authService.logout(token, LoginLogTypeEnum.LOGOUT_SELF.getType());
        }
        return success(true);
    }

    @PostMapping("/refresh-token")
    @PermitAll
    @Operation(summary = "刷新令牌")
    @Parameter(name = "refreshToken", description = "刷新令牌", required = true)
    @OperateLog(enable = false) // 避免 Post 请求被记录操作日志
    public CommonResult<AuthLoginRespVO> refreshToken(@RequestParam("refreshToken") String refreshToken) {
        return success(authService.refreshToken(refreshToken));
    }

    @GetMapping("/get-permission-info")
    @Operation(summary = "获取登录用户的权限信息")
    public CommonResult<AuthPermissionInfoRespVO> getPermissionInfo() {
        // 1.1 获得用户信息
        AdminUserDO user = userService.getUser(getLoginUserId());
        if (user == null) {
            return null;
        }

        // 1.2 获得角色列表
        Set<Long> roleIds = permissionService.getUserRoleIdListByUserId(getLoginUserId());
        if (CollUtil.isEmpty(roleIds)) {
            return success(AuthConvert.INSTANCE.convert(user, Collections.emptyList(), Collections.emptyList()));
        }
        List<RoleDO> roles = roleService.getRoleList(roleIds);
        roles.removeIf(role -> !CommonStatusEnum.ENABLE.getStatus().equals(role.getStatus())); // 移除禁用的角色

        // 1.3 获得菜单列表
        Set<Long> menuIds = permissionService.getRoleMenuListByRoleId(convertSet(roles, RoleDO::getId));
        List<MenuDO> menuList = menuService.getMenuList(menuIds);
        menuList.removeIf(menu -> !CommonStatusEnum.ENABLE.getStatus().equals(menu.getStatus())); // 移除禁用的菜单

        // 2. 拼接结果返回
        return success(AuthConvert.INSTANCE.convert(user, roles, menuList));
    }

    // ========== 短信登录相关 ==========

    @PostMapping("/sms-login")
    @PermitAll
    @Operation(summary = "使用短信验证码登录")
    @OperateLog(enable = false) // 避免 Post 请求被记录操作日志
    public CommonResult<AuthLoginRespVO> smsLogin(@RequestBody @Valid AuthSmsLoginReqVO reqVO) {
        return success(authService.smsLogin(reqVO));
    }

    @PostMapping("/send-sms-code")
    @PermitAll
    @Operation(summary = "发送手机验证码")
    @OperateLog(enable = false) // 避免 Post 请求被记录操作日志
    public CommonResult<Boolean> sendLoginSmsCode(@RequestBody @Valid AuthSmsSendReqVO reqVO) {
        authService.sendSmsCode(reqVO);
        return success(true);
    }

    // ========== 社交登录相关 ==========

    @GetMapping("/social-auth-redirect")
    @PermitAll
    @Operation(summary = "社交授权的跳转")
    @Parameters({
            @Parameter(name = "type", description = "社交类型", required = true),
            @Parameter(name = "redirectUri", description = "回调路径")
    })
    public CommonResult<String> socialLogin(@RequestParam("type") Integer type,
                                            @RequestParam("redirectUri") String redirectUri) {
        return success(socialClientService.getAuthorizeUrl(
                type, UserTypeEnum.ADMIN.getValue(), redirectUri));
    }

    @PostMapping("/social-login")
    @PermitAll
    @Operation(summary = "社交快捷登录，使用 code 授权码", description = "适合未登录的用户，但是社交账号已绑定用户")
    @OperateLog(enable = false)
    public CommonResult<AuthLoginRespVO> socialQuickLogin(@RequestBody @Valid AuthSocialLoginReqVO reqVO) {
        return success(authService.socialLogin(reqVO));
    }
    @PostMapping("/sso-login")
    @PermitAll
    public CommonResult<?> ssoLogin(@RequestBody SSOLoginRequest request) {
        String token = request.getToken();
        String phone = request.getPhone();

        // 验证token
        try {
            JwtUtil.validateToken(token);
            AdminUserDO userDO=userService.getUserByMobile(phone);
            if (userDO==null){
                return CommonResult.error(NO_USERS);
            }

            return success(authService.ssoLogin(userDO));
        } catch (Exception e) {
            return CommonResult.error(BAD_REQUEST);
        }
    }
    public static class SSOLoginRequest {
        private String token;
        private String phone;

        public String getPhone() {
            return phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }

        public String getToken() {
            return token;
        }

        public void setToken(String token) {
            this.token = token;
        }
    }
    @PostMapping("/getUserInfo")
    @PermitAll
    public CommonResult<List<AuthUserInfoVO>> getUserInfo(@RequestBody SSOLoginRequest request) {
        String token = request.getToken();
        String phone = request.getPhone();

        // 验证token
        try {
            JwtUtil.validateToken(token);
            AdminUserDO userDO=userService.getUserByMobile(phone);
            if (userDO==null){
                return CommonResult.error(NO_USERS);
            }

            return success(userService.getUserInfo(userDO));
        } catch (Exception e) {
            return CommonResult.error(BAD_REQUEST);
        }
    }
}
