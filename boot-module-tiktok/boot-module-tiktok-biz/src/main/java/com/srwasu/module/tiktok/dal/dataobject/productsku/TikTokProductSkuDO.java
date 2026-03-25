package com.srwasu.module.tiktok.dal.dataobject.productsku;

import lombok.*;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 商品SKU DO
 *
 * @author BOOT源码
 */
@TableName("tiktok_product_sku")
@KeySequence("tiktok_product_sku_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TikTokProductSkuDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 规格选项组合;规格选项组合，多个用,隔开：color,size
     */
    private String specOptions;
    /**
     * 零售价格
     */
    private BigDecimal retailPrice;
    /**
     * 数量
     */
    private Integer quantity;
    /**
     * 关联商品ID
     */
    private Long productId;
    /**
     * 创建人姓名
     */
    private String createName;

    /**
     * 状态;0：草稿（Darf）、1：审核（Reviewing）、2：暂停（Suspended）、3：在售（live）、4：停售（Deactivated）
     */
    private String status;
    /**
     * 卖方SKU
     */
    private String sellerSku;



}