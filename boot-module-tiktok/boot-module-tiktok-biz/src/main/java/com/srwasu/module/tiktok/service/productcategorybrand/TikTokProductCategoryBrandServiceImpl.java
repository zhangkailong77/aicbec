package com.srwasu.module.tiktok.service.productcategorybrand;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import com.srwasu.module.tiktok.controller.admin.productcategorybrand.vo.*;
import com.srwasu.module.tiktok.dal.dataobject.productcategorybrand.TikTokProductCategoryBrandDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.tiktok.dal.mysql.productcategorybrand.TikTokProductCategoryBrandMapper;

import javax.annotation.Resource;

import java.util.List;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.tiktok.enums.ErrorCodeConstants.*;

/**
 * 商品分类品牌 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class TikTokProductCategoryBrandServiceImpl implements TikTokProductCategoryBrandService {

    @Resource
    private TikTokProductCategoryBrandMapper productCategoryBrandMapper;

    @Override
    public Long createProductCategoryBrand(TikTokProductCategoryBrandSaveReqVO createReqVO) {
        // 插入
        TikTokProductCategoryBrandDO productCategoryBrand = BeanUtils.toBean(createReqVO, TikTokProductCategoryBrandDO.class);
        productCategoryBrandMapper.insert(productCategoryBrand);
        // 返回
        return productCategoryBrand.getId();
    }

    @Override
    public void updateProductCategoryBrand(TikTokProductCategoryBrandSaveReqVO updateReqVO) {
        // 校验存在
        validateProductCategoryBrandExists(updateReqVO.getId());
        // 更新
        TikTokProductCategoryBrandDO updateObj = BeanUtils.toBean(updateReqVO, TikTokProductCategoryBrandDO.class);
        productCategoryBrandMapper.updateById(updateObj);
    }

    @Override
    public void deleteProductCategoryBrand(Long id) {
        // 校验存在
        validateProductCategoryBrandExists(id);
        // 删除
        productCategoryBrandMapper.deleteById(id);
    }

    private void validateProductCategoryBrandExists(Long id) {
        if (productCategoryBrandMapper.selectById(id) == null) {
            throw exception(TIKTOK_PRODUCT_CATEGORY_BRAND_NOT_EXISTS);
        }
    }

    @Override
    public List<TikTokProductCategoryBrandRespVO> queryBrandListByCategory(String categoryId) {
        List<TikTokProductCategoryBrandDO> tikTokProductCategoryBrandDOS = productCategoryBrandMapper.selectList(Wrappers.<TikTokProductCategoryBrandDO>lambdaQuery().eq(TikTokProductCategoryBrandDO::getCategoryId, categoryId).orderByDesc(TikTokProductCategoryBrandDO::getCreateTime));
        return BeanUtils.toBean(tikTokProductCategoryBrandDOS,TikTokProductCategoryBrandRespVO.class);
    }

    @Override
    public TikTokProductCategoryBrandDO getProductCategoryBrand(Long id) {
        return productCategoryBrandMapper.selectById(id);
    }

    @Override
    public PageResult<TikTokProductCategoryBrandDO> getProductCategoryBrandPage(TikTokProductCategoryBrandPageReqVO pageReqVO) {
        return productCategoryBrandMapper.selectPage(pageReqVO);
    }

}