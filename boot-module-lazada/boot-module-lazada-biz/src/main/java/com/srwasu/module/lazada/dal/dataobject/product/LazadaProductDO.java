package com.srwasu.module.lazada.dal.dataobject.product;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * lazada商品 DO
 *
 * @author 管理员账号
 */
@TableName("lazada_product")
@KeySequence("lazada_product_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LazadaProductDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 商品图片
     */
    private String productImg;
    /**
     * 商品影片
     */
    private String productVideo;
    /**
     * 商品标题
     */
    private String productName;
    /**
     * 类目
     */
    private String productCategory;
    /**
     * 商品描述
     */
    private String productDescript;
    /**
     * 品牌
     */
    private String brand;
    /**
     * 电池容量
     */
    private Long batteryCapacity;
    /**
     * 电池容量单位
     */
    private String batteryCapacityUnit;
    /**
     * 存储容量
     */
    private String storageCapacity;
    /**
     * 屏幕尺寸
     */
    private String screenSize;
    /**
     * 主相机解析度
     */
    private String cameraResolution;
    /**
     * 保修种类
     */
    private String warrantyType;
    /**
     * 质保期限
     */
    private String warrantyPeriod;
    /**
     * 状态
     */
    private String iphoneState;
    /**
     * 电话型号
     */
    private String phoneModel;
    /**
     * RAM
     */
    private String ram;
    /**
     * SIM卡插口数量
     */
    private String sim;
    /**
     * 镜头数量
     */
    private String numberOfLenses;
    /**
     * 电话特点
     */
    private String characteristics;
    /**
     * 电话种类
     */
    private String phoneType;
    /**
     * 蜂窝
     */
    private String honeycomb;
    /**
     * 支援作业系统
     */
    private String operatingSystem;
    /**
     * 充电线种类
     */
    private String chargingCable;
    /**
     * SIM卡种类
     */
    private String simType;
    /**
     * 防爆镜种类
     */
    private String mirrorsType;
    /**
     * 电话壳种类
     */
    private String phoneCase;
    /**
     * 尺寸（长 x 宽 x 高）
     */
    private String size;
    /**
     * ROM
     */
    private String rom;
    /**
     * 重量
     */
    private String weight;
    /**
     * 包裹尺寸大小
     */
    private String packageSize;
    /**
     * 危险物品0否1是
     */
    private Boolean dangerous;
    /**
     * 运费
     */
    private String freight;
    /**
     * 预购0否1是
     */
    private Boolean preorder;
    /**
     * 出货天数
     */
    private Integer shippingDays;
    /**
     * 商品保存状况
     */
    private String productPreservation;
    /**
     * 主商品货号
     */
    private String mainProduct;
    /**
     * 信用卡分期付款0否1是
     */
    private Boolean hirePurchase;
    /**
     * 价格
     */
    private BigDecimal price;
    /**
     * 商品数量
     */
    private Integer commodityNum;
    /**
     * 最高购买量
     */
    private String maxNum;
    /**
     * 批发
     */
    private String wholesale;
    /**
     * 规格
     */
    private String specifications;
    /**
     * 规格表
     */
    private String specificationsDetail;
    /**
     * 处理器种类
     */
    private String type;
    /**
     * 状态0草稿1未上架2已上架
     */
    private Integer status;
    /**
     * s_id
     */
    private Long sId;
    /**
     * 营销图片
     */
    private String productShoperImg;
    /**
     * 质保
     */
    private String warrantyPolicy;
    /**
     * 属性
     */
    private String attribute;

    private String sellerSku;

    private String storeSku;

    private  BigDecimal specialPrice;

    private  BigDecimal promotionPrice;

}