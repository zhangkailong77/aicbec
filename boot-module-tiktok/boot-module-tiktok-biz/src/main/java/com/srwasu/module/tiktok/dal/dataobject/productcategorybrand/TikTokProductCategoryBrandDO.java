package com.srwasu.module.tiktok.dal.dataobject.productcategorybrand;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 商品分类品牌 DO
 *
 * @author BOOT源码
 */
@TableName("tiktok_product_category_brand")
@KeySequence("tiktok_product_category_brand_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TikTokProductCategoryBrandDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 分类ID
     */
    private String categoryId;
    /**
     * 品牌名称
     */
    private String brandName;
    /**
     * 创建人姓名
     */
    private String createName;


}