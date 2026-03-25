package com.srwasu.module.amazon.controller.admin.goods.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.srwasu.module.amazon.controller.admin.skus.vo.SkusRespVO;
import com.srwasu.module.amazon.controller.admin.spuimages.vo.SpuImagesRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Schema(description = "亚马逊管理后台 - 亚马逊库存商品 Response VO")
@Data
@ExcelIgnoreUnannotated
public class GoodsRespVO {


    @Schema(description = "卖家公司", example = "u爱深度")
    @ExcelProperty("卖家公司")
    private String companyName;
    @Schema(description = "商品id", requiredMode = Schema.RequiredMode.REQUIRED, example = "3151")
    @ExcelProperty("商品id")
    private Long id;

    @Schema(description = "商品类别id,关联商品分类表", requiredMode = Schema.RequiredMode.REQUIRED, example = "28840")
    @ExcelProperty("商品类别id,关联商品分类表")
    private Long categoryId;

    @Schema(description = "最大售价", example = "23637")
    @ExcelProperty("最大售价")
    private BigDecimal maxPrice;

    @Schema(description = "最低售价", example = "10790")
    @ExcelProperty("最低售价")
    private BigDecimal minPrice;

    @Schema(description = "运费模板id,关联运费模板表", requiredMode = Schema.RequiredMode.REQUIRED, example = "28753")
    @ExcelProperty("运费模板id,关联运费模板表")
    private Integer freightTemplateId;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date createTime;

    @Schema(description = "更新时间")
    @ExcelProperty("更新时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date updateTime;

    @Schema(description = "商品价格", example = "7067")
    @ExcelProperty("商品价格")
    private BigDecimal price;

    @Schema(description = "在售状态，1在售，0未在售", example = "1")
    @ExcelProperty("在售状态，1在售，0未在售")
    private Integer goodsStatus;

    @Schema(description = "商品名称标题")
    @ExcelProperty("商品名称标题")
    private String title;

    @Schema(description = "库存商品条形码，库存号")
    @ExcelProperty("库存商品条形码，库存号")
    private String spuNumber;

    @Schema(description = "商品是否删除，0未删除，1删除")
    @ExcelProperty("商品是否删除，0未删除，1删除")
    private Integer isDelete;

    @Schema(description = "购买后发货时间，例如7天内，单位天")
    @ExcelProperty("购买后发货时间，例如7天内，单位天")
    private Integer deliveryDate;

    @Schema(description = "库存数量")
    @ExcelProperty("库存数量")
    private Long stock;

    @Schema(description = "发货类型，0自己发货，1亚马逊发货", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("发货类型，0自己发货，1亚马逊发货")
    private Integer agreement;

    @Schema(description = "最大订单量")
    @ExcelProperty("最大订单量")
    private Integer maxOrderNum;

    @Schema(description = "运费", example = "30157")
    @ExcelProperty("运费")
    private BigDecimal postPrice;
    @Schema(description = "商品尺寸", example = "30157")
    private String size;
    @Schema(description = "商品重量，单位kg，保留两位小数", example = "0.20")
    private BigDecimal weight;
    @Schema(description = "图片列表", example = "hsadjhasjd")
    private List<SpuImagesRespVO> spuImgsList;

    @Schema(description = "规格列表", example = "sahgdasdh")
    private List<SkusRespVO> ymxSkuList;
    @Schema(description = "卖家id")
    private Integer sellerId;

}
