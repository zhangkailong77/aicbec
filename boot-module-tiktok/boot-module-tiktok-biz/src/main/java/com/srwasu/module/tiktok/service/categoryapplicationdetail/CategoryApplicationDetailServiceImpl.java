package com.srwasu.module.tiktok.service.categoryapplicationdetail;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.module.tiktok.controller.admin.categoryapplicationdetail.vo.CategoryApplicationDetailPageReqVO;
import com.srwasu.module.tiktok.controller.admin.categoryapplicationdetail.vo.CategoryApplicationDetailSaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.categoryapplicationdetail.CategoryApplicationDetailDO;
import com.srwasu.module.tiktok.dal.mysql.categoryapplicationdetail.CategoryApplicationDetailMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.tiktok.enums.ErrorCodeConstants.CATEGORY_APPLICATION_DETAIL_NOT_EXISTS;

/**
 * tiktok商品分类资质申请详细 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class CategoryApplicationDetailServiceImpl implements CategoryApplicationDetailService {

    @Resource
    private CategoryApplicationDetailMapper categoryApplicationDetailMapper;

    @Override
    public Long createCategoryApplicationDetail(CategoryApplicationDetailSaveReqVO createReqVO) {
        // 插入
        CategoryApplicationDetailDO categoryApplicationDetail = BeanUtils.toBean(createReqVO, CategoryApplicationDetailDO.class);
        categoryApplicationDetailMapper.insert(categoryApplicationDetail);
        // 返回
        return categoryApplicationDetail.getId();
    }

    @Override
    public void updateCategoryApplicationDetail(CategoryApplicationDetailSaveReqVO updateReqVO) {
        // 校验存在
        validateCategoryApplicationDetailExists(updateReqVO.getId());
        // 更新
        CategoryApplicationDetailDO updateObj = BeanUtils.toBean(updateReqVO, CategoryApplicationDetailDO.class);
        categoryApplicationDetailMapper.updateById(updateObj);
    }

    @Override
    public void deleteCategoryApplicationDetail(Long id) {
        // 校验存在
        validateCategoryApplicationDetailExists(id);
        // 删除
        categoryApplicationDetailMapper.deleteById(id);
    }

    private void validateCategoryApplicationDetailExists(Long id) {
        if (categoryApplicationDetailMapper.selectById(id) == null) {
            throw exception(CATEGORY_APPLICATION_DETAIL_NOT_EXISTS);
        }
    }

    @Override
    public CategoryApplicationDetailDO getCategoryApplicationDetail(Long id) {
        return categoryApplicationDetailMapper.selectById(id);
    }

    @Override
    public PageResult<CategoryApplicationDetailDO> getCategoryApplicationDetailPage(CategoryApplicationDetailPageReqVO pageReqVO) {
        return categoryApplicationDetailMapper.selectPage(pageReqVO);
    }

}