package com.srwasu.module.ozon.service.product;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.RandomUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.srwasu.module.ozon.controller.admin.product.dto.AddProductDTO;
import com.srwasu.module.ozon.controller.admin.product.dto.AddProductDetailDTO;
import com.srwasu.module.ozon.controller.admin.product.dto.UpdateProductDTO;
import com.srwasu.module.ozon.controller.admin.product.vo.CertificateProductVO;
import com.srwasu.module.ozon.controller.admin.product.vo.ProductListVO;
import com.srwasu.module.ozon.controller.admin.product.vo.ProductVO;
import com.srwasu.module.ozon.dal.dataobject.detail.ProductDetailDO;
import com.srwasu.module.ozon.dal.dataobject.product.ProductDO;
import com.srwasu.module.ozon.dal.mysql.detail.ProductDetailMapper;
import com.srwasu.module.ozon.dal.mysql.product.OzonProductMapper;
import com.srwasu.module.ozon.enums.ProductStatusEnum;
import com.srwasu.module.ozon.service.detail.IProductDetailService;
import com.srwasu.module.ozon.service.order.IOrderService;
import com.srwasu.module.ozon.utils.MatchUtils;
import com.srwasu.module.ozon.utils.SystemConstans;
import jodd.util.StringUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * ozon商品表 服务实现类
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@Service("OzonProductService")
public class ProductServiceImpl extends ServiceImpl<OzonProductMapper, ProductDO> implements IProductService {

    @Resource
    private OzonProductMapper productMapper;
    @Resource
    private ProductDetailMapper productDetailMapper;
    @Resource
    private IOrderService orderService;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean insertProduct(AddProductDTO addProductDTO) {
        //先添加产品
        ProductDO productDO = BeanUtil.copyProperties(addProductDTO, ProductDO.class);
        productDO.setEval(MatchUtils.generateRandom(100));
        productDO.setRating(MatchUtils.generateRandom(100));
        productDO.setContentRating(MatchUtils.generateRandom(100));
        productMapper.insert(productDO);
        if (CollectionUtil.isNotEmpty(addProductDTO.getDetails())) {
            String sku = RandomUtil.randomString(12);
            for (AddProductDetailDTO addProductDetailDTO : addProductDTO.getDetails()) {
                ProductDetailDO detailDO = BeanUtil.copyProperties(addProductDetailDTO, ProductDetailDO.class);
                detailDO.setStatus(SystemConstans.OZON_PRODUCT_SJ);
                detailDO.setProductId(productDO.getId());
                detailDO.setSku(sku);
                detailDO.setStoreId(addProductDTO.getStoreId());
                detailDO.setMatchId(addProductDTO.getMatchId());
                productDetailMapper.insert(detailDO);
            }
            productMapper.updateById(productDO);
        }
        //查询创建商品是否>=5个，是就创建订单
        Long countProductNum = productMapper.selectCount(new LambdaQueryWrapper<ProductDO>().eq(ProductDO::getStoreId,addProductDTO.getStoreId()).eq(ProductDO::getMatchId,addProductDTO.getMatchId()));
        if (countProductNum >= 5){
            //创建订单

        }
        return true;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean updateProduct(UpdateProductDTO updateProductDTO) {
        ProductDO productDO = BeanUtil.copyProperties(updateProductDTO, ProductDO.class);
        ProductDetailDO detailDO = BeanUtil.copyProperties(updateProductDTO, ProductDetailDO.class);
        detailDO.setId(updateProductDTO.getDetailId());
        productMapper.updateById(productDO);
        productDetailMapper.updateById(detailDO);
        return true;
    }

    @Override
    public List<CertificateProductVO> getCertificateList(Long id) {
        List<CertificateProductVO> certificateProductVOS = productMapper.getCertificateList(id);
        certificateProductVOS.forEach(c -> c.setStatus(ProductStatusEnum.getNameFromCode(Integer.valueOf(c.getStatus()))));
        return certificateProductVOS;
    }

    @Override
    public List<CertificateProductVO> getAdvertList(List<Long> ids) {
        List<CertificateProductVO> certificateProductVOS = productMapper.getAdvertList(ids);
        return certificateProductVOS;
    }

    @Override
    public List<ProductVO> getList(String query, Long storeId, Long matchId, Integer status) {
        return productMapper.getList(storeId, matchId, status, query);
    }

    @Override
    public List<ProductListVO> getProductListByQuery(String query, Long storeId, Long matchId) {
        return productMapper.getProductListByQuery(query, storeId, matchId);
    }
}
