package com.srwasu.module.ozon.service.brand;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.srwasu.module.ozon.controller.admin.brand.dto.AddProductBrandDTO;
import com.srwasu.module.ozon.controller.admin.brand.dto.UpdateProductBrandDTO;
import com.srwasu.module.ozon.dal.dataobject.brand.ProductBrandDO;
import com.srwasu.module.ozon.dal.dataobject.product.ProductDO;
import com.srwasu.module.ozon.dal.mysql.brand.ProductBrandMapper;
import com.srwasu.module.ozon.service.product.IProductService;
import com.srwasu.module.ozon.utils.SystemConstans;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.ozon.enums.ErrorCodeConstants.NOT_UPDATE_BRAND_ERROR;

/**
 * <p>
 * ozon商品品牌表 服务实现类
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@Service("OzonProductBrandService")
public class ProductBrandServiceImpl extends ServiceImpl<ProductBrandMapper, ProductBrandDO> implements IProductBrandService {

    @Resource
    private ProductBrandMapper productBrandMapper;
    @Autowired
    private IProductService productService;

    @Override
    public Boolean insertProductBrand(AddProductBrandDTO addProductBrandDTO) {
        ProductBrandDO productBrandDO = BeanUtil.copyProperties(addProductBrandDTO,ProductBrandDO.class);
        productBrandDO.setStatus(SystemConstans.OZON_NOMAL);
        return productBrandMapper.insert(productBrandDO) > 0;
    }

    @Override
    public Boolean updateProductBrand(UpdateProductBrandDTO updateProductBrandDTO) {
        List<ProductDO> productDOS = productService.list(new LambdaQueryWrapper<ProductDO>().eq(ProductDO::getBrandId,updateProductBrandDTO.getId()));
        if (CollectionUtil.isNotEmpty(productDOS)){
            throw exception(NOT_UPDATE_BRAND_ERROR);
        }
        ProductBrandDO brandDO = BeanUtil.copyProperties(updateProductBrandDTO,ProductBrandDO.class);
        return productBrandMapper.updateById(brandDO)>0;
    }

    @Override
    public Boolean deleteBrandFileById(Long id) {
        UpdateWrapper<ProductBrandDO> updateWrapper = new UpdateWrapper<>();
        updateWrapper.set("file_type",null)
                .set("register_code",null)
                .set("file_desc",null)
                .set("sign_party",null)
                .set("end_time",null)
                .set("comment",null)
                .set("file_url",null)
                .set("is_file", SystemConstans.OZON_NOMAL)
                .eq("id",id);
        return productBrandMapper.update(updateWrapper)>0;
    }
}
