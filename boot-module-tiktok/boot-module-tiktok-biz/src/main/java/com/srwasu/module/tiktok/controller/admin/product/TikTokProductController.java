package com.srwasu.module.tiktok.controller.admin.product;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.framework.security.core.LoginUser;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.tiktok.controller.admin.product.vo.TikTokProductPageReqVO;
import com.srwasu.module.tiktok.controller.admin.product.vo.TikTokProductRespVO;
import com.srwasu.module.tiktok.controller.admin.product.vo.TikTokProductSaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.product.TikTokProductDO;
import com.srwasu.module.tiktok.service.product.TikTokProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

import static com.srwasu.framework.common.pojo.CommonResult.success;
import static com.srwasu.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - TikTok -商品")
@RestController
@RequestMapping("/tiktok/product")
@Validated
public class TikTokProductController {

    @Resource
    private TikTokProductService productService;

    @PostMapping("/create")
    @Operation(summary = "TikTok-创建商品")
    @PermitAll
    public CommonResult<Long> createProduct(@Valid @RequestBody TikTokProductSaveReqVO createReqVO) {
        return success(productService.createProduct(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "TikTok-更新商品")
    @PermitAll
    public CommonResult<Boolean> updateProduct(@Valid @RequestBody TikTokProductSaveReqVO updateReqVO) {
        productService.updateProduct(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "TikTok-删除商品")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteProduct(@RequestParam("id") Long id) {
        productService.deleteProduct(id);
        return success(true);
    }

    @GetMapping("/get/{id}")
    @Operation(summary = "TikTok-获得商品")
    @Parameter(name = "id", description = "编号", required = true, example = "1")
    @PermitAll
    public CommonResult<TikTokProductRespVO> getProduct(@PathVariable("id") Long id) {

        return success(productService.getProduct(id));
    }

    @GetMapping("/page")
    @Operation(summary = "TikTok-获得商品分页")
    @PermitAll
    public CommonResult<PageResult<TikTokProductRespVO>> getProductPage(@Valid TikTokProductPageReqVO pageReqVO) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        pageReqVO.setCreator(loginUser.getId().intValue());
        PageResult<TikTokProductDO> pageResult = productService.getProductPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, TikTokProductRespVO.class));
    }
    @GetMapping("/getProductPageByWorkId")
    @Operation(summary = "通过作品id查询作品")
    @PermitAll
    public CommonResult<PageResult<TikTokProductRespVO>> getProductPageByWorkId(@Valid TikTokProductPageReqVO pageReqVO) {
        PageResult<TikTokProductDO> pageResult = productService.getProductPageByWorkId(pageReqVO);
        return success(BeanUtils.toBean(pageResult, TikTokProductRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "TikTok-导出商品 Excel")
    @PreAuthorize("@ss.hasPermission('tiktok:product:export')")
    @OperateLog(type = EXPORT)
    public void exportProductExcel(@Valid TikTokProductPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<TikTokProductDO> list = productService.getProductPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "商品.xls", "数据", TikTokProductRespVO.class,
                        BeanUtils.toBean(list, TikTokProductRespVO.class));
    }

}