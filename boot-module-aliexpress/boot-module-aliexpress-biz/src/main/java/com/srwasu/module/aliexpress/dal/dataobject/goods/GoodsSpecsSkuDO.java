package com.srwasu.module.aliexpress.dal.dataobject.goods;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 速卖通-商品规格-最小存货单位 DO
 *
 * @author BOOT源码
 */
@TableName("aliexpress_goods_specs_sku")
@KeySequence("aliexpress_goods_specs_sku_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoodsSpecsSkuDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 规格详情
     */
    private String content;
    /**
     * 库存
     */
    private Integer stock;
    /**
     * 原价
     */
    private BigDecimal originalPrice;
    /**
     * 现价
     */
    private BigDecimal currentPrice;
    /**
     * 商品规格主键
     */
    private Long specsId;
    /**
     * 商品主键
     */
    private Long goodsId;
    /**
     * 创建者姓名
     */
    private String createName;

}