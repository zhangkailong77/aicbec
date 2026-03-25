package com.srwasu.module.tiktok.service.productcategory;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import com.srwasu.module.tiktok.controller.admin.productcategory.vo.*;
import com.srwasu.module.tiktok.dal.dataobject.productcategory.TikTokProductCategoryDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.tiktok.dal.mysql.productcategory.TikTokProductCategoryMapper;

import javax.annotation.Resource;

import java.util.List;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.tiktok.enums.ErrorCodeConstants.*;

/**
 * 商品分类 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class TikTokProductCategoryServiceImpl implements TikTokProductCategoryService {

    @Resource
    private TikTokProductCategoryMapper tikTokProductCategoryMapper;

    @Override
    public Long createProductCategory(TikTokProductCategorySaveReqVO createReqVO) {
        // 插入
        TikTokProductCategoryDO productCategory = BeanUtils.toBean(createReqVO, TikTokProductCategoryDO.class);
        tikTokProductCategoryMapper.insert(productCategory);
        // 返回
        return productCategory.getId();
    }

    @Override
    public void updateProductCategory(TikTokProductCategorySaveReqVO updateReqVO) {
        // 校验存在
        validateProductCategoryExists(updateReqVO.getId());
        // 更新
        TikTokProductCategoryDO updateObj = BeanUtils.toBean(updateReqVO, TikTokProductCategoryDO.class);
        tikTokProductCategoryMapper.updateById(updateObj);
    }

    @Override
    public void deleteProductCategory(Long id) {
        // 校验存在
        validateProductCategoryExists(id);
        // 删除
        tikTokProductCategoryMapper.deleteById(id);
    }

    private void validateProductCategoryExists(Long id) {
        if (tikTokProductCategoryMapper.selectById(id) == null) {
            throw exception(TIKTOK_PRODUCT_CATEGORY_NOT_EXISTS);
        }
    }

    @Override
    public List<TikTokProductCategoryRespVO> queryProductCategorys() {
        List<TikTokProductCategoryDO> tikTokProductCategoryDOS = tikTokProductCategoryMapper.selectList(Wrappers.<TikTokProductCategoryDO>lambdaQuery().orderByDesc(TikTokProductCategoryDO::getCreateTime));
        return BeanUtils.toBean(tikTokProductCategoryDOS,TikTokProductCategoryRespVO.class);
    }

    @Override
    public TikTokProductCategoryDO getProductCategory(Long id) {
        return tikTokProductCategoryMapper.selectById(id);
    }

    @Override
    public PageResult<TikTokProductCategoryDO> getProductCategoryPage(TikTokProductCategoryPageReqVO pageReqVO) {
        return tikTokProductCategoryMapper.selectPage(pageReqVO);
    }

}