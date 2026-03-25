package com.srwasu.module.aliexpress.controller.admin.goods.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;
import static com.srwasu.framework.common.util.date.DateUtils.TIME_ZONE_DEFAULT;

/**
 * @Author huanx
 * @date 2024/1/16 13:19
 */
@Data
public class AliExpGoodsDetailsVO {

    /**
     * 主键id
     */
    @Schema(description = "主键id")
    private Long id;
    /**
     * 商品标题
     */
    @Schema(description = "商品标题")
    private String title;
    /**
     * 商品图片（多个图片）
     */
    @Schema(description = "主图片")
    private String img;
    /**
     * 计量单位
     */
    @Schema(description = "计量单位")
    private Integer unit;
    /**
     * 销售方式
     */
    @Schema(description = "销售方式")
    private Integer saleType;
    /**
     * 库存减少方式
     */
    @Schema(description = "库存减少方式")
    private Integer inventoryReduceType;
    /**
     * 零售价
     */
    @Schema(description = "零售价")
    private BigDecimal retailPrice;
    /**
     * 库存
     */
    @Schema(description = "库存")
    private Long inventory;
    /**
     * 发货期
     */
    @Schema(description = "发货期")
    private Integer deliveryDate;
    /**
     * 商品视频
     */
    @Schema(description = "商品视频")
    private String videoUrl;
    /**
     * 商品视频封面
     */
    @Schema(description = "商品视频封面")
    private String vodeoCoverUrl;
    /**
     * 商品描述
     */
    @Schema(description = "商品描述")
    private String description;
    /**
     * 重量（kg）
     */
    @Schema(description = "重量（kg）")
    private BigDecimal weight;
    /**
     * 长宽高
     */
    @Schema(description = "长宽高")
    private String size;
    /**
     * 是否上架
     */
    @Schema(description = "是否上架")
    private Integer putAway;
    /**
     * 是否橱窗推荐
     */
    @Schema(description = "是否橱窗推荐")
    private Integer recommend;
    /**
     * 运费模板
     */
    @Schema(description = "运费模板")
    private Long freightTemplateId;
    /**
     * 商品类别
     */
    @Schema(description = "商品类别")
    private Long category;
    /**
     * 销售数量
     */
    @Schema(description = "销售数量")
    private Long sellNum;
    /**
     * 创建者姓名
     */
    @Schema(description = " 创建者姓名")
    private String createName;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, timezone = TIME_ZONE_DEFAULT)
    private String createTime;


    @Schema(description = "商品基本属性")
    private List<AliExpGoodsBasicAttrsVO> basicAttrs = new ArrayList<>();

    @Schema(description = "商品图片列表")
    private List<AliExpGoodsImgsVO> imgs = new ArrayList<>();

    @Schema(description = "商品规格")
    private List<AliExpGoodsSpecsVO> specs = new ArrayList<>();

    @Schema(description = "商品规格详细情况")
    private List<AliExpGoodsSpecsSkuVO> specSkus = new ArrayList<>();

    @Schema(description = "商品规则字段")
    private String goodsSpec;

}
