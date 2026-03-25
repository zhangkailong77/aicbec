package com.srwasu.module.ozon.service.brand;

import com.baomidou.mybatisplus.extension.service.IService;
import com.srwasu.module.ozon.controller.admin.brand.dto.AddProductBrandDTO;
import com.srwasu.module.ozon.controller.admin.brand.dto.UpdateProductBrandDTO;
import com.srwasu.module.ozon.dal.dataobject.brand.ProductBrandDO;

/**
 * <p>
 * ozon商品品牌表 服务类
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
public interface IProductBrandService extends IService<ProductBrandDO> {

    /**
     * 品牌添加
     * @param addProductBrandDTO
     * @return
     */
    Boolean insertProductBrand(AddProductBrandDTO addProductBrandDTO);

    Boolean updateProductBrand(UpdateProductBrandDTO updateProductBrandDTO);

    Boolean deleteBrandFileById(Long id);

}
