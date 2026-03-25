package com.srwasu.module.tiktok.service.productsku;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.srwasu.framework.mybatis.core.util.MyBatisUtils;
import com.srwasu.module.infra.api.file.FileApi;
import com.srwasu.module.infra.api.file.dto.FileRespDTO;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import com.srwasu.module.tiktok.controller.admin.productsku.vo.*;
import com.srwasu.module.tiktok.dal.dataobject.productsku.TikTokProductSkuDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.tiktok.dal.mysql.productsku.TikTokProductSkuMapper;

import javax.annotation.Resource;

import java.util.List;
import java.util.Objects;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.tiktok.enums.ErrorCodeConstants.*;

/**
 * 商品SKU Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
@Slf4j
public class TikTokProductSkuServiceImpl implements TikTokProductSkuService {

    @Resource
    private TikTokProductSkuMapper productSkuMapper;
    @Resource
    private FileApi fileApi;

    @Override
    public Long createProductSku(TikTokProductSkuSaveReqVO createReqVO) {
        // 插入
        TikTokProductSkuDO productSku = BeanUtils.toBean(createReqVO, TikTokProductSkuDO.class);
        productSkuMapper.insert(productSku);
        // 返回
        return productSku.getId();
    }

    @Override
    public void updateProductSku(TikTokProductSkuSaveReqVO updateReqVO) {
        // 校验存在
        validateProductSkuExists(updateReqVO.getId());
        // 更新
        TikTokProductSkuDO updateObj = BeanUtils.toBean(updateReqVO, TikTokProductSkuDO.class);
        productSkuMapper.updateById(updateObj);
    }

    @Override
    public void deleteProductSku(Long id) {
        // 校验存在
        validateProductSkuExists(id);
        // 删除
        productSkuMapper.deleteById(id);
    }

    private void validateProductSkuExists(Long id) {
        if (productSkuMapper.selectById(id) == null) {
            throw exception(TIKTOK_PRODUCT_SKU_NOT_EXISTS);
        }
    }

    @Override
    public Boolean updateStockById(String skuId, Integer stock) {
        validateProductSkuExists(Long.valueOf(skuId));
        int update = productSkuMapper.update(null, Wrappers.<TikTokProductSkuDO>lambdaUpdate().set(TikTokProductSkuDO::getQuantity, stock).eq(TikTokProductSkuDO::getId, skuId));
        return update > 0;
    }

    @Override
    public PageResult<TikTokProductSkuRespVO> queryProdectSkuPage(TikTokProductSkuPageReqVO pageReqVO) {
        IPage<TikTokProductSkuRespVO> mpPage = MyBatisUtils.buildPage(pageReqVO);
        IPage<TikTokProductSkuRespVO> tikTokProductSkuRespVOIPage = productSkuMapper.queryProdectSkuPage(mpPage, pageReqVO);
        List<TikTokProductSkuRespVO> records = tikTokProductSkuRespVOIPage.getRecords();
        records.forEach(item -> {
            if (StringUtils.isNotEmpty(item.getProductImages())) {
                String[] imgs = item.getProductImages().split(",");
                for (int i = 0; i < imgs.length; i++) {
                    try {
                        FileRespDTO file = fileApi.getFileById(Long.valueOf(imgs[i]));
                        if (Objects.nonNull(file)) {
                            item.setProductFirImgUrl(file.getUrl());
                            break;
                        }
                    } catch (Exception e) {
                        log.error("商品关联图片不存在,商品ID：{}，文件ID：{}", item.getProductId(), imgs[i]);
                    }
                }
            }
        });
        return new PageResult<TikTokProductSkuRespVO>(records, tikTokProductSkuRespVOIPage.getTotal());
    }

    @Override
    public TikTokProductSkuDO getProductSku(Long id) {
        return productSkuMapper.selectById(id);
    }

    @Override
    public PageResult<TikTokProductSkuDO> getProductSkuPage(TikTokProductSkuPageReqVO pageReqVO) {
        return productSkuMapper.selectPage(pageReqVO);
    }

}