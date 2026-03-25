package com.srwasu.module.ozon.service.advert;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.srwasu.module.ozon.dal.dataobject.advert.AdvertGoodsDO;
import com.srwasu.module.ozon.dal.dataobject.product.ProductDO;
import com.srwasu.module.ozon.dal.mysql.advert.AdvertGoodsMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * ozon广告关联商品表 服务实现类
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@Service
public class AdvertGoodsServiceImpl extends ServiceImpl<AdvertGoodsMapper, AdvertGoodsDO> implements IAdvertGoodsService {

    @Resource
    private AdvertGoodsMapper advertGoodsMapper;

    @Override
    public void addProductsToAdvert(Long advertId, List<Long> productIds) {
        if (productIds == null || productIds.isEmpty()) {
            throw new IllegalArgumentException("Product IDs list is empty, cannot add empty list to advert.");
        }

        List<AdvertGoodsDO> advertGoodsList = productIds.stream()
                .map(productId -> AdvertGoodsDO.builder()
                        .advertId(advertId)
                        .productId(productId)
                        .build())
                .collect(Collectors.toList());

        // 添加日志调试
        log.debug("Adding products to advert: advertId={}, productIds={}");

        advertGoodsMapper.insertBatch(advertGoodsList);
    }

    @Override
    public List<ProductDO> getProductsByAdvertId(Long advertId) {
        return advertGoodsMapper.selectProductsByAdvertId(advertId);
    }
}
