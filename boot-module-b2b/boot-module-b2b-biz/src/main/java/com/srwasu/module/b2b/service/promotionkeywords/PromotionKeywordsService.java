package com.srwasu.module.b2b.service.promotionkeywords;

import com.srwasu.module.b2b.controller.admin.promotionkeywords.vo.*;
import com.srwasu.module.b2b.dal.dataobject.promotionkeywords.PromotionKeywordsDO;
import com.srwasu.framework.common.pojo.PageResult;

import javax.validation.Valid;
import java.util.List;

/**
 * b2b-外贸直通车-关键字 Service 接口
 *
 * @author BOOT源码
 */
public interface PromotionKeywordsService {

    /**
     * 创建b2b-外贸直通车-关键字
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createPromotionKeywords(@Valid List<PromotionKeywordsSaveReqVO> createReqVO);

    /**
     * 更新b2b-外贸直通车-关键字
     *
     * @param updateReqVO 更新信息
     */
    void updatePromotionKeywords(@Valid List<PromotionKeywordsSaveReqVO> updateReqVO);

    /**
     * 删除b2b-外贸直通车-关键字
     *
     * @param id 编号
     */
    void deletePromotionKeywords(String id);

    /**
     * 获得b2b-外贸直通车-关键字
     *
     * @param id 编号
     * @param status
     * @param keyword
     * @param flag
     * @return b2b-外贸直通车-关键字
     */
    List<PromotionKeywordsDO> getPromotionKeywords(Integer id, String status, String keyword, String flag);

    /**
     * 获得b2b-外贸直通车-关键字分页
     *
     * @param pageReqVO 分页查询
     * @return b2b-外贸直通车-关键字分页
     */
    PageResult<PromotionKeywordsDO> getPromotionKeywordsPage(PromotionKeywordsPageReqVO pageReqVO);

}