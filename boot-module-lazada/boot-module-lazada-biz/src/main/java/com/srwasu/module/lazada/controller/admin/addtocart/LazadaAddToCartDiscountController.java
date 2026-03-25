package com.srwasu.module.lazada.controller.admin.addtocart;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.module.lazada.controller.admin.addtocart.vo.*;
import com.srwasu.module.lazada.dal.dataobject.addtocart.LazadaAddToCartDiscountDO;
import com.srwasu.module.lazada.service.addtocart.LazadaAddToCartDiscountService;
import com.srwasu.module.lazada.utils.LazadaUserUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

import static com.srwasu.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - lazada加购优惠")
@RestController
@RequestMapping("/lazada/addtocart-discount")
@Validated
public class LazadaAddToCartDiscountController {

    @Resource
    private LazadaAddToCartDiscountService addToCartDiscountService;

    @Resource
    private LazadaUserUtil userUtil;

    @PostMapping("/create")
    @Operation(summary = "创建lazada加购优惠")
    public CommonResult<Long> createAddToCartDiscount(@Valid @RequestBody AddToCartDiscountSaveReqVO createReqVO) {
        createReqVO.setSId(userUtil.getSid());
        return success(addToCartDiscountService.createAddToCartDiscount(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新lazada加购优惠")
    public CommonResult<Boolean> updateAddToCartDiscount(@Valid @RequestBody AddToCartDiscountSaveReqVO updateReqVO) {
        addToCartDiscountService.updateAddToCartDiscount(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除lazada加购优惠")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteAddToCartDiscount(@RequestParam("id") Long id) {
        addToCartDiscountService.deleteAddToCartDiscount(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得lazada加购优惠")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<AddToCartDiscountRespVO> getAddToCartDiscount(@RequestParam("id") Long id) {
        LazadaAddToCartDiscountDO discount = addToCartDiscountService.getAddToCartDiscount(id);
        return success(BeanUtils.toBean(discount, AddToCartDiscountRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得lazada加购优惠分页")
    public CommonResult<PageResult<AddToCartDiscountRespVO>> getAddToCartDiscountPage(@Valid AddToCartDiscountPageReqVO pageReqVO) {
        pageReqVO.setSId(userUtil.getSid());
        PageResult<LazadaAddToCartDiscountDO> pageResult = addToCartDiscountService.getAddToCartDiscountPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AddToCartDiscountRespVO.class));
    }
}
