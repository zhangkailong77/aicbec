package com.srwasu.module.ozon.service.certificate;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.ozon.controller.admin.certificate.dto.QueryCertificateDTO;
import com.srwasu.module.ozon.controller.admin.certificate.vo.CertificateDetailVO;
import com.srwasu.module.ozon.controller.admin.certificate.vo.PageCertificateVO;
import com.srwasu.module.ozon.dal.dataobject.certificate.ProductCertificateDO;

import java.util.List;

/**
 * <p>
 * ozon商品证书表 服务类
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
public interface IProductCertificateService extends IService<ProductCertificateDO> {

    /**
     * 添加证书信息
     * @param productCertificateDO
     * @param productIds
     * @return
     */
    Boolean saveProductCertificate(ProductCertificateDO productCertificateDO,String productIds);

    /**
     * 修改证书信息
     * @param productCertificateDO
     * @param productIds
     * @return
     */
    Boolean updateProductCertificate(ProductCertificateDO productCertificateDO,String productIds);
    /**
     * 查询证书信息分页列表
     * @param queryCertificateDTO
     * @return
     */
    PageResult<PageCertificateVO> getProductCertificatePage(QueryCertificateDTO queryCertificateDTO);

    /**
     * 根据ID查询证书详情
     * @param id
     * @return
     */
    CertificateDetailVO selectCertificateDetailById(Long id);
}
