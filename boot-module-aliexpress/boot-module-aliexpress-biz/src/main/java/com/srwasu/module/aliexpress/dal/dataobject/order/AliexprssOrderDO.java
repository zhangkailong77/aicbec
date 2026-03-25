package com.srwasu.module.aliexpress.dal.dataobject.order;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 速卖通-订单 DO
 *
 * @author BOOT源码
 */
@TableName("aliexpress_order")
@KeySequence("aliexpress_order_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AliexprssOrderDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 订单编号
     */
    private String orderNo;
    /**
     * 数量
     */
    private Integer num;
    /**
     * 卖家主键
     */
    private Long sellerId;
    /**
     * 商品ID
     */
    private Long goodsId;
    /**
     * 总金额
     */
    private BigDecimal amountPrice;
    /**
     * 订单状态 订单状态：0 待付款 1 待发货 2 待收货 3 已完成
     */
    private Integer status;
    /**
     * 邮费
     */
    private BigDecimal freightPrice;
    /**
     * 折扣活动减免
     */
    private BigDecimal discountedPrice;
    /**
     * 实付价
     */
    private BigDecimal actualPrice;
    /**
     * 创建者姓名
     */
    private String createName;

    /**
     * 买家主键
     */
    private Long buyerId;
    /**
     * 付款时间
     */
    private LocalDateTime payTime;
    /**
     * 物流模板ID
     */
    private Long freightTempalteId;


}