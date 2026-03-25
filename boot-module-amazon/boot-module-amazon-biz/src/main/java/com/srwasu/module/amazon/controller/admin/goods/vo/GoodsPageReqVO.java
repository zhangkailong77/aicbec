package com.srwasu.module.amazon.controller.admin.goods.vo;

import com.srwasu.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.util.Date;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "亚马逊管理后台 - 亚马逊库存商品分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class GoodsPageReqVO extends PageParam {

    @Schema(description = "商品id", example = "28840")
    private Long id;
    @Schema(description = "商品类别id,关联商品分类表", example = "28840")
    private Long categoryId;

    @Schema(description = "最大售价", example = "23637")
    private BigDecimal maxPrice;

    @Schema(description = "最低售价", example = "10790")
    private BigDecimal minPrice;

    @Schema(description = "运费模板id,关联运费模板表", example = "28753")
    private Integer freightTemplateId;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date[] createTime;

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
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Integer[] deliveryDate;

    @Schema(description = "库存数量")
    private Long stock;

    @Schema(description = "发货类型，0自己发货，1亚马逊发货")
    private Integer agreement;

    @Schema(description = "最大订单量")
    private Integer maxOrderNum;

    @Schema(description = "运费", example = "30157")
    private BigDecimal postPrice;
    @Schema(description = "商品尺寸", example = "30157")
    private String size;
    @Schema(description = "商品重量，单位kg，保留两位小数", example = "0.20")
    private BigDecimal weight;
    @Schema(description = "卖家id")
    private Integer sellerId;

}
