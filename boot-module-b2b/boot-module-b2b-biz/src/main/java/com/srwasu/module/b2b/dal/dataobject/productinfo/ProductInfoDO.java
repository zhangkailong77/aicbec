package com.srwasu.module.b2b.dal.dataobject.productinfo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;
import org.apache.ibatis.type.JdbcType;

/**
 * b2b 产品基本信息 DO
 *
 * @author BOOT源码
 */
@TableName("b2b_product_info")
@KeySequence("b2b_product_info_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data

@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductInfoDO   {


    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    /**
     * 最后更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
    /**
     * 创建者，目前使用 SysUser 的 id 编号
     *
     * 使用 String 类型的原因是，未来可能会存在非数值的情况，留好拓展性。
     */
    @TableField(fill = FieldFill.INSERT, jdbcType = JdbcType.VARCHAR)
    private String creator;
    /**
     * 更新者，目前使用 SysUser 的 id 编号
     *
     * 使用 String 类型的原因是，未来可能会存在非数值的情况，留好拓展性。
     */
    @TableField(fill = FieldFill.INSERT_UPDATE, jdbcType = JdbcType.VARCHAR)
    private String updater;

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 产品类目
     */
    private String productCategory;
    /**
     * 产品类型
     */
    private String productType;
    /**
     * 产品名称
     */
    private String productName;
    /**
     * 产品关键词
     */
    private String productKeyword;
    /**
     * 产品分组
     */
    private String productGroup;
    /**
     * 原产地
     */
    private String productOrigin;
    /**
     * 品牌名称
     */
    private String productBrand;
    /**
     * 产品规格--类型
     */
    private String productSpecificationsType;
    /**
     * 产品规格--颜色
     */
    private String productSpecificationsColor;
    /**
     * 产品规格--尺码
     */
    private String productSpecificationsSize;
    /**
     * 产品规格--图片
     */
    private String productSpecificationsImg;
    /**
     * 产品详情描述
     */
    private String productDescription;
    /**
     * 交易信息-价格设置-计量单位
     */
    private String priceUnit;
    /**
     * 交易信息-阶梯价--json格式 key:value
     */
    private String fobPrice;
    /**
     * 按批卖-1批等于
     */
    private Long oneBatchPrice;
    /**
     * 最小起订量
     */
    private Long lessQty;
    /**
     * 交易信息-支付方式
     */
    private String paymentType;
    /**
     * 交易信息-可售数量
     */
    private Long saleNumber;
    /**
     * 交易信息-国家/地区
     */
    private String priceCountry;
    /**
     * 国别化阶梯价 1-直接设置价格 2-基础价加减金额 3-基础价调整比例
     */
    private Integer nationalPricing;
    /**
     * 交易信息 颜色/数量/价格/可用 json格式{}
     */
    private String priceSaleColor;
    /**
     * 金属类型
     */
    private String metalType;
    /**
     * 颜色
     */
    private String color;
    /**
     * 型号
     */
    private String model;
    /**
     * 珠子颜色
     */
    private String beadColor;
    /**
     * 散珠材料
     */
    private String otherColor;
    /**
     * 自定义属性-json格式 key:value
     */
    private String attribute;
    /**
     * 项目直径	项目直径
     */
    private String projectDiameter;
    /**
     * 物流信息-长度
     */
    private String length;
    /**
     * 物流信息-宽度
     */
    private String width;
    /**
     * 物流信息-高度
     */
    private String height;
    /**
     * 每件商品毛重
     */
    private String grossWeight;
    /**
     * 发货期-json格式key value
     */
    private String productDelivery;
    /**
     * 运费模板id
     */
    private Long freightTemplate;
    /**
     * 包装方式
     */
    private String productPackage;
    /**
     * 包装图片
     */
    private String packageImg;
    /**
     * 样品服务设置 0-支持样品服务 1:不支持
     */
    private Integer sampleServiceSettings;
    /**
     * 单次最多索样数量
     */
    private Long maxSearchNumber;
    /**
     * 样品包描述
     */
    private String sampleDescription;
    /**
     * 商品溯源 0:支持溯源 1:不支持
     */
    private Integer productTraceability;
    /**
     * 下游平台
     */
    private String downstreamPlatforms;
    /**
     * 下游平台商品编码
     */
    private String downstreamCode;
    /**
     * 支持定制 0:支持定制 1:不支持
     */
    private Integer supportFlag;
    /**
     * 定制内容 json格式
     */
    private String supportContent;
    /**
     * 私域品服务 0私域产品 1:不支持
     */
    private Integer privateFlag;
    /**
     * 地区偏好--国家地区
     */
    private String targetCountry;
    /**
     * 出口信息状态 0已失效 1审核中 2审核通过 3:待补充资料 4:审核拒绝
     */
    private Integer status;
    /**
     * 营销信息状态-0:草稿 1:审核中 2:审核通过 3:审核不通过
     */
    private Integer marketingStatus;
    /**
     * 产品负责人
     */
    private String productHeadName;
    /**
     * 产品负责人-userid
     */
    private String productHeadId;
    /**
     * 产品分层 0:低分品 1:爆品
     */
    private Integer productLayering;
    /**
     * 产品上架状态 0未上架 1:已上架
     */
    private Integer groundingFlag;
    /**
     * 月曝光量-扩展字段
     */
    private String monthlyExposure;
    /**
     * 运费模板id
     */
    private Long freightId;
    /**
     * 产品市场id
     */
    private Long maketId;
    /**
     * 分组id
     */
    private Long groupId;
    /**
     * 更新人
     */
    @TableField(exist = false)
    private String updateUser;
    /**
     * 创建人
     */
    @TableField(exist = false)
    private String createUser;

    private int deleted;

    private  int priceSet;

    @Schema(description = "国别化阶梯价form表单")
    private  String nationalFloatPrice;




    @Schema(description = "样品单价")
    private BigDecimal SamplePrice;

    private Long productCategoryId;

    @TableField(exist = false)
    @Schema(description = "排序")
    private Boolean sort;

}