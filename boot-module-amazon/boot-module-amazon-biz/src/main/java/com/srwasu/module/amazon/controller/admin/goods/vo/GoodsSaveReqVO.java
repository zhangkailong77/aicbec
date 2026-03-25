package com.srwasu.module.amazon.controller.admin.goods.vo;

import com.srwasu.module.amazon.controller.admin.attributes.vo.AttributesSaveReqVO;
import com.srwasu.module.amazon.controller.admin.skus.vo.SkusSaveReqVO;
import com.srwasu.module.amazon.controller.admin.spuimages.vo.SpuImagesSaveReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Schema(description = "亚马逊管理后台 - 亚马逊库存商品新增/修改 Request VO")
@Data
public class GoodsSaveReqVO {

    @Schema(description = "商品id", requiredMode = Schema.RequiredMode.REQUIRED, example = "3151")
    private Long id;

    @Schema(description = "商品类别id,关联商品分类表", requiredMode = Schema.RequiredMode.REQUIRED, example = "28840")
//    @NotNull(message = "商品类别id,关联商品分类表不能为空")
    private Long categoryId;

    @Schema(description = "最大售价", example = "23637")
    private BigDecimal maxPrice;

    @Schema(description = "最低售价", example = "10790")
    private BigDecimal minPrice;

    @Schema(description = "运费模板id,关联运费模板表", requiredMode = Schema.RequiredMode.REQUIRED, example = "28753")
//    @NotNull(message = "运费模板id,关联运费模板表不能为空")
    private Integer freightTemplateId;

    @Schema(description = "商品价格", example = "7067")
    private BigDecimal price;

    @Schema(description = "在售状态，1在售，0未在售", example = "1")
    private Integer goodsStatus;

    @Schema(description = "商品名称标题")
    private String title;

    @Schema(description = "库存商品条形码，库存号")
    private String spuNumber;

    @Schema(description = "商品是否删除，0未删除，1删除")
    private Integer isDelete;

    @Schema(description = "购买后发货时间，例如7天内，单位天")
    private Integer deliveryDate;

    @Schema(description = "库存数量")
    private Long stock;

    @Schema(description = "发货类型，0自己发货，1亚马逊发货", requiredMode = Schema.RequiredMode.REQUIRED)
//    @NotNull(message = "发货类型，0自己发货，1亚马逊发货不能为空")
    private Integer agreement;

    @Schema(description = "最大订单量")
    private Integer maxOrderNum;

    @Schema(description = "运费", example = "30157")
    private BigDecimal postPrice;
    @Schema(description = "商品尺寸", example = "30157")
    private String size;
    @Schema(description = "商品重量，单位kg，保留两位小数", example = "0.20")
    private BigDecimal weight;
    @Schema(description = "图片列表", example = "hsadjhasjd")
    private List<SpuImagesSaveReqVO> spuImgsList;

    @Schema(description = "规格列表", example = "sahgdasdh")
    private List<SkusSaveReqVO> ymxSkuList;

    @Schema(description = "自定义属性列表", example = "sahgdasdh")
    private List<AttributesSaveReqVO> spuAttributeList;
    @Schema(description = "卖家id")
    private Integer sellerId;

}
