package com.srwasu.module.shopee.service.login;

import javax.validation.Valid;
import com.srwasu.module.shopee.controller.admin.login.vo.*;
import com.srwasu.module.shopee.dal.dataobject.login.LoginDO;
import com.srwasu.framework.common.pojo.PageResult;

/**
 * 卖家中心登录 Service 接口
 *
 * @author 管理员账号
 */
public interface LoginService {

    /**
     * 创建卖家中心登录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createLogin(@Valid LoginSaveReqVO createReqVO);

    /**
     * 更新卖家中心登录
     *
     * @param updateReqVO 更新信息
     */
    void updateLogin(@Valid LoginSaveReqVO updateReqVO);

    /**
     * 删除卖家中心登录
     *
     * @param id 编号
     */
    void deleteLogin(Long id);

    /**
     * 获得卖家中心登录
     *
     * @param id 编号
     * @return 卖家中心登录
     */
    LoginDO getLogin(Long id);

    /**
     * 获得卖家中心登录分页
     *
     * @param pageReqVO 分页查询
     * @return 卖家中心登录分页
     */
    PageResult<LoginDO> getLoginPage(LoginPageReqVO pageReqVO);

    Long getSid(Long id);
}