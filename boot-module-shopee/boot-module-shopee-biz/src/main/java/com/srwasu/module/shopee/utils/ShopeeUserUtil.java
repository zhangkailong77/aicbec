package com.srwasu.module.shopee.utils;

import com.srwasu.framework.security.core.LoginUser;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.shopee.dal.dataobject.login.LoginDO;
import com.srwasu.module.shopee.dal.mysql.login.LoginMapper;
import com.srwasu.module.shopee.service.login.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * TOOD
 *

 * @date 2024/3/27 14:30
 * @desc
 */
@Component
public class ShopeeUserUtil {
    @Autowired
    private LoginService loginService;

    public  Long getSid(){
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();

        return loginService.getSid(loginUser.getId());
    }

}
