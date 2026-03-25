package com.srwasu.module.tiktok.service.categoryapplication;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.tiktok.controller.admin.categoryapplication.vo.CategoryApplicationPageReqVO;
import com.srwasu.module.tiktok.controller.admin.categoryapplication.vo.CategoryApplicationRespVO;
import com.srwasu.module.tiktok.controller.admin.categoryapplication.vo.CategoryApplicationSaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.categoryapplication.CategoryApplicationDO;

import javax.validation.Valid;

/**
 * tiktok商品分类资质申请 Service 接口
 *
 * @author 管理员账号
 */
public interface CategoryApplicationService {

    /**
     * 创建tiktok商品分类资质申请
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCategoryApplication(@Valid CategoryApplicationSaveReqVO createReqVO);

    /**
     * 更新tiktok商品分类资质申请
     *
     * @param updateReqVO 更新信息
     */
    void updateCategoryApplication(@Valid CategoryApplicationSaveReqVO updateReqVO);

    /**
     * 删除tiktok商品分类资质申请
     *
     * @param id 编号
     */
    void deleteCategoryApplication(Long id);

    /**
     * 获得tiktok商品分类资质申请
     *
     * @param id 编号
     * @return tiktok商品分类资质申请
     */
    CategoryApplicationDO getCategoryApplication(Long id);

    /**
     * 获得tiktok商品分类资质申请分页
     *
     * @param pageReqVO 分页查询
     * @return tiktok商品分类资质申请分页
     */
    PageResult<CategoryApplicationRespVO> getCategoryApplicationPage(CategoryApplicationPageReqVO pageReqVO);

}