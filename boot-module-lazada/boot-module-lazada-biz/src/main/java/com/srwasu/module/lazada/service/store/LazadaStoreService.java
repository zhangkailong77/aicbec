package com.srwasu.module.lazada.service.store;

import javax.validation.Valid;
import com.srwasu.module.lazada.controller.admin.store.vo.*;
import com.srwasu.module.lazada.dal.dataobject.store.LazadaStoreDO;
import com.srwasu.framework.common.pojo.PageResult;

/**
 * lazada-店铺 Service 接口
 *
 * @author 管理员账号
 */
public interface LazadaStoreService {

    /**
     * 创建lazada-店铺
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createStore(@Valid LazadaStoreSaveReqVO createReqVO);

    /**
     * 更新lazada-店铺
     *
     * @param updateReqVO 更新信息
     */
    void updateStore(@Valid LazadaStoreSaveReqVO updateReqVO);

    /**
     * 删除lazada-店铺
     *
     * @param id 编号
     */
    void deleteStore(Long id);

    /**
     * 获得lazada-店铺
     *
     * @param id 编号
     * @return lazada-店铺
     */
    LazadaStoreDO getStore(Long id);

    /**
     * 获得lazada-店铺分页
     *
     * @param pageReqVO 分页查询
     * @return lazada-店铺分页
     */
    PageResult<LazadaStoreDO> getStorePage(LazadaStorePageReqVO pageReqVO);

}