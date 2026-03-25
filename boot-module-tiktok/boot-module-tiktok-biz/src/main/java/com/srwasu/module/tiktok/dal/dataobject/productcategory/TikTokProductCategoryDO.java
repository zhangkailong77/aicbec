package com.srwasu.module.tiktok.dal.dataobject.productcategory;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 商品分类 DO
 *
 * @author BOOT源码
 */
@TableName("tiktok_product_category")
@KeySequence("tiktok_product_category_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TikTokProductCategoryDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 分类名称
     */
    private String categoryName;
    /**
     * 创建人姓名;创建人姓名
     */
    private String createName;

}