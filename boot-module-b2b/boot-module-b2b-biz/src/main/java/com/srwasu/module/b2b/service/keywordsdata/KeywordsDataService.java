package com.srwasu.module.b2b.service.keywordsdata;

import java.util.*;
import javax.validation.Valid;
import com.srwasu.module.b2b.controller.admin.keywordsdata.vo.*;
import com.srwasu.module.b2b.dal.dataobject.keywordsdata.KeywordsDataDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

/**
 * b2b-外贸直通车关键字数据 Service 接口
 *
 * @author BOOT源码
 */
public interface KeywordsDataService {

    /**
     * 创建b2b-外贸直通车关键字数据
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createKeywordsData(@Valid KeywordsDataSaveReqVO createReqVO);

    /**
     * 更新b2b-外贸直通车关键字数据
     *
     * @param updateReqVO 更新信息
     */
    void updateKeywordsData(@Valid KeywordsDataSaveReqVO updateReqVO);

    /**
     * 删除b2b-外贸直通车关键字数据
     *
     * @param id 编号
     */
    void deleteKeywordsData(Long id);

    /**
     * 获得b2b-外贸直通车关键字数据
     *
     * @param id 编号
     * @return b2b-外贸直通车关键字数据
     */
    KeywordsDataDO getKeywordsData(Long id);

    /**
     * 获得b2b-外贸直通车关键字数据分页
     *
     * @param pageReqVO 分页查询
     * @return b2b-外贸直通车关键字数据分页
     */
    PageResult<KeywordsDataDO> getKeywordsDataPage(KeywordsDataPageReqVO pageReqVO);

}