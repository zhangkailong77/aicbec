package com.srwasu.module.ozon.controller.admin.product;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.mchange.v2.log.FallbackMLog;
import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.module.ozon.controller.admin.product.dto.AddProductDTO;
import com.srwasu.module.ozon.controller.admin.product.dto.UpdateProductDTO;
import com.srwasu.module.ozon.controller.admin.product.vo.ProductAndDetailsVO;
import com.srwasu.module.ozon.controller.admin.product.vo.ProductListVO;
import com.srwasu.module.ozon.controller.admin.product.vo.ProductVO;
import com.srwasu.module.ozon.dal.dataobject.brand.ProductBrandDO;
import com.srwasu.module.ozon.dal.dataobject.category.ProductCategoryDO;
import com.srwasu.module.ozon.dal.dataobject.certificate.ProductCertificateDO;
import com.srwasu.module.ozon.dal.dataobject.detail.ProductDetailDO;
import com.srwasu.module.ozon.dal.dataobject.product.ProductDO;
import com.srwasu.module.ozon.enums.ProductStatusEnum;
import com.srwasu.module.ozon.service.brand.IProductBrandService;
import com.srwasu.module.ozon.service.category.IProductCategoryService;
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
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;

/**
 * @Author: lambyang
 * @CreateTime: 2025-01-10
 * @Description:
 * @Version: 1.0
 */
@Slf4j
@RestController("OzonProductController")
@RequestMapping("/ozon/product")
@Tag(name = "ozon -商品接口")
@Validated
public class ProductController {

    @Autowired
    private IProductService productService;
    @Autowired
    private IProductDetailService productDetailService;
    @Autowired
    private IProductCategoryService categoryService;
    @Autowired
    private IProductBrandService brandService;
    @Autowired
    private IProductCertificateService certificateService;

    @PutMapping()
    @Operation(summary = "添加商品")
    @PermitAll
    public CommonResult<Boolean> insert(@Valid @RequestBody AddProductDTO addProductDTO) {
        return CommonResult.success(productService.insertProduct(addProductDTO));
    }

    @PutMapping("/{detailId}")
    @Operation(summary = "上架商品")
    @PermitAll
    public CommonResult<Boolean> add(@PathVariable("detailId") Long detailId) {
        ProductDetailDO detailDO = new ProductDetailDO();
        detailDO.setId(detailId);
        detailDO.setStatus(SystemConstans.OZON_PRODUCT_SJ);
        return CommonResult.success(productDetailService.updateById(detailDO));
    }

    @PostMapping()
    @Operation(summary = "修改商品")
    @PermitAll
    public CommonResult<Boolean> update(@Valid @RequestBody UpdateProductDTO updateProductDTO) {
        return CommonResult.success(productService.updateProduct(updateProductDTO));
    }

    @GetMapping("/getProductList")
    @Operation(summary = "获取商品列表(简略信息)")
    @PermitAll
    public CommonResult<List<ProductListVO>> getProductList(@RequestParam(value = "query", required = false) String query,
                                                            @RequestParam(value = "storeId", required = false) Long storeId,
                                                            @RequestParam(value = "matchId", required = false) Long matchId) {
        log.info("接收参数 - query: {}, storeId: {}, matchId: {}", query, storeId, matchId);
        List<ProductListVO> listVOS = productService.getProductListByQuery(query, storeId, matchId);
        listVOS.forEach(productListVO -> {
            productListVO.setImg(StringUtil.isNotEmpty(productListVO.getImg()) ? productListVO.getImg().split(",")[0] : "无图");
            ProductCategoryDO categoryVO = categoryService.getById(productListVO.getCategory());
            productListVO.setCategory(ObjectUtil.isNotNull(categoryVO) ? categoryVO.getName() : "未知分类");
        });
        log.info("返回结果 - listVOS: {}", listVOS);
        return CommonResult.success(listVOS);

    }

    @GetMapping()
    @Operation(summary = "获取商品列表(根据传入的状态自定义获取全部/上架/归档商品)")
    @PermitAll
    public CommonResult<List<ProductVO>> list(@RequestParam(value = "status", required = false) Integer status,
                                              @RequestParam(value = "query", required = false) String query,
                                              @RequestParam(value = "storeId", required = false) Long storeId,
                                              @RequestParam(value = "matchId", required = false) Long matchId) {
        log.info("接收参数 - status: {}, query: {}, storeId: {}, matchId: {}", status, query, storeId, matchId);
        List<ProductVO> listVOS = productService.getList(query, storeId, matchId,status);
        listVOS.forEach(productVO -> {
            if (productVO.getCategoryId()!=null){
                ProductCategoryDO categoryVO = categoryService.getById(productVO.getCategoryId());
                productVO.setCategory(categoryVO.getName());
            }
            if (productVO.getBrandId()!=null){
                ProductBrandDO productBrandDO = brandService.getById(productVO.getBrandId());
                productVO.setBrand(productBrandDO.getName());
            }
            if(productVO.getCertificateId()!=null){
                ProductCertificateDO certificateDO = certificateService.getById(productVO.getCertificateId());
                productVO.setCertificate(certificateDO.getName());
            }
        });
        log.info("返回结果 - listVOS: {}", listVOS);
        return CommonResult.success(listVOS);
    }

    @DeleteMapping("/{detailId}")
    @Operation(summary = "下架商品(归档)")
    @PermitAll
    public CommonResult<Boolean> delete(@PathVariable("detailId") Long detailId) {
        ProductDetailDO detailDO = new ProductDetailDO();
        detailDO.setId(detailId);
        detailDO.setStatus(SystemConstans.OZON_PRODUCT_XJ);
        return CommonResult.success(productDetailService.updateById(detailDO));
    }
}
