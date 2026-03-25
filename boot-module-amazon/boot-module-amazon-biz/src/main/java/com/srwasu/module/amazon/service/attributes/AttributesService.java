package com.srwasu.module.amazon.service.attributes;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.amazon.controller.admin.attributes.vo.AttributesPageReqVO;
import com.srwasu.module.amazon.controller.admin.attributes.vo.AttributesSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.attributes.AttributesDO;

import javax.validation.Valid;

/**
 * 商品自定义属性 Service 接口
 *
 * @author BOOT源码
 */
public interface AttributesService {

    /**
     * 创建商品自定义属性
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createAttributes(@Valid AttributesSaveReqVO createReqVO);

    /**
     * 更新商品自定义属性
     *
     * @param updateReqVO 更新信息
     */
    void updateAttributes(@Valid AttributesSaveReqVO updateReqVO);

    /**
     * 删除商品自定义属性
     *
     * @param id 编号
     */
    void deleteAttributes(Integer id);

    /**
     * 获得商品自定义属性
     *
     * @param id 编号
     * @return 商品自定义属性
     */
    AttributesDO getAttributes(Integer id);

    /**
     * 获得商品自定义属性分页
     *
     * @param pageReqVO 分页查询
     * @return 商品自定义属性分页
     */
    PageResult<AttributesDO> getAttributesPage(AttributesPageReqVO pageReqVO);

}
