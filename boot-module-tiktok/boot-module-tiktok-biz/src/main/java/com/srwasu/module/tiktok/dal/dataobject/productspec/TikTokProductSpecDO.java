package com.srwasu.module.tiktok.dal.dataobject.productspec;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 商品规格 DO
 *
 * @author BOOT源码
 */
@TableName("tiktok_product_spec")
@KeySequence("tiktok_product_spec_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TikTokProductSpecDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 规格名称;规格名称
     */
    private String specName;
    /**
     * 是否添加图片;0 否 1 是
     */
    private Boolean addImage;
    /**
     * 关联商品ID
     */
    private Long productId;
    /**
     * 创建人姓名
     */
    private String createName;



}