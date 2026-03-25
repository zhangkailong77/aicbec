package com.srwasu.module.ozon.controller.admin.brand;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.module.ozon.controller.admin.brand.dto.AddProductBrandDTO;
import com.srwasu.module.ozon.controller.admin.brand.dto.AddProductBrandFileDTO;
import com.srwasu.module.ozon.controller.admin.brand.dto.UpdateProductBrandDTO;
import com.srwasu.module.ozon.controller.admin.brand.vo.ProductBrandFileVO;
import com.srwasu.module.ozon.controller.admin.brand.vo.ProductBrandSelectVO;
import com.srwasu.module.ozon.controller.admin.brand.vo.ProductBrandVO;
import com.srwasu.module.ozon.dal.dataobject.brand.ProductBrandDO;
import com.srwasu.module.ozon.dal.dataobject.product.ProductDO;
import com.srwasu.module.ozon.enums.BrandStatusEnum;
import com.srwasu.module.ozon.service.brand.IProductBrandService;
import com.srwasu.module.ozon.service.product.IProductService;
import com.srwasu.module.ozon.utils.SystemConstans;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.security.PermitAll;
import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.ozon.enums.ErrorCodeConstants.NOT_DEL_BRAND_ERROR;

/**
 * <p>
 * ozon商品品牌表 前端控制器
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@RestController
@RequestMapping("/ozon/productBrand")
@Tag(name = "ozon -品牌接口")
@Validated
public class ProductBrandController {

    @Autowired
    private IProductBrandService productBrandService;
    @Autowired
    private IProductService productService;

    @PutMapping()
    @Operation(summary = "添加品牌信息")
    @PermitAll
    public CommonResult<Boolean> insert(@Valid @RequestBody AddProductBrandDTO addProductBrandDTO) {
        return CommonResult.success(productBrandService.insertProductBrand(addProductBrandDTO));
    }

    @PutMapping("/addFile")
    @Operation(summary = "添加品牌文件")
    @PermitAll
    public CommonResult<Boolean> insertFile(@Valid @RequestBody AddProductBrandFileDTO addProductBrandDTO) {
        ProductBrandDO brandDO = BeanUtil.copyProperties(addProductBrandDTO, ProductBrandDO.class);
        brandDO.setIsFile(SystemConstans.OZON_PERMANENT);
        return CommonResult.success(productBrandService.updateById(brandDO));
    }

    @PostMapping()
    @Operation(summary = "修改品牌信息")
    @PermitAll
    public CommonResult<Boolean> update(@Valid @RequestBody UpdateProductBrandDTO updateProductBrandDTO) {
        return CommonResult.success(productBrandService.updateProductBrand(updateProductBrandDTO));
    }

    @GetMapping("/getBreadList")
    @Operation(summary = "查询品牌下拉框列表")
    @PermitAll
    public CommonResult<List<ProductBrandSelectVO>> getBrandList(@RequestParam("storeId") Long storeId,
                                                                 @RequestParam("matchId") Long matchId) {
        List<ProductBrandSelectVO> productBrandSelectVOS = new ArrayList<>();
        List<ProductBrandDO> brandDOS = productBrandService.list(new LambdaQueryWrapper<ProductBrandDO>().eq(ProductBrandDO::getStoreId, storeId).eq(ProductBrandDO::getMatchId, matchId).eq(ProductBrandDO::getDeleted, SystemConstans.OZON_NOMAL));
        if (CollectionUtil.isNotEmpty(brandDOS)) {
            productBrandSelectVOS = brandDOS.stream().map(brandDO -> BeanUtil.copyProperties(brandDO, ProductBrandSelectVO.class)).collect(Collectors.toList());
        }
        return CommonResult.success(productBrandSelectVOS);
    }

    @GetMapping("/getNoBreadList")
    @Operation(summary = "查询未被添加品牌文件下拉框列表")
    @PermitAll
    public CommonResult<List<ProductBrandSelectVO>> getNoBreadList(@RequestParam("storeId") Long storeId,
                                                                   @RequestParam("matchId") Long matchId) {
        List<ProductBrandSelectVO> productBrandSelectVOS = new ArrayList<>();
        List<ProductBrandDO> brandDOS = productBrandService.list(new LambdaQueryWrapper<ProductBrandDO>().eq(ProductBrandDO::getIsFile, SystemConstans.OZON_NOMAL).eq(ProductBrandDO::getDeleted, SystemConstans.OZON_NOMAL).eq(ProductBrandDO::getStoreId, storeId).eq(ProductBrandDO::getMatchId, matchId));
        if (CollectionUtil.isNotEmpty(brandDOS)) {
            productBrandSelectVOS = brandDOS.stream().map(brandDO -> BeanUtil.copyProperties(brandDO, ProductBrandSelectVO.class)).collect(Collectors.toList());
        }
        return CommonResult.success(productBrandSelectVOS);
    }

    @GetMapping("getBrandIdByCategoryId/{id}")
    @Operation(summary = "根据分类id查询品牌列表")
    @PermitAll
    public CommonResult<List<ProductBrandSelectVO>> getBrandIdByCategoryId(@PathVariable("id") Long id,
                                                                           @RequestParam("storeId") Long storeId,
                                                                           @RequestParam("matchId") Long matchId) {
        List<ProductBrandSelectVO> brandSelectVOS = new ArrayList<>();
        List<ProductBrandDO> brandDOS = productBrandService.list(new LambdaQueryWrapper<ProductBrandDO>().eq(ProductBrandDO::getCategoryId, id).eq(ProductBrandDO::getDeleted, SystemConstans.OZON_NOMAL).eq(ProductBrandDO::getStoreId, storeId).eq(ProductBrandDO::getMatchId, matchId));
        if (CollectionUtil.isNotEmpty(brandDOS)) {
            brandSelectVOS = brandDOS.stream().map(brandDO -> BeanUtil.copyProperties(brandDO, ProductBrandSelectVO.class)).collect(Collectors.toList());
        }
        return CommonResult.success(brandSelectVOS);
    }

    @GetMapping()
    @Operation(summary = "查询品牌列表")
    @PermitAll
    public CommonResult<List<ProductBrandVO>> list(@RequestParam("storeId") Long storeId,
                                                   @RequestParam("matchId") Long matchId) {
        List<ProductBrandVO> brandVOS = new ArrayList<>();
        List<ProductBrandDO> brandDOS = productBrandService.list(new LambdaQueryWrapper<ProductBrandDO>().eq(ProductBrandDO::getStoreId, storeId).eq(ProductBrandDO::getMatchId, matchId).eq(ProductBrandDO::getDeleted, SystemConstans.OZON_NOMAL));
        if (CollectionUtil.isNotEmpty(brandDOS)) {
            brandVOS = brandDOS.stream().map(brandDO -> {
                ProductBrandVO brandVO = BeanUtil.copyProperties(brandDO, ProductBrandVO.class);
                brandVO.setStatus(BrandStatusEnum.getNameFromCode(brandDO.getStatus()));
                return brandVO;
            }).collect(Collectors.toList());
        }
        return CommonResult.success(brandVOS);
    }

    @GetMapping("/getBrandFileList")
    @Operation(summary = "查询品牌文件列表")
    @PermitAll
    public CommonResult<List<ProductBrandFileVO>> getBrandFileList(@RequestParam("storeId") Long storeId,
                                                                   @RequestParam("matchId") Long matchId) {
        List<ProductBrandFileVO> brandFileVOS = new ArrayList<>();
        List<ProductBrandDO> brandDOS = productBrandService.list(new LambdaQueryWrapper<ProductBrandDO>()
                .eq(ProductBrandDO::getIsFile, SystemConstans.OZON_PERMANENT).eq(ProductBrandDO::getStoreId, storeId).eq(ProductBrandDO::getMatchId, matchId).eq(ProductBrandDO::getDeleted, SystemConstans.OZON_NOMAL));
        if (CollectionUtil.isNotEmpty(brandDOS)) {
            brandFileVOS = brandDOS.stream().map(brandDO -> {
                ProductBrandFileVO brandFileVO = BeanUtil.copyProperties(brandDO, ProductBrandFileVO.class);
                brandFileVO.setStatus(BrandStatusEnum.getNameFromCode(brandDO.getStatus()));
                return brandFileVO;
            }).collect(Collectors.toList());
        }
        return CommonResult.success(brandFileVOS);
    }

    @PostMapping("/updateFile")
    @Operation(summary = "修改品牌文件")
    @PermitAll
    public CommonResult<Boolean> updateFile(@Valid @RequestBody AddProductBrandFileDTO addProductBrandDTO) {
        ProductBrandDO brandDO = BeanUtil.copyProperties(addProductBrandDTO, ProductBrandDO.class);
        return CommonResult.success(productBrandService.updateById(brandDO));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除品牌信息")
    @PermitAll
    public CommonResult<Boolean> deleteById(@PathVariable Long id) {
        List<ProductDO> brandDOS = productService.list(new LambdaQueryWrapper<ProductDO>().eq(ProductDO::getBrandId, id));
        if (CollectionUtil.isNotEmpty(brandDOS)) {
            throw exception(NOT_DEL_BRAND_ERROR);
        }
        return CommonResult.success(productBrandService.removeById(id));
    }

    @DeleteMapping("/brandFile/{id}")
    @Operation(summary = "删除品牌文件信息")
    @PermitAll
    public CommonResult<Boolean> brandFile(@PathVariable Long id) {
        return CommonResult.success(productBrandService.updateById(new ProductBrandDO(id, SystemConstans.OZON_PRODUCT_XJ)));
    }

}
