package com.srwasu.module.b2b.dal.dataobject.order;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * b2b-交易订单 DO
 *
 * @author BOOT源码
 */
@TableName("b2b_order")
@KeySequence("b2b_order_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 卖家id
     */
    private Long sellInfo;
    /**
     * 产品信息
     */
    private Long productId;
    /**
     * 订单金额
     */
    private Double orderMoney;
    /**
     * 出口/运输
     */
    private Integer transFlag;
    /**
     * 状态
     */
    private Integer status;

    private String sellName;
}