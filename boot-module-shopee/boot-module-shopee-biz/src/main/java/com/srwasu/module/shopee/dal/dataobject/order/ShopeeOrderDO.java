package com.srwasu.module.shopee.dal.dataobject.order;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * shopee-订单 DO
 *
 * @author 管理员账号
 */
@TableName("shopee_order")
@KeySequence("shopee_order_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShopeeOrderDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * s_id
     */
    private Long sId;
    /**
     * 订单名称
     */
    private String title;
    /**
     * 购买人
     */
    private String owner;
    /**
     * 金额
     */
    private BigDecimal price;
    /**
     * 银行
     */
    private String bank;
    /**
     * 状态 0待出货 1已发货
     */
    private String status;
    /**
     * 中文状态
     */
    private String statusChinese;
    /**
     * 所有渠道
     */
    private String chanel;
    /**
     * 订单编号
     */
    private String orderNumber;
    /**
     * 打印出货单状态
     */
    private String printFlag;
    /**
     * 申请原因
     */
    private String reason;
    /**
     * 退款金额
     */
    private String refundAmount;
    /**
     * 赔偿金额
     */
    private String compensationAmount;
    /**
     * 申请解决方案
     */
    private String refundType;
    /**
     * 0争议1:接受
     */
    private Integer flag;
    /**
     * 正向物流
     */
    private String logistics;

    private String productImg;

    private String specifications;

}