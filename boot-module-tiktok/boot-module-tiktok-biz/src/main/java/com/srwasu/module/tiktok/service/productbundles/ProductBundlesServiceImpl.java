package com.srwasu.module.tiktok.service.productbundles;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.util.MyBatisUtils;
import com.srwasu.module.tiktok.controller.admin.productbundles.vo.ProductBundlesPageReqVO;
import com.srwasu.module.tiktok.controller.admin.productbundles.vo.ProductBundlesRespVO;
import com.srwasu.module.tiktok.controller.admin.productbundles.vo.ProductBundlesSaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.product.TikTokProductDO;
import com.srwasu.module.tiktok.dal.dataobject.productbundles.ProductBundlesDO;
import com.srwasu.module.tiktok.dal.mysql.product.TikTokProductMapper;
import com.srwasu.module.tiktok.dal.mysql.productbundles.ProductBundlesMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.tiktok.enums.ErrorCodeConstants.PRODUCT_BUNDLES_NOT_EXISTS;

/**
 * tiktok产品捆绑包 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class ProductBundlesServiceImpl implements ProductBundlesService {

    @Resource
    private ProductBundlesMapper productBundlesMapper;
    @Resource
    private TikTokProductMapper tikTokProductMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createProductBundles(ProductBundlesSaveReqVO createReqVO) {
        // 插入
        ProductBundlesDO productBundles = BeanUtils.toBean(createReqVO, ProductBundlesDO.class);
        productBundlesMapper.insert(productBundles);
        // 返回
        return productBundles.getId();
    }

    @Override
    public void updateProductBundles(ProductBundlesSaveReqVO updateReqVO) {
        // 校验存在
        validateProductBundlesExists(updateReqVO.getId());
        // 更新
        ProductBundlesDO updateObj = BeanUtils.toBean(updateReqVO, ProductBundlesDO.class);
        productBundlesMapper.updateById(updateObj);
    }

    @Override
    public void deleteProductBundles(Long id) {
        // 校验存在
        validateProductBundlesExists(id);
        // 删除
        productBundlesMapper.deleteById(id);
    }

    private void validateProductBundlesExists(Long id) {
        if (productBundlesMapper.selectById(id) == null) {
            throw exception(PRODUCT_BUNDLES_NOT_EXISTS);
        }
    }

    @Override

    public ProductBundlesRespVO getProductBundles(Long id) {
        ProductBundlesRespVO productBundlesRespVO = BeanUtils.toBean(productBundlesMapper.selectById(id), ProductBundlesRespVO.class);
        String productIds = productBundlesRespVO.getProductIds();
        List<String> ids = Arrays.stream(productIds.split(",")).collect(Collectors.toList());
        List<TikTokProductDO> tikTokProductDOList = tikTokProductMapper.selectList(new LambdaQueryWrapperX<TikTokProductDO>().in(TikTokProductDO::getId, ids));
        productBundlesRespVO.setTikTokProductDOList(tikTokProductDOList);
        return productBundlesRespVO;
    }

    @Override
    public PageResult<ProductBundlesRespVO> getProductBundlesPage(ProductBundlesPageReqVO pageReqVO) {
        PageResult<ProductBundlesDO> pageResult = productBundlesMapper.selectPage(pageReqVO);
        List<ProductBundlesRespVO> collect = pageResult.getList().stream().map(productBundlesDO -> {
            ProductBundlesRespVO productBundlesRespVO = BeanUtils.toBean(productBundlesDO, ProductBundlesRespVO.class);
            String productIds = productBundlesRespVO.getProductIds();
            List<String> ids = Arrays.stream(productIds.split(",")).collect(Collectors.toList());
            List<TikTokProductDO> tikTokProductDOList = tikTokProductMapper.selectList(new LambdaQueryWrapperX<TikTokProductDO>().in(TikTokProductDO::getId, ids));
            productBundlesRespVO.setTikTokProductDOList(tikTokProductDOList);
            return productBundlesRespVO;
        }).collect(Collectors.toList());
        IPage<ProductBundlesRespVO> mpPage = MyBatisUtils.buildPage(pageReqVO);
        mpPage.setRecords(collect);
        mpPage.setTotal(pageResult.getTotal());
        // 转换返回
        return new PageResult<>(mpPage.getRecords(), mpPage.getTotal());
    }

}