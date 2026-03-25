package com.srwasu.module.b2b.service.registrationinfo;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.srwasu.module.system.dal.dataobject.permission.RoleDO;
import com.srwasu.module.system.dal.dataobject.permission.UserRoleDO;
import com.srwasu.module.system.dal.mysql.permission.RoleMapper;
import com.srwasu.module.system.dal.mysql.permission.UserRoleMapper;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.stream.Collectors;

import com.srwasu.module.b2b.controller.admin.registrationinfo.vo.*;
import com.srwasu.module.b2b.dal.dataobject.registrationinfo.RegistrationInfoDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.b2b.dal.mysql.registrationinfo.RegistrationInfoMapper;

import javax.annotation.Resource;
import javax.management.Query;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.b2b.enums.ErrorCodeConstants.*;

/**
 * b2b-AV认证 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class RegistrationInfoServiceImpl implements RegistrationInfoService {

    @Resource
    private RegistrationInfoMapper registrationInfoMapper;

    @Resource
    private UserRoleMapper userRoleMapper;

    @Resource
    private RoleMapper roleMapper;

    @Override
    public Integer createRegistrationInfo(RegistrationInfoSaveReqVO createReqVO) {
        // 插入
        RegistrationInfoDO registrationInfo = BeanUtils.toBean(createReqVO, RegistrationInfoDO.class);
        registrationInfoMapper.insert(registrationInfo);
        // 返回
        return registrationInfo.getId();
    }

    @Override
    public void updateRegistrationInfo(RegistrationInfoSaveReqVO updateReqVO) {
        // 校验存在
        validateRegistrationInfoExists(updateReqVO.getId());
        // 更新
        RegistrationInfoDO updateObj = BeanUtils.toBean(updateReqVO, RegistrationInfoDO.class);
        registrationInfoMapper.updateById(updateObj);
    }

    @Override
    public void deleteRegistrationInfo(Integer id) {
        // 校验存在
        validateRegistrationInfoExists(id);
        // 删除
        registrationInfoMapper.deleteById(id);
    }

    private void validateRegistrationInfoExists(Integer id) {
        if (registrationInfoMapper.selectById(id) == null) {
//            throw exception(REGISTRATION_INFO_NOT_EXISTS);
        }
    }

    @Override
    public RegistrationInfoDO getRegistrationInfo(Integer userId) {



        return registrationInfoMapper.selectOne("creator",userId);
    }

    @Override
    public PageResult<RegistrationInfoDO> getRegistrationInfoPage(RegistrationInfoPageReqVO pageReqVO) {
        return registrationInfoMapper.selectPage(pageReqVO);
    }

}