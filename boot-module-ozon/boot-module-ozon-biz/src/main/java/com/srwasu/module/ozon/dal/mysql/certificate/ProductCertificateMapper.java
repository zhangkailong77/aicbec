package com.srwasu.module.ozon.dal.mysql.certificate;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.ozon.controller.admin.certificate.dto.QueryCertificateDTO;
import com.srwasu.module.ozon.dal.dataobject.certificate.ProductCertificateDO;
import com.srwasu.module.ozon.utils.SystemConstans;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * ozon商品证书表 Mapper 接口
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@Mapper
public interface ProductCertificateMapper extends BaseMapperX<ProductCertificateDO> {

    Page<ProductCertificateDO> getProductCertificatePage(IPage page, @Param("dto") QueryCertificateDTO query);

}
