package com.srwasu.module.tiktok.service.sellers;

import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.security.core.LoginUser;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.tiktok.controller.admin.sellers.vo.SellersLoginReqVO;
import com.srwasu.module.tiktok.controller.admin.sellers.vo.SellersPageReqVO;
import com.srwasu.module.tiktok.controller.admin.sellers.vo.SellersSaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.sellers.TiktokSellersDO;
import com.srwasu.module.tiktok.dal.mysql.sellers.TiktokSellersMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.tiktok.enums.ErrorCodeConstants.*;

/**
 * tiktok卖家信息 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class TiktokSellersServiceImpl implements TiktokSellersService {

    @Resource
    private TiktokSellersMapper tiktokSellersMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer createSellers(SellersSaveReqVO createReqVO) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        if (loginUser == null){
            throw exception(NOT_LOGIN);
        }
        TiktokSellersDO tiktokSellersOne = tiktokSellersMapper.selectOne(new LambdaQueryWrapperX<TiktokSellersDO>().eq(TiktokSellersDO::getUid,loginUser.getId()));
        if(tiktokSellersOne!=null){
            //uid已经关联过账号了
            if (tiktokSellersOne.getPhone()!=null && !tiktokSellersOne.getPhone().equals("")){
                throw exception(CAN_LOGIN,"手机号为:"+tiktokSellersOne.getPhone());
            }else {
                throw exception(CAN_LOGIN,"邮箱为:"+tiktokSellersOne.getEmail());
            }

        }
        if (createReqVO.getPhone()!=null){
            TiktokSellersDO tiktokSellersDO = tiktokSellersMapper.selectOne(new LambdaQueryWrapperX<TiktokSellersDO>()
                    .eq(TiktokSellersDO::getPhone, createReqVO.getPhone()));
            if (tiktokSellersDO!=null){
                //手机号已存在
                throw exception(PHONE_IS_EXISTS1);
            }
        }else if (createReqVO.getEmail()!=null){
            TiktokSellersDO tiktokSellersDO = tiktokSellersMapper.selectOne(new LambdaQueryWrapperX<TiktokSellersDO>()
                    .eq(TiktokSellersDO::getEmail, createReqVO.getEmail()));
            if (tiktokSellersDO!=null){
                //邮箱已存在
                throw exception(EMAIL_IS_EXISTS1);
            }
        }
        // 插入
        TiktokSellersDO sellers = BeanUtils.toBean(createReqVO, TiktokSellersDO.class);
        sellers.setUid(loginUser.getId());
        tiktokSellersMapper.insert(sellers);
        // 返回
        return sellers.getId();
    }

//    @Override
//    public TiktokSellersDO getSellerId() {
//        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
//        if (loginUser == null){
//            throw exception(NOT_LOGIN);
//        }
//        return tiktokSellersMapper.selectOne(new LambdaQueryWrapperX<TiktokSellersDO>().eq(TiktokSellersDO::getUid, loginUser.getId()).orderByDesc(TiktokSellersDO::getCreateTime).last(" limit 1"));
//    }

    @Override
    public TiktokSellersDO login(SellersLoginReqVO login) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        if (loginUser == null){
            throw exception(NOT_LOGIN);
        }
        Long id = loginUser.getId();
        TiktokSellersDO tiktokSellersDO=null;
        if (StringUtils.isNotBlank(login.getPhone())){
            if (!"".equals(login.getEmail())){
                tiktokSellersDO = tiktokSellersMapper.selectOne(new LambdaQueryWrapperX<TiktokSellersDO>().eq(TiktokSellersDO::getUid, id)
                        .eq(TiktokSellersDO::getPhone, login.getPhone())
                        .eq(TiktokSellersDO::getPwd, login.getPwd())
                        .orderByDesc(TiktokSellersDO::getCreateTime)
                        .last(" limit 1"));
            }else {
                throw exception(PHONE_NOT_NULL);
            }
        }else if (StringUtils.isNotBlank(login.getEmail())){
            if (!"".equals(login.getEmail())){
                tiktokSellersDO=tiktokSellersMapper.selectOne(new LambdaQueryWrapperX<TiktokSellersDO>().eq(TiktokSellersDO::getUid, id)
                        .eq(TiktokSellersDO::getEmail, login.getEmail())
                        .eq(TiktokSellersDO::getPwd, login.getPwd())
                        .orderByDesc(TiktokSellersDO::getCreateTime)
                        .last(" limit 1"));
            }else {
                throw exception(EMAIL_NOT_NULL);
            }

        }
        if (tiktokSellersDO!=null){
            return tiktokSellersDO;
        }else {
            throw exception(CAN_NOT_LOGIN);
        }

    }

    @Override
    public void updateSellers(SellersSaveReqVO updateReqVO) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        if (loginUser == null){
            throw exception(NOT_LOGIN);
        }
        // 校验存在
        validateSellersExists(updateReqVO.getId());
        // 更新
        TiktokSellersDO updateObj = BeanUtils.toBean(updateReqVO, TiktokSellersDO.class);
        if (!StringUtils.isNotBlank(updateObj.getEmail())){
            if (!"".equals(updateObj.getEmail())){
                TiktokSellersDO tiktokSellersDO = tiktokSellersMapper.selectOne(new LambdaQueryWrapperX<TiktokSellersDO>()
                        .eq(TiktokSellersDO::getEmail, updateObj.getEmail()));
                if (tiktokSellersDO!=null && !tiktokSellersDO.getId().equals(updateObj.getId())){
                    //邮箱已存在
                    throw exception(EMAIL_IS_EXISTS1);
                }
            }else {
                throw exception(EMAIL_NOT_NULL);
            }

        }
        else if (!StringUtils.isNotBlank(updateObj.getPhone())){
            if (!"".equals(updateObj.getPhone())){
                TiktokSellersDO tiktokSellersDO = tiktokSellersMapper.selectOne(new LambdaQueryWrapperX<TiktokSellersDO>()
                        .eq(TiktokSellersDO::getPhone, updateObj.getPhone()));
                if (tiktokSellersDO!=null && !tiktokSellersDO.getId().equals(updateObj.getId())){
                    //手机号
                    throw exception(PHONE_IS_EXISTS1);
                }
            }else {
                throw exception(PHONE_NOT_NULL);
            }

        }

        tiktokSellersMapper.updateById(updateObj);
    }

    @Override
    public void deleteSellers(Integer id) {
        // 校验存在
        validateSellersExists(id);
        // 删除
        tiktokSellersMapper.deleteById(id);
    }

    private void validateSellersExists(Integer id) {
        if (tiktokSellersMapper.selectById(id) == null) {
            throw exception(SELLERS_NOT_EXISTS1);
        }
    }

    @Override
    public TiktokSellersDO getSellers(Integer id) {
        return tiktokSellersMapper.selectById(id);
    }

    @Override
    public PageResult<TiktokSellersDO> getSellersPage(SellersPageReqVO pageReqVO) {
        return tiktokSellersMapper.selectPage(pageReqVO);
    }

}