package com.srwasu.module.b2b.service.inquiry;

import java.util.*;

import com.srwasu.module.b2b.controller.admin.inquiry.vo.*;
import com.srwasu.module.b2b.dal.dataobject.inquiry.InquiryDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

import javax.validation.Valid;

/**
 * b2b-询盘数据 Service 接口
 *
 * @author BOOT源码
 */
public interface InquiryService {

    /**
     * 创建b2b-询盘数据
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createInquiry(@Valid InquirySaveReqVO createReqVO);

    /**
     * 更新b2b-询盘数据
     *
     * @param updateReqVO 更新信息
     */
    void updateInquiry(@Valid InquirySaveReqVO updateReqVO);

    /**
     * 删除b2b-询盘数据
     *
     * @param id 编号
     */
    void deleteInquiry(String id);

    /**
     * 获得b2b-询盘数据
     *
     * @param id 编号
     * @return b2b-询盘数据
     */
    InquiryDO getInquiry(Long id,Long userId);

    /**
     * 获得b2b-询盘数据分页
     *
     * @param pageReqVO 分页查询
     * @return b2b-询盘数据分页
     */
    PageResult<InquiryDO> getInquiryPage(InquiryPageReqVO pageReqVO);

}