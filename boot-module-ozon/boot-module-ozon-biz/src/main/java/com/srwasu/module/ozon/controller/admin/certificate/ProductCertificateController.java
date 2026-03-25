package com.srwasu.module.ozon.controller.admin.certificate;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.ozon.controller.admin.certificate.dto.AddCertificateDTO;
import com.srwasu.module.ozon.controller.admin.certificate.dto.QueryCertificateDTO;
import com.srwasu.module.ozon.controller.admin.certificate.dto.UpdateCertificateDTO;
import com.srwasu.module.ozon.controller.admin.certificate.vo.CertificateDetailVO;
import com.srwasu.module.ozon.controller.admin.certificate.vo.PageCertificateVO;
import com.srwasu.module.ozon.controller.admin.product.vo.CertificateProductVO;
import com.srwasu.module.ozon.dal.dataobject.certificate.ProductCertificateDO;
import com.srwasu.module.ozon.dal.dataobject.detail.ProductDetailDO;
import com.srwasu.module.ozon.service.certificate.IProductCertificateService;
import com.srwasu.module.ozon.service.detail.IProductDetailService;
import com.srwasu.module.ozon.service.product.IProductService;
import com.srwasu.module.ozon.utils.SystemConstans;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jodd.util.StringUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.security.PermitAll;
import javax.validation.Valid;
import java.util.List;

/**
 * <p>
 * ozon商品证书表 前端控制器
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@RestController
@RequestMapping("/ozon/productCertificate")
@Tag(name = "ozon -证书接口")
@Validated
public class ProductCertificateController {

    @Autowired
    private IProductService productService;
    @Autowired
    private IProductDetailService productDetailService;
    @Autowired
    private IProductCertificateService productCertificateService;

    @PutMapping()
    @Operation(summary = "添加证书")
    @PermitAll
    public CommonResult<Boolean> addCertificate(@Valid @RequestBody AddCertificateDTO addCertificateDTO) {
        ProductCertificateDO productCertificateDO = BeanUtil.copyProperties(addCertificateDTO, ProductCertificateDO.class);
        if (addCertificateDTO.getIsMaxTime().equals(SystemConstans.OZON_PERMANENT) && addCertificateDTO.getEndTime() != null) {
            productCertificateDO.setEndTime(null);
        }
        return CommonResult.success(productCertificateService.saveProductCertificate(productCertificateDO, addCertificateDTO.getProductIds()));
    }

    @GetMapping("/page")
    @Operation(summary = "证书分页列表")
    @PermitAll
    public CommonResult<PageResult<PageCertificateVO>> getProductCerPage(@Valid QueryCertificateDTO queryCertificateDTO) {
        return CommonResult.success(productCertificateService.getProductCertificatePage(queryCertificateDTO));
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据id查询证书详情")
    @PermitAll
    public CommonResult<CertificateDetailVO> getProductCertificate(@PathVariable Long id) {
        return CommonResult.success(productCertificateService.selectCertificateDetailById(id));
    }

    @GetMapping("/getProductByCer/{cerId}")
    @Operation(summary = "获取证书下的商品集")
    @PermitAll
    public CommonResult<List<CertificateProductVO>> getProductByCer(@PathVariable("cerId") Long cerId) {
        return CommonResult.success(productService.getCertificateList(cerId));
    }

    @PostMapping()
    @Operation(summary = "修改证书信息")
    @PermitAll
    public CommonResult<Boolean> updateCertificate(@Valid @RequestBody UpdateCertificateDTO updateCertificateDTO) {
        ProductCertificateDO productCertificateDO = BeanUtil.copyProperties(updateCertificateDTO, ProductCertificateDO.class);
        return CommonResult.success(productCertificateService.updateProductCertificate(productCertificateDO, updateCertificateDTO.getProductIds()));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "根据ID删除证书")
    @PermitAll
    public CommonResult<Boolean> deleteProductCertificate(@PathVariable Long id) {
        //清空已绑定的证书商品
        List<ProductDetailDO> detailDOS = productDetailService.list(new LambdaQueryWrapper<ProductDetailDO>().eq(ProductDetailDO::getCertificateId,id));
        if (CollectionUtil.isNotEmpty(detailDOS)){
            for (ProductDetailDO detailDO : detailDOS) {
                productDetailService.update(new UpdateWrapper<ProductDetailDO>().set("certificate_id",null).eq("id",detailDO.getId()));
            }
        }
        return CommonResult.success(productCertificateService.updateById(new ProductCertificateDO(id,SystemConstans.OZON_PRODUCT_XJ)));
    }

}
