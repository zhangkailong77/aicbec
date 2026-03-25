package com.srwasu.module.b2b.service.optional;

import com.srwasu.module.b2b.controller.admin.optional.vo.*;
import com.srwasu.module.b2b.dal.dataobject.Optional.OptionalDO;
import com.srwasu.framework.common.pojo.PageResult;

import javax.validation.Valid;

/**
 * b2b-关键字 Service 接口
 *
 * @author BOOT源码
 */
public interface B2BOptionalService {

    /**
     * 创建b2b-关键字
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createKeywords(@Valid OptionalSaveReqVO createReqVO);

    /**
     * 更新b2b-关键字
     *
     * @param updateReqVO 更新信息
     */
    void updateKeywords(@Valid OptionalSaveReqVO updateReqVO);

    /**
     * 删除b2b-关键字
     *
     * @param id 编号
     */
    void deleteKeywords(Integer id);

    /**
     * 获得b2b-关键字
     *
     * @param id 编号
     * @return b2b-关键字
     */
    OptionalDO getKeywords(Integer id);

    /**
     * 获得b2b-关键字分页
     *
     * @param pageReqVO 分页查询
     * @return b2b-关键字分页
     */
    PageResult<OptionalDO> getKeywordsPage(OptionalPageReqVO pageReqVO);

}