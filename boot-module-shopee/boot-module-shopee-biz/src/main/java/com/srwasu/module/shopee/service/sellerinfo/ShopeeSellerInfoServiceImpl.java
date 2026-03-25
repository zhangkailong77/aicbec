package com.srwasu.module.shopee.service.sellerinfo;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.srwasu.framework.security.core.LoginUser;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.shopee.dal.dataobject.store.StoreDO;
import com.srwasu.module.shopee.dal.mysql.login.LoginMapper;
import com.srwasu.module.shopee.dal.mysql.store.StoreMapper;
import com.srwasu.module.shopee.utils.ShopeeUserUtil;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import com.srwasu.module.shopee.controller.admin.sellerinfo.vo.*;
import com.srwasu.module.shopee.dal.dataobject.sellerinfo.ShopeeSellerInfoDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.shopee.dal.mysql.sellerinfo.ShopeeSellerInfoMapper;

import javax.annotation.Resource;

import java.security.PrivateKey;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;


/**
 * shopee注册信息 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class ShopeeSellerInfoServiceImpl implements ShopeeSellerInfoService {

    @Autowired
    private ShopeeSellerInfoMapper sellerInfoMapper;

    @Autowired
    private StoreMapper storeMapper;

    @Autowired
    private ShopeeUserUtil userUtil;

    @Autowired
    private LoginMapper loginMapper;


    @Override
    public Long createSellerInfo(SellerInfoSaveReqVO createReqVO) {

        // 插入
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        Integer scheduleId = loginMapper.selectSellInfo(loginUser.getId());
        ShopeeSellerInfoDO sellerInfo = BeanUtils.toBean(createReqVO, ShopeeSellerInfoDO.class);
        if (!ObjectUtils.isEmpty(scheduleId)){
            sellerInfo.setScheduleId(scheduleId);
        }else {
            sellerInfo.setScheduleId(0);
        }
        sellerInfo.setTeamId(loginMapper.selectTeamId(loginUser.getId()));
        sellerInfoMapper.insert(sellerInfo);
        //顺便操作商店入驻
        StoreDO storeDO=new StoreDO();
        storeDO.setSId(userUtil.getSid());
        storeDO.setTeamId(loginMapper.selectTeamId(loginUser.getId()));
        if (!ObjectUtils.isEmpty(createReqVO.getCardNumber())){
            storeDO.setCard(createReqVO.getCardNumber());
        }
        storeDO.setType(createReqVO.getSellerType());
        storeDO.setStoreName(!ObjectUtils.isEmpty(createReqVO.getShopName())?createReqVO.getShopName():null);
        storeDO.setName(!ObjectUtils.isEmpty(createReqVO.getFullName())?createReqVO.getFullName():null);
        storeMapper.insert(storeDO);
        // 返回
        return sellerInfo.getId();
    }

    @Override
    public void updateSellerInfo(SellerInfoSaveReqVO updateReqVO) {
        // 校验存在
        validateSellerInfoExists(updateReqVO.getId());
        // 更新
        ShopeeSellerInfoDO updateObj = BeanUtils.toBean(updateReqVO, ShopeeSellerInfoDO.class);
        sellerInfoMapper.updateById(updateObj);
    }

    @Override
    public void deleteSellerInfo(Long id) {
        // 校验存在
        validateSellerInfoExists(id);
        // 删除
        sellerInfoMapper.deleteById(id);
    }

    private void validateSellerInfoExists(Long id) {
        if (sellerInfoMapper.selectById(id) == null) {
            //throw exception(SELLER_INFO_NOT_EXISTS);
        }
    }

    @Override
    public ShopeeSellerInfoDO getSellerInfo(Long id) {
        return sellerInfoMapper.selectOne(new QueryWrapper<ShopeeSellerInfoDO>().eq("uid",id).eq("deleted",0).orderByDesc("create_time").last(" limit 1"));
    }

    @Override
    public PageResult<ShopeeSellerInfoDO> getSellerInfoPage(SellerInfoPageReqVO pageReqVO) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        Integer scheduleId = loginMapper.selectSellInfo(loginUser.getId());

        if (!ObjectUtils.isEmpty(scheduleId)){
            pageReqVO.setScheduleId(scheduleId);
        }else {
            pageReqVO.setScheduleId(0);
        }
        if(loginUser.getId()==1){
            pageReqVO.setCreator(1L);
        }else {
            if (loginMapper.selectTeamId(loginUser.getId())==null){
                pageReqVO.setUserId(loginUser.getId());
            }else {
                pageReqVO.setTeamId(loginMapper.selectTeamId(loginUser.getId()));
            }

        }
        return sellerInfoMapper.selectPage(pageReqVO);
    }

    @Override
    public ShopeeSellerInfoDO selectOne(Long sid) {
        return sellerInfoMapper.selectOne("deleted", 0, "uid", sid);
    }

    @Override
    public ShopeeSellerInfoDO getSellerData() {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
         Integer scheduleId = loginMapper.selectSellInfo(loginUser.getId());
       // Integer scheduleId = 408;

        if (!ObjectUtils.isEmpty(scheduleId)) {
            return sellerInfoMapper.selectOne(
                    new QueryWrapper<ShopeeSellerInfoDO>()
                            .eq("uid", loginUser.getId())
                            .eq("schedule_id", scheduleId)
                            .orderByDesc("create_time") // 假设 "created_at" 是时间字段
                            .last("LIMIT 1")
            );
        } else {
            return sellerInfoMapper.selectOne(
                    new QueryWrapper<ShopeeSellerInfoDO>()
                            .eq("uid", loginUser.getId())
                            .eq("schedule_id", 0)
                            .orderByDesc("create_time") // 同样按时间字段排序
                            .last("LIMIT 1")
            );
        }
    }


}