package com.srwasu.module.shopee.service.login;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;

import com.srwasu.framework.security.core.LoginUser;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.shopee.utils.ShopeeUserUtil;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import com.srwasu.module.shopee.controller.admin.login.vo.*;
import com.srwasu.module.shopee.dal.dataobject.login.LoginDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.shopee.dal.mysql.login.LoginMapper;

import java.util.List;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.system.enums.ErrorCodeConstants.AUTH_LOGIN_CAPTCHA_CODE_ERROR;
import static com.srwasu.module.system.enums.ErrorCodeConstants.USER_USERNAME_EXISTS;


/**
 * 卖家中心登录 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class LoginServiceImpl implements LoginService {

    @Autowired
    private LoginMapper loginMapper;


    @Override
    public Long createLogin(LoginSaveReqVO createReqVO) {
        // 插入
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        //根据当前id查询是否有正在竞赛的信息
        Integer scheduleId = loginMapper.selectSellInfo(loginUser.getId());
        Long teamId = loginMapper.selectTeamId(loginUser.getId());
        if (!ObjectUtils.isEmpty(teamId)){
            createReqVO.setTeamId(teamId);
        }
        if (!ObjectUtils.isEmpty(scheduleId)){

            // 检查数据库中是否已经存在相同的 teamId 和 scheduleId
            boolean exists = loginMapper.existsByUidAndScheduleId(teamId, scheduleId);

            // 如果存在相同的记录，则返回空
            if (exists) {
                throw exception(USER_USERNAME_EXISTS);

            }
            createReqVO.setScheduleId(scheduleId);
        }else {
            createReqVO.setScheduleId(0);
        }

        createReqVO.setUid(loginUser.getId());
        LoginDO login = BeanUtils.toBean(createReqVO, LoginDO.class);
        loginMapper.insert(login);
        // 返回
        return login.getId();
    }

    @Override
    public void updateLogin(LoginSaveReqVO updateReqVO) {
        // 校验存在
        validateLoginExists(updateReqVO.getId());
        // 更新
        LoginDO updateObj = BeanUtils.toBean(updateReqVO, LoginDO.class);
        loginMapper.updateById(updateObj);
    }

    @Override
    public void deleteLogin(Long id) {
        // 校验存在
        validateLoginExists(id);
        // 删除
        loginMapper.deleteById(id);
    }

    private void validateLoginExists(Long id) {
        if (loginMapper.selectById(id) == null) {
        //    throw exception(LOGIN_NOT_EXISTS);
        }
    }

    @Override
    public LoginDO getLogin(Long id) {
        //根据当前id查询是否有正在竞赛的信息
        Integer scheduleId = loginMapper.selectSellInfo(id);
        Long teamId = loginMapper.selectTeamId(id);
        if (ObjectUtils.isEmpty(teamId)){
            return loginMapper.selectOne(new QueryWrapper<LoginDO>().eq("uid",id).orderByDesc("create_time").eq("schedule_id",0).last(" limit 1"));
        }
        if (!ObjectUtils.isEmpty(scheduleId)){
            List<LoginDO> loginDOS = loginMapper.selectList(new QueryWrapper<LoginDO>().eq("team_id", teamId).eq("schedule_id", scheduleId).orderByDesc("create_time").last(" limit 1"));
            if (!ObjectUtils.isEmpty(loginDOS)){
                return  loginDOS.get(0);
            }
        }
        else{
            return loginMapper.selectOne(new QueryWrapper<LoginDO>().eq("team_id",teamId).orderByDesc("create_time").eq("schedule_id",0).last(" limit 1"));
        }
        return null;
    }

    @Override
    public PageResult<LoginDO> getLoginPage(LoginPageReqVO pageReqVO) {
        return loginMapper.selectPage(pageReqVO);
    }

    @Override
    public Long getSid(Long id) {
//        if (id == 1) {
//            List<LoginDO> loginDOS = loginMapper.selectList(new QueryWrapper<LoginDO>().eq("uid", id).orderByDesc("create_time").eq("schedule_id", 0));
//            if(!ObjectUtils.isEmpty(loginDOS)){
//                return loginDOS.get(0).getId();
//            }else {
//                loginDOS = loginMapper.selectList(new QueryWrapper<LoginDO>().eq("uid", id).orderByDesc("create_time"));
//                if (!ObjectUtils.isEmpty(loginDOS)){
//                    return loginDOS.get(0).getId();
//                }
//            }
//            return  null;
//        }

        Integer scheduleId = loginMapper.selectSellInfo(id);
        Long teamId = loginMapper.selectTeamId(id);
        if (ObjectUtils.isEmpty(teamId)){
            List<LoginDO> loginDOS = loginMapper.selectList(new QueryWrapper<LoginDO>().eq("uid", id).orderByDesc("create_time").eq("schedule_id", 0));
            if(!ObjectUtils.isEmpty(loginDOS)){
                return loginDOS.get(0).getId();
            }else {
                loginDOS = loginMapper.selectList(new QueryWrapper<LoginDO>().eq("uid", id).orderByDesc("create_time"));
                if (!ObjectUtils.isEmpty(loginDOS)){
                    return loginDOS.get(0).getId();
                }
            }
            return  null;
        }
        if (!ObjectUtils.isEmpty(scheduleId)){
            LoginDO loginDO = loginMapper.selectOne(new QueryWrapper<LoginDO>().eq("team_id", teamId).eq("schedule_id", scheduleId));
            if (!ObjectUtils.isEmpty(loginDO)){
                return loginDO.getId();
            }else{
                return null;
            }

        }else{
            List<LoginDO> loginDOS = loginMapper.selectList(new QueryWrapper<LoginDO>().eq("team_id", teamId).orderByDesc("create_time").eq("schedule_id", 0));
            if(!ObjectUtils.isEmpty(loginDOS)){
                return loginDOS.get(0).getId();
            }else {
                loginDOS = loginMapper.selectList(new QueryWrapper<LoginDO>().eq("team_id", teamId).orderByDesc("create_time"));
                if (!ObjectUtils.isEmpty(loginDOS)){
                    return loginDOS.get(0).getId();
                }
            }
            return  null;
        }
    }

}