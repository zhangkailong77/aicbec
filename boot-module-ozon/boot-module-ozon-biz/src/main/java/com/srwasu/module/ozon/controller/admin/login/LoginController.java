package com.srwasu.module.ozon.controller.admin.login;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.RandomUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.module.ozon.controller.admin.login.dto.LoginDTO;
import com.srwasu.module.ozon.controller.admin.login.dto.UpdateStoreDTO;
import com.srwasu.module.ozon.controller.admin.login.vo.AddCompanyInfoVO;
import com.srwasu.module.ozon.dal.dataobject.login.OzonLoginDO;
import com.srwasu.module.ozon.service.login.ILoginService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.security.PermitAll;
import javax.validation.Valid;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.ozon.enums.ErrorCodeConstants.NOT_LOGIN_PHONE_ERROR;
import static com.srwasu.module.ozon.enums.ErrorCodeConstants.NOT_NULL_SYSTEM_ERROR;
/**
 * <p>
 * ozon登录表 前端控制器
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@RestController("OzonLoginController")
@RequestMapping("/ozon/login")
@Tag(name = "ozon -用户接口")
@Validated
public class LoginController {

    @Autowired
    private ILoginService loginService;

    @PutMapping("/addCompanyInfo")
    @Operation(summary = "添加公司信息")
    @PermitAll
    public CommonResult<OzonLoginDO> addCompanyInfo(@Valid @RequestBody AddCompanyInfoVO addCompanyInfoVO){
        return CommonResult.success(loginService.addCompanyInfo(addCompanyInfoVO));
    }

    @GetMapping("/phone")
    @Operation(summary = "获取登录验证码(查询手机号是否存在)")
    @PermitAll
    public CommonResult<Integer> getLoginCode(@RequestParam("phone")Long phone,@RequestParam("storeId")Long storeId,@RequestParam("matchId")Long matchId) {
        if (phone==null){
            throw exception(NOT_NULL_SYSTEM_ERROR);
        }
        OzonLoginDO loginDO = loginService.getOne(new LambdaQueryWrapper<OzonLoginDO>().eq(OzonLoginDO::getStoreId,storeId).eq(OzonLoginDO::getMatchId,matchId));
        if (ObjectUtil.isNotNull(loginDO) && !loginDO.getPhone().equals(phone)){
            throw exception(NOT_LOGIN_PHONE_ERROR);
        }
        return CommonResult.success(RandomUtil.randomInt(100000,999999));
    }

    @GetMapping("/getOzonUser")
    @Operation(summary = "获取团队中已经创建的用户信息")
    @PermitAll
    public CommonResult<OzonLoginDO> getOzonUser(@RequestParam("storeId")Long storeId,@RequestParam("matchId")Long matchId){
        OzonLoginDO loginDO = loginService.getOne(new LambdaQueryWrapper<OzonLoginDO>().eq(OzonLoginDO::getStoreId,storeId).eq(OzonLoginDO::getMatchId,matchId));
        return CommonResult.success(loginDO);
    }

    @PostMapping("/login")
    @Operation(summary = "登录")
    @PermitAll
    public CommonResult<OzonLoginDO> login(@Valid @RequestBody LoginDTO loginDTO){
        return CommonResult.success(loginService.OZONLogin(loginDTO));
    }

    @PostMapping("/updateStoreName")
    @Operation(summary = "更新店铺名称")
    @PermitAll
    public CommonResult<Boolean> updateStoreName(@Valid @RequestBody UpdateStoreDTO updateStoreDTO){
        OzonLoginDO loginDO = BeanUtil.copyProperties(updateStoreDTO,OzonLoginDO.class);
        return CommonResult.success(loginService.updateById(loginDO));
    }
}
