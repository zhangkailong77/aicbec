package com.srwasu.module.ozon.service.detail;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.srwasu.module.ozon.dal.dataobject.detail.ProductDetailDO;
import com.srwasu.module.ozon.dal.mysql.detail.ProductDetailMapper;
import jodd.util.StringUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@Service
public class ProductDetailServiceImpl extends ServiceImpl<ProductDetailMapper, ProductDetailDO> implements IProductDetailService {

    @Resource
    private ProductDetailMapper productDetailMapper;

    @Override
    public String getFirstImageUrlByProductId(Long productId) {
        String url = "";
        List<ProductDetailDO> detailDOS = productDetailMapper.selectList(new LambdaQueryWrapper<ProductDetailDO>().eq(ProductDetailDO::getProductId, productId));
        if (CollectionUtil.isNotEmpty(detailDOS)) {
            for (ProductDetailDO detailDO : detailDOS) {
                if(StringUtil.isNotEmpty(detailDO.getImgUrl())){
                    String[] imgs = detailDO.getImgUrl().split(",");
                    url = imgs[0];
                    break;
                }
            }
        }
        return url;
    }
}
