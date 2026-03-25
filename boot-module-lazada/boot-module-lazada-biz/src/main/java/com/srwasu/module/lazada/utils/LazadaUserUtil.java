package com.srwasu.module.lazada.utils;

import com.srwasu.framework.security.core.LoginUser;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.lazada.service.login.LazadaLoginService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * TOOD
 *

 * @date 2024/3/27 14:30
 * @desc
 */
@Component
public class LazadaUserUtil {
    @Autowired
    private LazadaLoginService lazadaLoginService;

    public  Long getSid(){
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();

        return lazadaLoginService.getSid(loginUser.getId());
    }

}
