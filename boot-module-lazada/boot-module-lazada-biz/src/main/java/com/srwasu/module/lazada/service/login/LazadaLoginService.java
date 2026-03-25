package com.srwasu.module.lazada.service.login;

import javax.validation.Valid;
import com.srwasu.module.lazada.controller.admin.login.vo.*;
import com.srwasu.module.lazada.dal.dataobject.login.LazadaLoginDO;
import com.srwasu.framework.common.pojo.PageResult;

/**
 * lazada卖家中心登录 Service 接口
 *
 * @author 管理员账号
 */
public interface LazadaLoginService {

    /**
     * 创建lazada卖家中心登录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createLogin(@Valid LoginSaveReqVO createReqVO);

    /**
     * 更新lazada卖家中心登录
     *
     * @param updateReqVO 更新信息
     */
    void updateLogin(@Valid LoginSaveReqVO updateReqVO);

    /**
     * 删除lazada卖家中心登录
     *
     * @param id 编号
     */
    void deleteLogin(Long id);

    /**
     * 获得lazada卖家中心登录
     *
     * @param id 编号
     * @return lazada卖家中心登录
     */
    LazadaLoginDO getLogin(Long id);

    /**
     * 获得lazada卖家中心登录分页
     *
     * @param pageReqVO 分页查询
     * @return lazada卖家中心登录分页
     */
    PageResult<LazadaLoginDO> getLoginPage(LoginPageReqVO pageReqVO);

    Long getSid(Long id);
}