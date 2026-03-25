package com.srwasu.module.tiktok.dal.dataobject.productbundles;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * tiktok产品捆绑包 DO
 *
 * @author 管理员账号
 */
@TableName("tiktok_product_bundles")
@KeySequence("tiktok_product_bundles_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductBundlesDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 卖家id
     */
    private Integer sellerId;
    /**
     * 捆绑包名称
     */
    private String title;
    /**
     * 产品ids
     */
    private String productIds;
    /**
     * 使用状态 0是未启用 1启用
     */
    private Integer status;

}