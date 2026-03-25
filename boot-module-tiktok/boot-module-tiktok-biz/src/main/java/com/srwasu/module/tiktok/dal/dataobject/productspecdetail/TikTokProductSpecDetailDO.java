package com.srwasu.module.tiktok.dal.dataobject.productspecdetail;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 商品规格详情 DO
 *
 * @author BOOT源码
 */
@TableName("tiktok_product_spec_detail")
@KeySequence("tiktok_product_spec_detail_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TikTokProductSpecDetailDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 规格ID
     */
    private Long specId;
    /**
     * 商品ID
     */
    private Long productId;
    /**
     * 选项名称
     */
    private String optionName;
    /**
     * 选项图片
     */
    private String optionImage;
    /**
     * 创建人姓名
     */
    private String createName;



}