package com.srwasu.module.aliexpress.service.collect;

import java.util.*;
import com.srwasu.module.aliexpress.controller.admin.collect.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.collect.CollectDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

import javax.validation.Valid;

/**
 * 速卖通-我的收藏 Service 接口
 *
 * @author BOOT源码
 */
public interface CollectService {

    /**
     * 创建速卖通-我的收藏
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCollect(@Valid CollectSaveReqVO createReqVO);

    /**
     * 更新速卖通-我的收藏
     *
     * @param updateReqVO 更新信息
     */
    void updateCollect(@Valid CollectSaveReqVO updateReqVO);

    /**
     * 删除速卖通-我的收藏
     *
     * @param id 编号
     */
    void deleteCollect(Long id);

    /**
     * 获得速卖通-我的收藏
     *
     * @param id 编号
     * @return 速卖通-我的收藏
     */
    CollectDO getCollect(Long id);

    /**
     * 获得速卖通-我的收藏分页
     *
     * @param pageReqVO 分页查询
     * @return 速卖通-我的收藏分页
     */
    PageResult<CollectDO> getCollectPage(CollectPageReqVO pageReqVO);

}