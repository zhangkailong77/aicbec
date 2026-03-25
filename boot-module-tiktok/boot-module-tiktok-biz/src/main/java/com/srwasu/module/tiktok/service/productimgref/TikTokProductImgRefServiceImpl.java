package com.srwasu.module.tiktok.service.productimgref;

import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import com.srwasu.module.tiktok.controller.admin.productimgref.vo.*;
import com.srwasu.module.tiktok.dal.dataobject.productimgref.TikTokProductImgRefDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.tiktok.dal.mysql.productimgref.TikTokProductImgRefMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.tiktok.enums.ErrorCodeConstants.*;

/**
 * TikTok-商品图片关联 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class TikTokProductImgRefServiceImpl implements TikTokProductImgRefService {

    @Resource
    private TikTokProductImgRefMapper tikTokProductImgRefMapper;

    @Override
    public Long createProductImgRef(TikTokProductImgRefSaveReqVO createReqVO) {
        // 插入
        TikTokProductImgRefDO productImgRef = BeanUtils.toBean(createReqVO, TikTokProductImgRefDO.class);
        tikTokProductImgRefMapper.insert(productImgRef);
        // 返回
        return productImgRef.getId();
    }

    @Override
    public void updateProductImgRef(TikTokProductImgRefSaveReqVO updateReqVO) {
        // 校验存在
        validateProductImgRefExists(updateReqVO.getId());
        // 更新
        TikTokProductImgRefDO updateObj = BeanUtils.toBean(updateReqVO, TikTokProductImgRefDO.class);
        tikTokProductImgRefMapper.updateById(updateObj);
    }

    @Override
    public void deleteProductImgRef(Long id) {
        // 校验存在
        validateProductImgRefExists(id);
        // 删除
        tikTokProductImgRefMapper.deleteById(id);
    }

    private void validateProductImgRefExists(Long id) {
        if (tikTokProductImgRefMapper.selectById(id) == null) {
            throw exception(TikTok_PRODUCT_IMG_REF_NOT_EXISTS);
        }
    }

    @Override
    public TikTokProductImgRefDO getProductImgRef(Long id) {
        return tikTokProductImgRefMapper.selectById(id);
    }

    @Override
    public PageResult<TikTokProductImgRefDO> getProductImgRefPage(TikTokProductImgRefPageReqVO pageReqVO) {
        return tikTokProductImgRefMapper.selectPage(pageReqVO);
    }

}