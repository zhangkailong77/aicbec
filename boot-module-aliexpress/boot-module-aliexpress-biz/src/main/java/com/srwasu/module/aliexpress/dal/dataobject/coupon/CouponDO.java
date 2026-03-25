package com.srwasu.module.aliexpress.dal.dataobject.coupon;

import lombok.*;

import java.math.BigDecimal;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 速卖通-店铺优惠券 DO
 *
 * @author BOOT源码
 */
@TableName("aliexpress_coupon")
@KeySequence("aliexpress_coupon_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CouponDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 队伍id
     */
    private Long teamId;
    /**
     * 活动名称
     */
    private String name;
    /**
     * 优惠券活动类型
     */
    private Integer type;
    /**
     * 使用范围
     */
    private Integer useRange;
    /**
     * 开始时间
     */
    private LocalDateTime activeBeginTime;
    /**
     * 结束时间
     */
    private LocalDateTime activeEndTime;
    /**
     * 领取条件
     */
    private Integer receiveCondition;
    /**
     * 面额
     */
    private BigDecimal quota;
    /**
     * 限领/人
     */
    private Integer astrict;
    /**
     * 总数量
     */
    private Integer total;
    /**
     * 使用条件类型
     */
    private Integer useConditionType;
    /**
     * 订单金额
     */
    private BigDecimal orderAmount;
    /**
     * 使用时间类型
     */
    private Integer useTimeType;
    /**
     * 有限天数
     */
    private Integer useDays;
    /**
     * 有效期开始时间
     */
    private LocalDateTime validBeginTime;
    /**
     * 有效结束时间
     */
    private LocalDateTime validEndTime;
    /**
     * 创建者姓名
     */
    private String createName;
    /**
     * 当前状态
     */
    private Integer status;


}