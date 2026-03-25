package com.srwasu.module.ozon.service.login;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.RandomUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.srwasu.module.ozon.controller.admin.login.dto.LoginDTO;
import com.srwasu.module.ozon.controller.admin.login.vo.AddCompanyInfoVO;
import com.srwasu.module.ozon.dal.dataobject.login.OzonLoginDO;
import com.srwasu.module.ozon.dal.mysql.login.OzonLoginMapper;
import com.srwasu.module.ozon.utils.SystemConstans;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.ozon.enums.ErrorCodeConstants.NOT_ADD_COMPANY_ERROR;

/**
 * <p>
 * ozon登录表 服务实现类
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@Service("OzonLoginService")
public class LoginServiceImpl extends ServiceImpl<OzonLoginMapper, OzonLoginDO> implements ILoginService {

    @Autowired
    private OzonLoginMapper ozonLoginMapper;

    @Override
    public OzonLoginDO OZONLogin(LoginDTO loginDTO) {
        List<OzonLoginDO> loginDOS = ozonLoginMapper.selectList(new LambdaQueryWrapper<OzonLoginDO>().eq(OzonLoginDO::getStoreId, loginDTO.getStoreId()).eq(OzonLoginDO::getMatchId, loginDTO.getMatchId()));
        OzonLoginDO loginDO = null;
        if (CollectionUtil.isEmpty(loginDOS)) {
            OzonLoginDO register = BeanUtil.copyProperties(loginDTO, OzonLoginDO.class);
            register.setStatus(SystemConstans.OZON_NOMAL);
            register.setUpdateTime(new Date());
            register.setOzonId(RandomUtil.randomInt(1000000,99999999));
            register.setSellId(RandomUtil.randomInt(100000000,999999999));
            ozonLoginMapper.insert(register);
            loginDO = register;
        } else {
            loginDO = ozonLoginMapper.selectOne(new LambdaQueryWrapper<OzonLoginDO>().eq(OzonLoginDO::getStoreId, loginDTO.getStoreId()).eq(OzonLoginDO::getMatchId, loginDTO.getMatchId()));
        }
        return loginDO;
    }

    @Override
    public OzonLoginDO addCompanyInfo(AddCompanyInfoVO addCompanyInfoVO) {
        OzonLoginDO loginDO = ozonLoginMapper.selectById(addCompanyInfoVO.getUserId());
        if (loginDO.getIsAdd().equals(SystemConstans.OZON_PERMANENT)) {
            throw exception(NOT_ADD_COMPANY_ERROR);
        }
        loginDO.setAddress(addCompanyInfoVO.getAddress());
        loginDO.setPayTaxesCode(addCompanyInfoVO.getPayTaxesCode());
        loginDO.setIsAdd(SystemConstans.OZON_PERMANENT);
        loginDO.setUpdateTime(new Date());
        loginDO.setStatus(SystemConstans.OZON_NOMAL);
        loginDO.setSocialPhone(addCompanyInfoVO.getSocialPhone());
        loginDO.setCertificateUrl(addCompanyInfoVO.getCertificateUrl());
        loginDO.setEWallet(addCompanyInfoVO.getEWallet());
        ozonLoginMapper.updateById(loginDO);
        return loginDO;
    }
}
