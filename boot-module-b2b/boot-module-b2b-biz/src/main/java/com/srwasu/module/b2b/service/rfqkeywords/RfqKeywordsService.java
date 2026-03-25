package com.srwasu.module.b2b.service.rfqkeywords;

import com.srwasu.module.b2b.controller.admin.rfqkeywords.vo.*;
import com.srwasu.module.b2b.dal.dataobject.rfqkeywords.RfqKeywordsDO;
import com.srwasu.framework.common.pojo.PageResult;

import javax.validation.Valid;
import java.util.List;

/**
 * RFQ-个人定制关键词和商机订阅 Service 接口
 *
 * @author BOOT源码
 */
public interface RfqKeywordsService {

    /**
     * 创建RFQ-个人定制关键词和商机订阅
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createRfqKeywords(@Valid RfqKeywordsSaveReqVO createReqVO);

    /**
     * 更新RFQ-个人定制关键词和商机订阅
     *
     * @param updateReqVO 更新信息
     */
    void updateRfqKeywords(@Valid RfqKeywordsSaveReqVO updateReqVO);

    /**
     * 删除RFQ-个人定制关键词和商机订阅
     *
     * @param id 编号
     */
    void deleteRfqKeywords(Long id);

    /**
     * 获得RFQ-个人定制关键词和商机订阅
     *
     * @param id 编号
     * @return RFQ-个人定制关键词和商机订阅
     */
    RfqKeywordsDO getRfqKeywords(Long id);

    /**
     * 获得RFQ-个人定制关键词和商机订阅分页
     *
     * @param pageReqVO 分页查询
     * @return RFQ-个人定制关键词和商机订阅分页
     */
    PageResult<RfqKeywordsDO> getRfqKeywordsPage(RfqKeywordsPageReqVO pageReqVO);

    PageResult getRecommend(Long userId);
}