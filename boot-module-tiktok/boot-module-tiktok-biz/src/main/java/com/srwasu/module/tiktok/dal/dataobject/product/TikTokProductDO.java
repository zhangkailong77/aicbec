package com.srwasu.module.tiktok.dal.dataobject.product;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 商品 DO
 *
 * @author BOOT源码
 */
@TableName("tiktok_product")
@KeySequence("tiktok_product_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TikTokProductDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 商品名称
     */
    private String productName;
    /**
     * 卖家id
     */
    private Integer sellerId;
    /**
     * 商品分类
     */
    private String productCategory;
    /**
     * 商品品牌
     */
    private String brand;
    /**
     * 保修类型
     */
    private Integer warrantyType;
    /**
     * 保修持续时间
     */
    private Integer warrantyDuration;
    /**
     * 商品图片：文件id，根据逗号分隔
     */
    private String productImages;
    /**
     * 商品视频：文件id，根据逗号分隔
     */
    private String productVideos;
    /**
     * 商品描述 富文本编辑器
     */
    private String description;
    /**
     * 商品规格JSON
     */
    private String specificationJson;
    /**
     * 商品重量单位：g、kg
     */
    private String packageWeightUnit;
    /**
     * 商品重量具体值
     */
    private Integer packageWeightValue;
    /**
     * 商品尺寸：长，宽，高
     */
    private String dimensions;
    /**
     * 交付选项
     */
    private Integer deliveryOptions;
    /**
     * 交付选项自定义值
     */
    private String deliveryOptionsCustom;
    /**
     * 创建人姓名
     */
    private String createName;
    private String attributesJson;



}