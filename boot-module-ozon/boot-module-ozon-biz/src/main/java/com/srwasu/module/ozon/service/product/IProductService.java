package com.srwasu.module.ozon.service.product;

import com.baomidou.mybatisplus.extension.service.IService;
import com.srwasu.module.ozon.controller.admin.product.dto.AddProductDTO;
import com.srwasu.module.ozon.controller.admin.product.dto.UpdateProductDTO;
import com.srwasu.module.ozon.controller.admin.product.vo.CertificateProductVO;
import com.srwasu.module.ozon.controller.admin.product.vo.ProductListVO;
import com.srwasu.module.ozon.controller.admin.product.vo.ProductVO;
import com.srwasu.module.ozon.dal.dataobject.product.ProductDO;

import java.util.List;

/**
 * <p>
 * ozon商品表 服务类
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
public interface IProductService extends IService<ProductDO> {

    /**
     * 商品添加
     * @param addProductDTO
     * @return
     */
    Boolean insertProduct(AddProductDTO addProductDTO);


    /**
     * 商品修改
     * @param updateProductDTO
     * @return
     */
    Boolean updateProduct(UpdateProductDTO updateProductDTO);

    /**
     * 根据证书ID查询所属商品
     * @param id
     * @return
     */
    List<CertificateProductVO> getCertificateList(Long id);

    /**
     * 根据商品IDS查询所属商品
     * @param ids
     * @return
     */
    List<CertificateProductVO> getAdvertList(List<Long> ids);

    /**
     * 条件查询
     * @param query
     * @param storeId
     * @param matchId
     * @return
     */
    List<ProductVO> getList(String query,Long storeId, Long matchId,Integer status);

    /**
     * 根据条件查询列表
     * @param query
     * @return
     */
    List<ProductListVO> getProductListByQuery(String query, Long storeId, Long matchId);

}
