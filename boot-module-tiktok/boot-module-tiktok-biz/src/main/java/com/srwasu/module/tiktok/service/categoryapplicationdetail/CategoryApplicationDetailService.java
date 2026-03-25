package com.srwasu.module.tiktok.service.categoryapplicationdetail;

import java.util.*;
import javax.validation.Valid;
import com.srwasu.module.tiktok.controller.admin.categoryapplicationdetail.vo.*;
import com.srwasu.module.tiktok.dal.dataobject.categoryapplicationdetail.CategoryApplicationDetailDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

/**
 * tiktok商品分类资质申请详细 Service 接口
 *
 * @author 管理员账号
 */
public interface CategoryApplicationDetailService {

    /**
     * 创建tiktok商品分类资质申请详细
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCategoryApplicationDetail(@Valid CategoryApplicationDetailSaveReqVO createReqVO);

    /**
     * 更新tiktok商品分类资质申请详细
     *
     * @param updateReqVO 更新信息
     */
    void updateCategoryApplicationDetail(@Valid CategoryApplicationDetailSaveReqVO updateReqVO);

    /**
     * 删除tiktok商品分类资质申请详细
     *
     * @param id 编号
     */
    void deleteCategoryApplicationDetail(Long id);

    /**
     * 获得tiktok商品分类资质申请详细
     *
     * @param id 编号
     * @return tiktok商品分类资质申请详细
     */
    CategoryApplicationDetailDO getCategoryApplicationDetail(Long id);

    /**
     * 获得tiktok商品分类资质申请详细分页
     *
     * @param pageReqVO 分页查询
     * @return tiktok商品分类资质申请详细分页
     */
    PageResult<CategoryApplicationDetailDO> getCategoryApplicationDetailPage(CategoryApplicationDetailPageReqVO pageReqVO);

}