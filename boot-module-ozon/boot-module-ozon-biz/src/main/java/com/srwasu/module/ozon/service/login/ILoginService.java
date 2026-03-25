package com.srwasu.module.ozon.service.login;

import com.baomidou.mybatisplus.extension.service.IService;
import com.srwasu.module.ozon.controller.admin.login.dto.LoginDTO;
import com.srwasu.module.ozon.controller.admin.login.vo.AddCompanyInfoVO;
import com.srwasu.module.ozon.dal.dataobject.login.OzonLoginDO;

/**
 * <p>
 * ozon登录表 服务类
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
public interface ILoginService extends IService<OzonLoginDO> {

    /**
     * 登录/注册
     * @param loginDTO
     * @return
     */
    OzonLoginDO OZONLogin(LoginDTO loginDTO);

    /**
     * 添加公司信息
     * @param addCompanyInfoVO
     * @return
     */
    OzonLoginDO addCompanyInfo(AddCompanyInfoVO addCompanyInfoVO);
}
