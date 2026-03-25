package com.srwasu.module.shopee.service.store;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.srwasu.module.shopee.utils.ShopeeUserUtil;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import com.srwasu.module.shopee.controller.admin.store.vo.*;
import com.srwasu.module.shopee.dal.dataobject.store.StoreDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.shopee.dal.mysql.store.StoreMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;


/**
 * shopee-店铺 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class StoreServiceImpl implements StoreService {

    @Autowired
    private StoreMapper storeMapper;
    @Resource
    private ShopeeUserUtil userUtil;

    @Override
    public Long createStore(StoreSaveReqVO createReqVO) {
        // 插入
        StoreDO store = BeanUtils.toBean(createReqVO, StoreDO.class);
        storeMapper.insert(store);

        // 返回
        return store.getId();
    }

    @Override
    public void updateStore(StoreSaveReqVO updateReqVO) {
        // 校验存在
        validateStoreExists(updateReqVO.getId());
        // 更新
        StoreDO updateObj = BeanUtils.toBean(updateReqVO, StoreDO.class);
        storeMapper.updateById(updateObj);
    }

    @Override
    public void deleteStore(Long id) {
        // 校验存在
        validateStoreExists(id);
        // 删除
        storeMapper.deleteById(id);
    }

    private void validateStoreExists(Long id) {
        if (storeMapper.selectById(id) == null) {
            //throw exception(STORE_NOT_EXISTS);
        }
    }

    @Override
    public StoreDO getStore() {
        List<StoreDO> storeDOS = storeMapper.selectList(new QueryWrapper<StoreDO>().eq("s_id", userUtil.getSid()).eq("deleted", 0).orderByDesc("create_time"));
        if (!ObjectUtils.isEmpty(storeDOS)){
            return  storeDOS.get(0);
        }
        return null;
    }

    @Override
    public PageResult<StoreDO> getStorePage(StorePageReqVO pageReqVO) {
        return storeMapper.selectPage(pageReqVO);
    }

}