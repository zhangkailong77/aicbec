package com.srwasu.module.tiktok.controller.admin.product.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 商品分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TikTokProductPageReqVO extends PageParam {

    @Schema(description = "商品名称", example = "张三")
    private String productName;

    @Schema(description = "商品分类")
    private String productCategory;

    @Schema(description = "商品品牌")
    private String brand;

    @Schema(description = "保修类型", example = "2")
    private Integer warrantyType;

    @Schema(description = "保修持续时间")
    private Integer warrantyDuration;

    @Schema(description = "商品图片：文件id，根据逗号分隔")
    private String productImages;

    @Schema(description = "商品视频：文件id，根据逗号分隔")
    private String productVideos;

    @Schema(description = "商品描述 富文本编辑器", example = "随便")
    private String description;

    @Schema(description = "商品规格JSON")
    private String specificationJson;

    @Schema(description = "商品重量单位：g、kg")
    private String packageWeightUnit;

    @Schema(description = "商品重量具体值")
    private Integer packageWeightValue;
    @Schema(description = "卖家id", example = "1")
    private Integer sellerId;
    @Schema(description = "商品尺寸：长，宽，高")
    private String dimensions;

    @Schema(description = "交付选项")
    private Integer deliveryOptions;

    @Schema(description = "交付选项自定义值")
    private String deliveryOptionsCustom;

    @Schema(description = "创建人姓名", example = "赵六")
    private String createName;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "创建人姓名", example = "赵六")
    private Integer creator;

    @Schema(description = "直播作品评分表id", example = "1")
    private Integer workGid;
    @Schema(description = "产品属性json", example = "")
    private String attributesJson;
    private BigDecimal price;



}