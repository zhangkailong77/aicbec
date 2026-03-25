package com.srwasu.module.b2b.service.maketcategory;

import com.srwasu.module.b2b.controller.admin.maketcategory.vo.MaketCategoryPageReqVO;
import com.srwasu.module.b2b.controller.admin.maketcategory.vo.MaketCategorySaveReqVO;
import com.srwasu.module.b2b.dal.dataobject.maketcategory.MaketCategoryDO;

import javax.validation.Valid;

/**
 * b2b-市场类目 Service 接口
 *
 * @author BOOT源码
 */
public interface MaketCategoryService {

    /**
     * 创建b2b-市场类目
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createMaketCategory(@Valid MaketCategorySaveReqVO createReqVO);

    /**
     * 更新b2b-市场类目
     *
     * @param updateReqVO 更新信息
     */
    void updateMaketCategory(@Valid MaketCategorySaveReqVO updateReqVO);

    /**
     * 删除b2b-市场类目
     *
     * @param id 编号
     */
    void deleteMaketCategory(Long id);

    /**
     * 获得b2b-市场类目
     *
     * @param id 编号
     * @return b2b-市场类目
     */
    MaketCategoryDO getMaketCategory(Long id);

    /**
     * 获得b2b-市场类目分页
     *
     * @param pageReqVO 分页查询
     * @return b2b-市场类目分页
     */
    String getMaketCategoryPage(MaketCategoryPageReqVO pageReqVO);

}