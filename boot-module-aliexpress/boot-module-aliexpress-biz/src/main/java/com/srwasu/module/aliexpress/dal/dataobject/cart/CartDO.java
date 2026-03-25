package com.srwasu.module.aliexpress.dal.dataobject.cart;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 速卖通-我的购物车 DO
 *
 * @author BOOT源码
 */
@TableName("aliexpress_cart")
@KeySequence("aliexpress_cart_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CartDO extends BaseDO {

    /**
     * id主键
     */
    @TableId
    private Long id;
    /**
     * 商品主键
     */
    private Long goodsId;
    /**
     * 商品销售价
     */
    private BigDecimal retailPrice;
    /**
     * 商品运费
     */
    private BigDecimal freightPrice;
    /**
     * 创建者姓名
     */
    private String createName;

}