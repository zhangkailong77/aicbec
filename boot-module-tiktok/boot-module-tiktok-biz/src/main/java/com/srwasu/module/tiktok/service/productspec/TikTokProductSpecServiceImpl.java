package com.srwasu.module.tiktok.service.productspec;

import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import com.srwasu.module.tiktok.controller.admin.productspec.vo.*;
import com.srwasu.module.tiktok.dal.dataobject.productspec.TikTokProductSpecDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.tiktok.dal.mysql.productspec.TikTokProductSpecMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.tiktok.enums.ErrorCodeConstants.*;

/**
 * 商品规格 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class TikTokProductSpecServiceImpl implements TikTokProductSpecService {

    @Resource
    private TikTokProductSpecMapper productSpecMapper;

    @Override
    public Long createProductSpec(TikTokProductSpecSaveReqVO createReqVO) {
        // 插入
        TikTokProductSpecDO productSpec = BeanUtils.toBean(createReqVO, TikTokProductSpecDO.class);
        productSpecMapper.insert(productSpec);
        // 返回
        return productSpec.getId();
    }

    @Override
    public void updateProductSpec(TikTokProductSpecSaveReqVO updateReqVO) {
        // 校验存在
        validateProductSpecExists(updateReqVO.getId());
        // 更新
        TikTokProductSpecDO updateObj = BeanUtils.toBean(updateReqVO, TikTokProductSpecDO.class);
        productSpecMapper.updateById(updateObj);
    }

    @Override
    public void deleteProductSpec(Long id) {
        // 校验存在
        validateProductSpecExists(id);
        // 删除
        productSpecMapper.deleteById(id);
    }

    private void validateProductSpecExists(Long id) {
        if (productSpecMapper.selectById(id) == null) {
            throw exception(TIKTOK_PRODUCT_SPEC_NOT_EXISTS);
        }
    }

    @Override
    public TikTokProductSpecDO getProductSpec(Long id) {
        return productSpecMapper.selectById(id);
    }

    @Override
    public PageResult<TikTokProductSpecDO> getProductSpecPage(TikTokProductSpecPageReqVO pageReqVO) {
        return productSpecMapper.selectPage(pageReqVO);
    }

}