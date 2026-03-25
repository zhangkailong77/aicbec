package com.srwasu.module.b2b.service.productinfo;

import com.srwasu.module.b2b.controller.admin.productinfo.vo.ProductInfoPageReqVO;
import com.srwasu.module.b2b.controller.admin.productinfo.vo.ProductInfoSaveReqVO;
import com.srwasu.module.b2b.dal.dataobject.productinfo.ProductInfoDO;
import com.srwasu.framework.common.pojo.PageResult;

import javax.validation.Valid;
import java.util.List;
import java.util.Map;

/**
 * b2b 产品基本信息 Service 接口
 *
 * @author BOOT源码
 */
public interface ProductInfoService {

    /**
     * 创建b2b 产品基本信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProductInfo(@Valid ProductInfoSaveReqVO createReqVO);

    /**
     * 更新b2b 产品基本信息
     *
     * @param updateReqVO 更新信息
     */
    void updateProductInfo(@Valid ProductInfoSaveReqVO updateReqVO);

    /**
     * 删除b2b 产品基本信息
     *
     * @param id 编号
     */
    void deleteProductInfo(Long id);

    /**
     * 获得b2b 产品基本信息
     *

     * @return b2b 产品基本信息
     */
    ProductInfoDO getProductInfo(Long userId,Long id);

    /**
     * 获得b2b 产品基本信息分页
     *
     * @param pageReqVO 分页查询
     * @return b2b 产品基本信息分页
     */
    PageResult<ProductInfoDO> getProductInfoPage(ProductInfoPageReqVO pageReqVO);

    Boolean batchUpdate(List<ProductInfoSaveReqVO> updateReqVO);

    List<Map<String, Object>> culProductStatusCount(Long userId);


}