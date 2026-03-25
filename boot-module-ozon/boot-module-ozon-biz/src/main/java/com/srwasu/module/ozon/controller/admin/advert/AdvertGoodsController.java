package com.srwasu.module.ozon.controller.admin.advert;


import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.module.ozon.dal.dataobject.product.ProductDO;
import com.srwasu.module.ozon.service.advert.IAdvertGoodsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

import static com.srwasu.framework.common.pojo.CommonResult.success;

/**
 * <p>
 * ozon广告关联商品表 前端控制器
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@RestController
@RequestMapping("/ozon/advertGoods")
@Tag(name = "ozon -广告关联商品接口")
@Validated
public class AdvertGoodsController {
    @Resource
    private IAdvertGoodsService advertGoodsService;

    /**
     * 添加商品到广告活动
     *
     * @param advertId   广告活动ID
     * @param productIds 商品ID列表
     * @return 返回添加结果
     */
    @Operation(summary = "添加商品到广告活动")
    @PostMapping("/{advertId}/products")
    public CommonResult<Void> addProductsToAdvert(
            @PathVariable("advertId") Long advertId,
            @Valid @RequestBody List<Long> productIds) {

        advertGoodsService.addProductsToAdvert(advertId, productIds);
        return success(null);
    }

    /**
     * 获取广告关联的商品列表
     *
     * @param advertId 广告活动ID
     * @return 返回商品列表
     */
    @Operation(summary = "获取广告关联的商品列表")
    @GetMapping("/{advertId}/products")
    public CommonResult<List<ProductDO>> getProductsByAdvertId(
            @PathVariable("advertId") Long advertId) {

        List<ProductDO> products = advertGoodsService.getProductsByAdvertId(advertId);
        return success(products);
    }
}
