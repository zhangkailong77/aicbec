package com.srwasu.module.shopee.service.store;

import java.util.*;
import javax.validation.Valid;
import com.srwasu.module.shopee.controller.admin.store.vo.*;
import com.srwasu.module.shopee.dal.dataobject.store.StoreDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

/**
 * shopee-店铺 Service 接口
 *
 * @author 管理员账号
 */
public interface StoreService {

    /**
     * 创建shopee-店铺
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createStore(@Valid StoreSaveReqVO createReqVO);

    /**
     * 更新shopee-店铺
     *
     * @param updateReqVO 更新信息
     */
    void updateStore(@Valid StoreSaveReqVO updateReqVO);

    /**
     * 删除shopee-店铺
     *
     * @param id 编号
     */
    void deleteStore(Long id);

    /**
     * 获得shopee-店铺
     * @return shopee-店铺
     */
    StoreDO getStore();

    /**
     * 获得shopee-店铺分页
     *
     * @param pageReqVO 分页查询
     * @return shopee-店铺分页
     */
    PageResult<StoreDO> getStorePage(StorePageReqVO pageReqVO);

}