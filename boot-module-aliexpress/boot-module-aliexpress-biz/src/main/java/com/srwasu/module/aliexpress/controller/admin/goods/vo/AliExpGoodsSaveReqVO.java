package com.srwasu.module.aliexpress.controller.admin.goods.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import org.quartz.SimpleTrigger;

import java.util.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 速卖通-商品新增/修改 Request VO")
@Data
public class AliExpGoodsSaveReqVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "25159")
    private Long id;

    @Schema(description = "商品标题")
    private String title;

    @Schema(description = "商品图片（多个图片）新增修改不传")
    private String img;

    @Schema(description = "计量单位")
    private Integer unit;

    @Schema(description = "销售方式 0 按件出售 1 打包出售", example = "1")
    private Integer saleType;

    @Schema(description = "库存减少方式 0 下单减库存 1 付款减库存", example = "1")
    private Integer inventoryReduceType;

    @Schema(description = "零售价", example = "13872")
    private BigDecimal retailPrice;

    @Schema(description = "库存")
    private Long inventory;

    @Schema(description = "发货期")
    private Integer deliveryDate;

    @Schema(description = "商品视频", example = "https://www.iocoder.cn")
    private String videoUrl;

    @Schema(description = "商品视频封面", example = "https://www.iocoder.cn")
    private String vodeoCoverUrl;

    @Schema(description = "商品描述", example = "你说的对")
    private String description;

    @Schema(description = "重量（kg）")
    private BigDecimal weight;

    @Schema(description = "长宽高")
    private String size;

    @Schema(description = "是否上架 1 是 0 否")
    private Integer putAway;

    @Schema(description = "是否橱窗推荐 1 是 0 否")
    private Integer recommend;

    @Schema(description = "运费模板", example = "4480")
    private Long freightTemplateId;

    @Schema(description = "商品类别")
    private Long category;

    @Schema(description = "销售数量")
    private Long sellNum;

    @Schema(description = "创建者姓名", example = "李四")
    private String createName;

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