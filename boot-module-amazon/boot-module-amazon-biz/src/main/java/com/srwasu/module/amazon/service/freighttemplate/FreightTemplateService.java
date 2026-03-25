package com.srwasu.module.amazon.service.freighttemplate;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.amazon.controller.admin.freighttemplate.vo.FreightTemplatePageReqVO;
import com.srwasu.module.amazon.controller.admin.freighttemplate.vo.FreightTemplateRespVO;
import com.srwasu.module.amazon.controller.admin.freighttemplate.vo.FreightTemplateSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.freighttemplate.FreightTemplateDO;

import javax.validation.Valid;
import java.time.LocalDateTime;

/**
 * 运费模板 Service 接口
 *
 * @author BOOT源码
 */
public interface FreightTemplateService {

    /**
     * 计算运费模板分数
     * @param sellerId
     * @param startTime
     * @param endTime
     * @return {@link Integer}
     */
    Integer getFreS(Integer sellerId, LocalDateTime startTime, LocalDateTime endTime);
    /**
     * 创建运费模板
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    FreightTemplateRespVO createFreightTemplate(@Valid FreightTemplateSaveReqVO createReqVO);

    /**
     * 更新运费模板
     *
     * @param updateReqVO 更新信息
     */
    void updateFreightTemplate(@Valid FreightTemplateSaveReqVO updateReqVO);

    /**
     * 删除运费模板
     *
     * @param id 编号
     */
    void deleteFreightTemplate(Integer id);

    /**
     * 获得运费模板
     *
     * @param id 编号
     * @return 运费模板
     */
    FreightTemplateRespVO getFreightTemplate(Integer id);

    /**
     * 获得运费模板分页
     *
     * @param pageReqVO 分页查询
     * @return 运费模板分页
     */
    PageResult<FreightTemplateDO> getFreightTemplatePage(FreightTemplatePageReqVO pageReqVO);

}
