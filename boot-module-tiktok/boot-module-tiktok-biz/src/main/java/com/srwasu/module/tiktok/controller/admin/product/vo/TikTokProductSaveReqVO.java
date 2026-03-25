package com.srwasu.module.tiktok.controller.admin.product.vo;

import com.srwasu.module.tiktok.controller.admin.productsku.vo.TikTokProductSkuSaveReqVO;
import com.srwasu.module.tiktok.controller.admin.productspec.vo.TikTokProductSpecSaveReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.List;

@Schema(description = "管理后台 - 商品新增/修改 Request VO")
@Data
public class TikTokProductSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "9494")
    private Long id;

    @Schema(description = "商品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotEmpty(message = "商品名称不能为空")
    private String productName;

    @Schema(description = "商品分类", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "商品分类不能为空")
    private String productCategory;

    @Schema(description = "商品品牌名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "商品品牌不能为空")
    private String brand;
    @Schema(description = "卖家id", example = "1")
    private Integer sellerId;
    @Schema(description = "保修类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "保修类型不能为空")
    private Integer warrantyType;

    @Schema(description = "保修持续时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "保修持续时间不能为空")
    private Integer warrantyDuration;

    @Schema(description = "商品描述 富文本编辑器", example = "随便")
    private String description;

    @Schema(description = "商品规格JSON")
    private String specificationJson;

    @Schema(description = "商品重量单位：g、kg")
    private String packageWeightUnit;

    @Schema(description = "商品重量具体值")
    private String packageWeightValue;
    @Schema(description = "产品属性json", example = "")
    private String attributesJson;
    @Schema(description = "商品尺寸：长，宽，高")
    private String dimensions;

    @Schema(description = "交付选项")
    private Integer deliveryOptions;

    @Schema(description = "交付选项自定义值")
    private String deliveryOptionsCustom;
    @Schema(description = "商品图片id数组", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<String> imgList;
    @Schema(description = "商品规格数组", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<TikTokProductSpecSaveReqVO> specList;
    @Schema(description = "商品sku List", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<TikTokProductSkuSaveReqVO> skuList;
    private BigDecimal price;

}