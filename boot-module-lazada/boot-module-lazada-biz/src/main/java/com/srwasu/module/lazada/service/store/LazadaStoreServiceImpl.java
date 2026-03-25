package com.srwasu.module.lazada.service.store;

import com.srwasu.module.lazada.utils.LazadaUserUtil;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import com.srwasu.module.lazada.controller.admin.store.vo.*;
import com.srwasu.module.lazada.dal.dataobject.store.LazadaStoreDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.lazada.dal.mysql.store.LazadaStoreMapper;

import javax.annotation.Resource;

/**
 * lazada-店铺 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class LazadaStoreServiceImpl implements LazadaStoreService {

    @Resource
    private LazadaStoreMapper lazadaStoreMapper;

    @Resource
    private LazadaUserUtil userUtil;

    @Override
    public Long createStore(LazadaStoreSaveReqVO createReqVO) {
        // 插入
        createReqVO.setSId(userUtil.getSid());
        LazadaStoreDO store = BeanUtils.toBean(createReqVO, LazadaStoreDO.class);
        lazadaStoreMapper.insert(store);
        // 返回
        return store.getId();
    }

    @Override
    public void updateStore(LazadaStoreSaveReqVO updateReqVO) {
        // 校验存在
        validateStoreExists(updateReqVO.getId());
        // 更新
        LazadaStoreDO updateObj = BeanUtils.toBean(updateReqVO, LazadaStoreDO.class);
        lazadaStoreMapper.updateById(updateObj);
    }

    @Override
    public void deleteStore(Long id) {
        // 校验存在
        validateStoreExists(id);
        // 删除
        lazadaStoreMapper.deleteById(id);
    }

    private void validateStoreExists(Long id) {
//        if (storeMapper.selectById(id) == null) {
//            throw exception(STORE_NOT_EXISTS);
//        }
    }

    @Override
    public LazadaStoreDO getStore(Long id) {
        return lazadaStoreMapper.selectById(id);
    }

    @Override
    public PageResult<LazadaStoreDO> getStorePage(LazadaStorePageReqVO pageReqVO) {
        pageReqVO.setSId( userUtil.getSid());
        return lazadaStoreMapper.selectPage(pageReqVO);
    }

}