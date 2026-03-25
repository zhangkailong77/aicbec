package com.srwasu.module.tiktok.dal.dataobject.productimgref;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * TikTok-商品图片关联 DO
 *
 * @author BOOT源码
 */
@TableName("tiktok_product_img_ref")
@KeySequence("tiktok_product_img_ref_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TikTokProductImgRefDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 商品id
     */
    private Long productId;
    /**
     * 文件id
     */
    private Long fileId;
    /**
     * 是否代表图（0否 1是）
     */
    private Boolean isMain;
    /**
     * 创建人姓名
     */
    private String createName;



}