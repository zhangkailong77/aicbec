package com.srwasu.module.aliexpress.service.buyerinfo.impl;

import com.srwasu.module.aliexpress.service.buyerinfo.BuyerInfoService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import com.srwasu.module.aliexpress.controller.admin.buyerinfo.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.buyerinfo.BuyerInfoDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.aliexpress.dal.mysql.buyerinfo.BuyerInfoMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.aliexpress.enums.ErrorCodeConstants.*;

/**
 * 速卖通-买家信息 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class BuyerInfoServiceImpl implements BuyerInfoService {

    @Resource
    private BuyerInfoMapper buyerInfoMapper;

    @Override
    public Long createBuyerInfo(BuyerInfoSaveReqVO createReqVO) {
        // 插入
        BuyerInfoDO buyerInfo = BeanUtils.toBean(createReqVO, BuyerInfoDO.class);
        buyerInfoMapper.insert(buyerInfo);
        // 返回
        return buyerInfo.getId();
    }

    @Override
    public void updateBuyerInfo(BuyerInfoSaveReqVO updateReqVO) {
        // 校验存在
        validateBuyerInfoExists(updateReqVO.getId());
        // 更新
        BuyerInfoDO updateObj = BeanUtils.toBean(updateReqVO, BuyerInfoDO.class);
        buyerInfoMapper.updateById(updateObj);
    }

    @Override
    public void deleteBuyerInfo(Long id) {
        // 校验存在
        validateBuyerInfoExists(id);
        // 删除
        buyerInfoMapper.deleteById(id);
    }

    private void validateBuyerInfoExists(Long id) {
        if (buyerInfoMapper.selectById(id) == null) {
            throw exception(BUYER_INFO_NOT_EXISTS);
        }
    }

    @Override
    public BuyerInfoDO getBuyerInfo(Long id) {
        return buyerInfoMapper.selectById(id);
    }

    @Override
    public PageResult<BuyerInfoDO> getBuyerInfoPage(BuyerInfoPageReqVO pageReqVO) {
        return buyerInfoMapper.selectPage(pageReqVO);
    }

}