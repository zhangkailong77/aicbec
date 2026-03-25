package com.srwasu.module.ozon.dal.mysql.product;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.srwasu.module.ozon.controller.admin.product.vo.CertificateProductVO;
import com.srwasu.module.ozon.controller.admin.product.vo.ProductListVO;
import com.srwasu.module.ozon.controller.admin.product.vo.ProductVO;
import com.srwasu.module.ozon.dal.dataobject.product.ProductDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * ozon商品表 Mapper 接口
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@Mapper
public interface OzonProductMapper extends BaseMapper<ProductDO> {

    List<ProductVO> getList(@Param("storeId") Long storeId, @Param("matchId") Long matchId,@Param("status")Integer status, @Param("query") String query);

    List<ProductListVO> getProductListByQuery(@Param("query") String query, @Param("storeId") Long storeId,@Param("matchId") Long matchId);

    List<CertificateProductVO> getCertificateList(@Param("certificateId") Long certificateId);

    List<CertificateProductVO> getAdvertList(@Param("ids") List<Long> ids);
}