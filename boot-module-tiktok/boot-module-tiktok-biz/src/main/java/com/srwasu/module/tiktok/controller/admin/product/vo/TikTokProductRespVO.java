package com.srwasu.module.tiktok.controller.admin.product.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.srwasu.module.tiktok.controller.admin.productsku.vo.TikTokProductSkuRespVO;
import com.srwasu.module.tiktok.controller.admin.productspec.vo.TikTokProductSpecRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Schema(description = "管理后台 - 商品 Response VO")
@Data
@ExcelIgnoreUnannotated
public class TikTokProductRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "9494")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "商品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("商品名称")
    private String productName;

    @Schema(description = "商品分类", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("商品分类")
    private String  productCategory;
    @Schema(description = "卖家id", example = "1")
    private Integer sellerId;
    @Schema(description = "商品品牌", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("商品品牌")
    private String brand;

    @Schema(description = "保修类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("保修类型")
    private Integer warrantyType;

    @Schema(description = "保修持续时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("保修持续时间")
    private Integer warrantyDuration;

    @Schema(description = "商品图片：文件id，根据逗号分隔", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("商品图片：文件id，根据逗号分隔")
    private String productImages;

    @Schema(description = "商品视频：文件id，根据逗号分隔")
    @ExcelProperty("商品视频：文件id，根据逗号分隔")
    private String productVideos;
    @Schema(description = "产品属性json", example = "")
    private String attributesJson;
    @Schema(description = "商品描述 富文本编辑器", example = "随便")
    @ExcelProperty("商品描述 富文本编辑器")
    private String description;

    @Schema(description = "商品规格JSON")
    @ExcelProperty("商品规格JSON")
    private String specificationJson;

    @Schema(description = "商品重量单位：g、kg")
    @ExcelProperty("商品重量单位：g、kg")
    private String packageWeightUnit;

    @Schema(description = "商品重量具体值")
    @ExcelProperty("商品重量具体值")
    private Integer packageWeightValue;

    @Schema(description = "商品尺寸：长，宽，高")
    @ExcelProperty("商品尺寸：长，宽，高")
    private String dimensions;

    @Schema(description = "交付选项")
    @ExcelProperty("交付选项")
    private Integer deliveryOptions;

    @Schema(description = "交付选项自定义值")
    @ExcelProperty("交付选项自定义值")
    private String deliveryOptionsCustom;


    @Schema(description = "创建人姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @ExcelProperty("创建人姓名")
    private String createName;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "商品图片id数组", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<String> imgList = new ArrayList<>();
    @Schema(description = "商品规格数组", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<TikTokProductSpecRespVO> specList = new ArrayList<>();
    @Schema(description = "商品sku List", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<TikTokProductSkuRespVO> skuList = new ArrayList<>();
    @Schema(description = "价格")
    @ExcelProperty("价格")
    private BigDecimal price;



}