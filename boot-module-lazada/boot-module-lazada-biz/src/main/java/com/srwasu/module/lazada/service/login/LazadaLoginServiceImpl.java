package com.srwasu.module.lazada.service.login;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.srwasu.framework.security.core.LoginUser;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.lazada.dal.mysql.login.LazadaLoginMapper;

import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import org.springframework.validation.annotation.Validated;

import java.util.*;
import com.srwasu.module.lazada.controller.admin.login.vo.*;
import com.srwasu.module.lazada.dal.dataobject.login.LazadaLoginDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;


import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
 

/**
 * lazada卖家中心登录 Service 实现类
 *
 * @author 管理员账号
 */
@Service("LAZADALOGINSERVICE")
@Validated
public class LazadaLoginServiceImpl implements LazadaLoginService {

    @Autowired
    private LazadaLoginMapper loginUserMapper;


    

    @Override
    public Long createLogin(LoginSaveReqVO createReqVO) {
        // 插入
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        Integer scheduleId = loginUserMapper.selectSellInfo(loginUser.getId());
        if (!ObjectUtils.isEmpty(scheduleId)){
            createReqVO.setScheduleId(scheduleId);
        }else {
            createReqVO.setScheduleId(0);
        }
        createReqVO.setUid(loginUser.getId());
        LazadaLoginDO login = BeanUtils.toBean(createReqVO, LazadaLoginDO.class);

        loginUserMapper.insert(login);
        // 返回
        return login.getId();
    }

    @Override
    public void updateLogin(LoginSaveReqVO updateReqVO) {
        // 校验存在
        validateLoginExists(updateReqVO.getId());
        // 更新
        LazadaLoginDO updateObj = BeanUtils.toBean(updateReqVO, LazadaLoginDO.class);
        loginUserMapper.updateById(updateObj);
    }

    @Override
    public void deleteLogin(Long id) {
        // 校验存在
        validateLoginExists(id);
        // 删除
        loginUserMapper.deleteById(id);
    }

    private void validateLoginExists(Long id) {
//        if (loginUserMapper.selectById(id) == null) {
//            throw exception(LOGIN_NOT_EXISTS);
//        }
    }

    @Override
    public LazadaLoginDO getLogin(Long id) {
        //根据当前id查询是否有正在竞赛的信息
        Integer scheduleId = loginUserMapper.selectSellInfo(id);
        if (!ObjectUtils.isEmpty(scheduleId)){
            List<LazadaLoginDO> lazadaLoginDOS = loginUserMapper.selectList(new QueryWrapper<LazadaLoginDO>().eq("uid", id).eq("schedule_id", scheduleId).orderByDesc("create_time").last(" limit 1"));
            if (!ObjectUtils.isEmpty(lazadaLoginDOS)){
                return  lazadaLoginDOS.get(0);
            }
        }
        else{
            return loginUserMapper.selectOne(new QueryWrapper<LazadaLoginDO>().eq("uid",id).orderByDesc("create_time").eq("schedule_id",0).last(" limit 1"));
        }
        return null;

    }

    @Override
    public PageResult<LazadaLoginDO> getLoginPage(LoginPageReqVO pageReqVO) {
        return loginUserMapper.selectPage(pageReqVO);
    }

    @Override
    public Long getSid(Long id) {
        Integer scheduleId = loginUserMapper.selectSellInfo(id);
        if (!ObjectUtils.isEmpty(scheduleId)){
            LazadaLoginDO lazadaLoginDO = loginUserMapper.selectOne(new QueryWrapper<LazadaLoginDO>().eq("uid", id).eq("schedule_id", scheduleId));
            if (!ObjectUtils.isEmpty(lazadaLoginDO)){
                return lazadaLoginDO.getId();
            }else{
                return null;
            }

        }
        else{
            List<LazadaLoginDO> lazadaLoginDOS = loginUserMapper.selectList(new QueryWrapper<LazadaLoginDO>().eq("uid", id).orderByDesc("create_time").eq("schedule_id", 0));
            if(!ObjectUtils.isEmpty(lazadaLoginDOS)){
                return lazadaLoginDOS.get(0).getId();
            }else {
                lazadaLoginDOS = loginUserMapper.selectList(new QueryWrapper<LazadaLoginDO>().eq("uid", id).orderByDesc("create_time"));
                if (!ObjectUtils.isEmpty(lazadaLoginDOS)){
                    return lazadaLoginDOS.get(0).getId();
                }
            }
            return  null;
        }
    }


}