package com.srwasu.module.lazada.controller.admin.product.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - lazada商品 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProductRespVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "4553")
    @ExcelProperty("主键id")
    private Long id;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "商品图片")
    @ExcelProperty("商品图片")
    private String productImg;

    @Schema(description = "商品影片")
    @ExcelProperty("商品影片")
    private String productVideo;

    @Schema(description = "商品标题", example = "王五")
    @ExcelProperty("商品标题")
    private String productName;

    @Schema(description = "类目")
    @ExcelProperty("类目")
    private String productCategory;

    @Schema(description = "商品描述")
    @ExcelProperty("商品描述")
    private String productDescript;

    @Schema(description = "品牌")
    @ExcelProperty("品牌")
    private String brand;

    @Schema(description = "电池容量")
    @ExcelProperty("电池容量")
    private Long batteryCapacity;

    @Schema(description = "电池容量单位")
    @ExcelProperty("电池容量单位")
    private String batteryCapacityUnit;

    @Schema(description = "存储容量")
    @ExcelProperty("存储容量")
    private String storageCapacity;

    @Schema(description = "屏幕尺寸")
    @ExcelProperty("屏幕尺寸")
    private String screenSize;

    @Schema(description = "主相机解析度")
    @ExcelProperty("主相机解析度")
    private String cameraResolution;

    @Schema(description = "保修种类", example = "1")
    @ExcelProperty("保修种类")
    private String warrantyType;

    @Schema(description = "质保期限")
    @ExcelProperty("质保期限")
    private String warrantyPeriod;

    @Schema(description = "状态")
    @ExcelProperty("状态")
    private String iphoneState;

    @Schema(description = "电话型号")
    @ExcelProperty("电话型号")
    private String phoneModel;

    @Schema(description = "RAM")
    @ExcelProperty("RAM")
    private String ram;

    @Schema(description = "SIM卡插口数量")
    @ExcelProperty("SIM卡插口数量")
    private String sim;

    @Schema(description = "镜头数量")
    @ExcelProperty("镜头数量")
    private String numberOfLenses;

    @Schema(description = "电话特点")
    @ExcelProperty("电话特点")
    private String characteristics;

    @Schema(description = "电话种类", example = "2")
    @ExcelProperty("电话种类")
    private String phoneType;

    @Schema(description = "蜂窝")
    @ExcelProperty("蜂窝")
    private String honeycomb;

    @Schema(description = "支援作业系统")
    @ExcelProperty("支援作业系统")
    private String operatingSystem;

    @Schema(description = "充电线种类")
    @ExcelProperty("充电线种类")
    private String chargingCable;

    @Schema(description = "SIM卡种类", example = "2")
    @ExcelProperty("SIM卡种类")
    private String simType;

    @Schema(description = "防爆镜种类", example = "1")
    @ExcelProperty("防爆镜种类")
    private String mirrorsType;

    @Schema(description = "电话壳种类")
    @ExcelProperty("电话壳种类")
    private String phoneCase;

    @Schema(description = "尺寸（长 x 宽 x 高）")
    @ExcelProperty("尺寸（长 x 宽 x 高）")
    private String size;

    @Schema(description = "ROM")
    @ExcelProperty("ROM")
    private String rom;

    @Schema(description = "重量")
    @ExcelProperty("重量")
    private String weight;

    @Schema(description = "包裹尺寸大小")
    @ExcelProperty("包裹尺寸大小")
    private String packageSize;

    @Schema(description = "危险物品0否1是")
    @ExcelProperty("危险物品0否1是")
    private Boolean dangerous;

    @Schema(description = "运费")
    @ExcelProperty("运费")
    private String freight;

    @Schema(description = "预购0否1是")
    @ExcelProperty("预购0否1是")
    private Boolean preorder;

    @Schema(description = "出货天数")
    @ExcelProperty("出货天数")
    private Integer shippingDays;

    @Schema(description = "商品保存状况")
    @ExcelProperty("商品保存状况")
    private String productPreservation;

    @Schema(description = "主商品货号")
    @ExcelProperty("主商品货号")
    private String mainProduct;

    @Schema(description = "信用卡分期付款0否1是")
    @ExcelProperty("信用卡分期付款0否1是")
    private Boolean hirePurchase;

    @Schema(description = "价格", example = "4706")
    @ExcelProperty("价格")
    private BigDecimal price;

    @Schema(description = "商品数量")
    @ExcelProperty("商品数量")
    private Integer commodityNum;

    @Schema(description = "最高购买量")
    @ExcelProperty("最高购买量")
    private String maxNum;

    @Schema(description = "批发")
    @ExcelProperty("批发")
    private String wholesale;

    @Schema(description = "规格")
    @ExcelProperty("规格")
    private String specifications;

    @Schema(description = "规格表")
    @ExcelProperty("规格表")
    private String specificationsDetail;

    @Schema(description = "处理器种类", example = "2")
    @ExcelProperty("处理器种类")
    private String type;

    @Schema(description = "状态0草稿1未上架2已上架", example = "2")
    @ExcelProperty("状态0草稿1未上架2已上架")
    private Integer status;

    @Schema(description = "s_id", example = "361")
    @ExcelProperty("s_id")
    private Long sId;

    @Schema(description = "营销图片")
    @ExcelProperty("营销图片")
    private String productShoperImg;

    @Schema(description = "质保")
    @ExcelProperty("质保")
    private String warrantyPolicy;

    @Schema(description = "属性")
    @ExcelProperty("属性")
    private String attribute;

    private String sellerSku;

    private String storeSku;

    private  BigDecimal specialPrice;

    private  BigDecimal promotionPrice;

}