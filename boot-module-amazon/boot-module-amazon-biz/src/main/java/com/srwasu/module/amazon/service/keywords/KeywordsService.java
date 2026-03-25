package com.srwasu.module.amazon.service.keywords;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.amazon.controller.admin.keywords.vo.KeywordsPageReqVO;
import com.srwasu.module.amazon.controller.admin.keywords.vo.KeywordsSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.keywords.KeywordsDO;

import javax.validation.Valid;

/**
 * 关键词 Service 接口
 *
 * @author BOOT源码
 */
public interface KeywordsService {

    /**
     * 创建关键词
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createKeywords(@Valid KeywordsSaveReqVO createReqVO);

    /**
     * 更新关键词
     *
     * @param updateReqVO 更新信息
     */
    void updateKeywords(@Valid KeywordsSaveReqVO updateReqVO);

    /**
     * 删除关键词
     *
     * @param id 编号
     */
    void deleteKeywords(Integer id);

    /**
     * 获得关键词
     *
     * @param id 编号
     * @return 关键词
     */
    KeywordsDO getKeywords(Integer id);

    /**
     * 获得关键词分页
     *
     * @param pageReqVO 分页查询
     * @return 关键词分页
     */
    PageResult<KeywordsDO> getKeywordsPage(KeywordsPageReqVO pageReqVO);

}
