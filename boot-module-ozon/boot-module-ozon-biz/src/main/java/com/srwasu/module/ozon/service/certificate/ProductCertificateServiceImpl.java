package com.srwasu.module.ozon.service.certificate;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.util.MyBatisUtils;
import com.srwasu.module.ozon.controller.admin.certificate.dto.QueryCertificateDTO;
import com.srwasu.module.ozon.controller.admin.certificate.vo.CertificateDetailVO;
import com.srwasu.module.ozon.controller.admin.certificate.vo.PageCertificateVO;
import com.srwasu.module.ozon.controller.admin.product.vo.CertificateProductVO;
import com.srwasu.module.ozon.dal.dataobject.certificate.CertificateCategoryDO;
import com.srwasu.module.ozon.dal.dataobject.certificate.ProductCertificateDO;
import com.srwasu.module.ozon.dal.dataobject.detail.ProductDetailDO;
import com.srwasu.module.ozon.dal.dataobject.product.ProductDO;
import com.srwasu.module.ozon.dal.mysql.certificate.CertificateCategoryMapper;
import com.srwasu.module.ozon.dal.mysql.certificate.ProductCertificateMapper;
import com.srwasu.module.ozon.dal.mysql.detail.ProductDetailMapper;
import com.srwasu.module.ozon.service.detail.IProductDetailService;
import com.srwasu.module.ozon.service.product.IProductService;
import com.srwasu.module.ozon.utils.SystemConstans;
import jodd.util.StringUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * ozon商品证书表 服务实现类
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@Service
public class ProductCertificateServiceImpl extends ServiceImpl<ProductCertificateMapper, ProductCertificateDO> implements IProductCertificateService {

    @Resource
    private IProductService productService;
    @Resource
    private ICertificateCategoryService certificateCategoryService;
    @Resource
    private ProductCertificateMapper productCertificateMapper;
    @Resource
    private IProductDetailService productDetailService;

    private Map<Long, String> categoryMap;

    @PostConstruct
    public void init() {
        List<CertificateCategoryDO> categoryDOS = certificateCategoryService.list();
        categoryMap = categoryDOS.stream().collect(Collectors.toMap(CertificateCategoryDO::getId, CertificateCategoryDO::getName));
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean saveProductCertificate(ProductCertificateDO productCertificateDO, String productIds) {
        productCertificateDO.setCreateTime(DateUtil.date());
        Integer result = productCertificateMapper.insert(productCertificateDO);
        if (StringUtil.isNotEmpty(productIds)) {
            String[] ids = productIds.split(",");
            List<ProductDetailDO> productDOS = Arrays.asList(ids).stream().map(id -> {
                return new ProductDetailDO(Long.parseLong(id), productCertificateDO.getId(), DateUtil.date());
            }).collect(Collectors.toList());
            productDetailService.updateBatchById(productDOS);
        }
        return result == 0;
    }

    @Override
    public Boolean updateProductCertificate(ProductCertificateDO productCertificateDO, String productIds) {
        Integer result = productCertificateMapper.updateById(productCertificateDO);
        if (StringUtil.isNotEmpty(productIds)) {
            String[] ids = productIds.split(",");
            List<ProductDetailDO> productDOS = Arrays.asList(ids).stream().map(id -> {
                return new ProductDetailDO(Long.parseLong(id), productCertificateDO.getId(), DateUtil.date());
            }).collect(Collectors.toList());
            productDetailService.updateBatchById(productDOS);
        }else {
            //清空已绑定的证书商品
            List<ProductDetailDO> detailDOS = productDetailService.list(new LambdaQueryWrapper<ProductDetailDO>().eq(ProductDetailDO::getCertificateId,productCertificateDO.getId()));
            if (CollectionUtil.isNotEmpty(detailDOS)){
                for (ProductDetailDO detailDO : detailDOS) {
                    productDetailService.update(new UpdateWrapper<ProductDetailDO>().set("certificate_id",null).eq("id",detailDO.getId()));
                }
            }
        }
        return result == 0;
    }

    @Override
    public PageResult<PageCertificateVO> getProductCertificatePage(QueryCertificateDTO queryCertificateDTO) {
        IPage<ProductCertificateDO> mpPage = MyBatisUtils.buildPage(queryCertificateDTO);
        Page<ProductCertificateDO> page = productCertificateMapper.getProductCertificatePage(mpPage, queryCertificateDTO);
        List<ProductCertificateDO> pDOs = page.getRecords();
        List<PageCertificateVO> pageCertificateVOS = new ArrayList<>();
        if (CollectionUtil.isNotEmpty(pDOs)) {
            pageCertificateVOS = pDOs.stream().map(pDO -> {
                PageCertificateVO pageCertificateVO = BeanUtil.copyProperties(pDO, PageCertificateVO.class);
                pageCertificateVO.setStatus("已被批准");
                pageCertificateVO.setType(categoryMap.get(pDO.getTypeId()));
                pageCertificateVO.setStartTime(DateUtil.formatDateTime(pDO.getStartTime()));
                pageCertificateVO.setEndTime(pDO.getIsMaxTime().equals(SystemConstans.OZON_PERMANENT) ? "无期限" : DateUtil.formatDateTime(pDO.getEndTime()));
                return pageCertificateVO;
            }).collect(Collectors.toList());
        }
        return new PageResult<>(pageCertificateVOS, page.getTotal());
    }

    @Override
    public CertificateDetailVO selectCertificateDetailById(Long id) {
        ProductCertificateDO certificateDO = productCertificateMapper.selectById(id);
        CertificateDetailVO certificateDetailVO = BeanUtil.copyProperties(certificateDO, CertificateDetailVO.class);
        certificateDetailVO.setType(categoryMap.get(certificateDO.getTypeId()));
        if (certificateDO.getTypeChildrenId()!=null) {
            certificateDetailVO.setTypeChildren(categoryMap.get(certificateDO.getTypeChildrenId()));
        }
        List<CertificateProductVO> certificateProductVOS = productService.getCertificateList(certificateDO.getId());
        certificateDetailVO.setProductList(certificateProductVOS);
        return certificateDetailVO;
    }
}
