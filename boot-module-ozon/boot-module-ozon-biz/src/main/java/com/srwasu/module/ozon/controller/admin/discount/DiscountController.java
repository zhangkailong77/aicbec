package com.srwasu.module.ozon.controller.admin.discount;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.module.ozon.dal.dataobject.discount.DiscountDO;
import com.srwasu.module.ozon.service.discount.DiscountProductService;
import com.srwasu.module.ozon.service.discount.DiscountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.Min;
import java.util.List;

/**
 * @author Pear
 */
@RestController
@RequestMapping("/ozon/discount")
public class DiscountController {

    @Autowired
    private DiscountService discountService;

    @Autowired
    private DiscountProductService IDiscountProductService;

    // 获取促销列表
    // 在后端 Controller 中确保返回格式
    @GetMapping("/list")
    public CommonResult<List<DiscountDO>> getPromotionList(
            @RequestParam(required = false, defaultValue = "all") String tab,
            @RequestParam Long storeId,
            @RequestParam Long matchId) {
        List<DiscountDO> data = discountService.getListByParams(storeId, matchId);
        return CommonResult.success(data);
    }

    // 获取促销详情
    @GetMapping("detail/{id}")
    public CommonResult<DiscountDO> getPromotionDetail(
            @PathVariable @Min(1) Long id,
            @RequestParam Long storeId,
            @RequestParam Long matchId) {
        DiscountDO detail = discountService.getPromotionDetail(id, storeId, matchId);
        return CommonResult.success(detail);
    }


    // 创建促销活动
    @PostMapping
    public CommonResult<DiscountDO> createPromotion(@RequestBody DiscountDO promotion) {

            DiscountDO createdPromotion = discountService.createPromotion(promotion);
            return CommonResult.success(createdPromotion);

    }

    // 添加商品到促销活动
    @PostMapping("/{promotionId}/products")
    public boolean addProductsToPromotion(
            @PathVariable Long promotionId,
            @RequestBody AddProductsRequest request
    ) {
        List<Long> productIds = request.getProductIds();
        return IDiscountProductService.addProductsToPromotion(promotionId, productIds);
    }

    @PutMapping("/{id}")
    public boolean deletePromotion(
            @PathVariable @Min(1) Long id,
            @RequestParam Long storeId,
            @RequestParam Long matchId) {
        return discountService.deletePromotion(id, storeId , matchId );
    }

    @PostMapping("/{promotionId}/products/delete")
    public boolean deleteProductsFromPromotion(
            @PathVariable Long promotionId,
            @RequestBody List<Long> productIds) {
        return IDiscountProductService.deleteProductsFromPromotion(promotionId, productIds);
    }


}
