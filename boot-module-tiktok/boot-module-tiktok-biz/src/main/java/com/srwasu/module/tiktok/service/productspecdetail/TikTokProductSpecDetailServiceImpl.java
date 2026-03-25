package com.srwasu.module.tiktok.service.productspecdetail;

import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import com.srwasu.module.tiktok.controller.admin.productspecdetail.vo.*;
import com.srwasu.module.tiktok.dal.dataobject.productspecdetail.TikTokProductSpecDetailDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.tiktok.dal.mysql.productspecdetail.TikTokProductSpecDetailMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.tiktok.enums.ErrorCodeConstants.TikTok_PRODUCT_SPEC_DETAIL_NOT_EXISTS;

/**
 * 商品规格详情 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class TikTokProductSpecDetailServiceImpl implements TikTokProductSpecDetailService {

    @Resource
    private TikTokProductSpecDetailMapper productSpecDetailMapper;

    @Override
    public Long createProductSpecDetail(TikTokProductSpecDetailSaveReqVO createReqVO) {
        // 插入
        TikTokProductSpecDetailDO productSpecDetail = BeanUtils.toBean(createReqVO, TikTokProductSpecDetailDO.class);
        productSpecDetailMapper.insert(productSpecDetail);
        // 返回
        return productSpecDetail.getId();
    }

    @Override
    public void updateProductSpecDetail(TikTokProductSpecDetailSaveReqVO updateReqVO) {
        // 校验存在
        validateProductSpecDetailExists(updateReqVO.getId());
        // 更新
        TikTokProductSpecDetailDO updateObj = BeanUtils.toBean(updateReqVO, TikTokProductSpecDetailDO.class);
        productSpecDetailMapper.updateById(updateObj);
    }

    @Override
    public void deleteProductSpecDetail(Integer id) {
        // 校验存在
        validateProductSpecDetailExists(id);
        // 删除
        productSpecDetailMapper.deleteById(id);
    }

    private void validateProductSpecDetailExists(Integer id) {
        if (productSpecDetailMapper.selectById(id) == null) {
            throw exception(TikTok_PRODUCT_SPEC_DETAIL_NOT_EXISTS);
        }
    }

    @Override
    public TikTokProductSpecDetailDO getProductSpecDetail(Integer id) {
        return productSpecDetailMapper.selectById(id);
    }

    @Override
    public PageResult<TikTokProductSpecDetailDO> getProductSpecDetailPage(TikTokProductSpecDetailPageReqVO pageReqVO) {
        return productSpecDetailMapper.selectPage(pageReqVO);
    }

}