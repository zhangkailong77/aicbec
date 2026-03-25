package com.srwasu.module.b2b.controller.admin.productinfo.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - b2b 产品基本信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProductInfoPageReqVO extends PageParam {

    @Schema(description = "产品类目")
    private String productCategory;

    @Schema(description = "产品类型", example = "2")
    private String productType;

    @Schema(description = "产品名称", example = "芋艿")
    private String productName;

    @Schema(description = "产品关键词")
    private String productKeyword;

    @Schema(description = "产品分组")
    private String productGroup;

    @Schema(description = "原产地")
    private String productOrigin;

    @Schema(description = "品牌名称")
    private String productBrand;

    @Schema(description = "产品规格--类型", example = "1")
    private String productSpecificationsType;

    @Schema(description = "产品规格--颜色")
    private String productSpecificationsColor;

    @Schema(description = "产品规格--尺码")
    private String productSpecificationsSize;

    @Schema(description = "产品规格--图片")
    private String productSpecificationsImg;

    @Schema(description = "产品详情描述", example = "随便")
    private String productDescription;

    @Schema(description = "交易信息-价格设置-计量单位")
    private String priceUnit;

    @Schema(description = "交易信息-阶梯价--json格式 key:value", example = "16633")
    private String fobPrice;

    @Schema(description = "按批卖-1批等于", example = "31013")
    private Long oneBatchPrice;

    @Schema(description = "最小起订量")
    private Long lessQty;

    @Schema(description = "交易信息-支付方式", example = "2")
    private String paymentType;

    @Schema(description = "交易信息-可售数量")
    private Long saleNumber;

    @Schema(description = "交易信息-国家/地区")
    private String priceCountry;

    @Schema(description = "国别化阶梯价 1-直接设置价格 2-基础价加减金额 3-基础价调整比例")
    private Integer nationalPricing;

    @Schema(description = "交易信息 颜色/数量/价格/可用 json格式{}")
    private String priceSaleColor;

    @Schema(description = "金属类型", example = "1")
    private String metalType;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "型号")
    private String model;

    @Schema(description = "珠子颜色")
    private String beadColor;

    @Schema(description = "散珠材料")
    private String otherColor;

    @Schema(description = "自定义属性-json格式 key:value")
    private String attribute;

    @Schema(description = "项目直径	项目直径")
    private String projectDiameter;

    @Schema(description = "物流信息-长度")
    private String length;

    @Schema(description = "物流信息-宽度")
    private String width;

    @Schema(description = "物流信息-高度")
    private String height;

    @Schema(description = "每件商品毛重")
    private String grossWeight;

    @Schema(description = "发货期-json格式key value")
    private String productDelivery;

    @Schema(description = "运费模板id")
    private Long freightTemplate;

    @Schema(description = "包装方式")
    private String productPackage;

    @Schema(description = "包装图片")
    private String packageImg;

    @Schema(description = "样品服务设置 0-支持样品服务 1:不支持")
    private Integer sampleServiceSettings;

    @Schema(description = "单次最多索样数量")
    private Long maxSearchNumber;

    @Schema(description = "样品包描述", example = "随便")
    private String sampleDescription;

    @Schema(description = "商品溯源 0:支持溯源 1:不支持")
    private Integer productTraceability;

    @Schema(description = "下游平台")
    private String downstreamPlatforms;

    @Schema(description = "下游平台商品编码")
    private String downstreamCode;

    @Schema(description = "支持定制 0:支持定制 1:不支持")
    private Integer supportFlag;

    @Schema(description = "定制内容 json格式")
    private String supportContent;

    @Schema(description = "私域品服务 0私域产品 1:不支持")
    private Integer privateFlag;

    @Schema(description = "地区偏好--国家地区")
    private String targetCountry;

    @Schema(description = "出口信息状态 0已失效 1审核中 2审核通过 3:待补充资料 4:审核拒绝", example = "1")
    private Integer status;

    @Schema(description = "营销信息状态-0:草稿 1:审核中 2:审核通过 3:审核不通过", example = "2")
    private Integer marketingStatus;

    @Schema(description = "产品负责人", example = "张三")
    private String productHeadName;

    @Schema(description = "产品负责人-userid", example = "32560")
    private String productHeadId;

    @Schema(description = "产品分层 0:低分品 1:爆品")
    private Integer productLayering;

    @Schema(description = "产品上架状态 0未上架 1:已上架")
    private Integer groundingFlag;

    @Schema(description = "月曝光量-扩展字段")
    private String monthlyExposure;

    @Schema(description = "运费模板id", example = "17595")
    private Long freightId;

    @Schema(description = "产品市场id", example = "11480")
    private Long maketId;

    @Schema(description = "分组id", example = "28486")
    private Long groupId;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "更新人")
    private String updateUser;

    @Schema(description = "创建人")
    private String createUser;

    @Schema(description = "价格设置 0-根据数量 1-根据价格")
    private  int priceSet;

    @Schema(description = "国别化阶梯价form表单")
    private  String nationalFloatPrice;

    private Long productCategoryId;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "排序")
    private Boolean sort;

}