package com.srwasu.module.amazon.dal.dataobject.coupons;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * 优惠券 DO
 *
 * @author BOOT源码
 */
@TableName("amazon_coupons")
@KeySequence("amazon_coupons_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CouponsDO implements Serializable {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 卖家id
     */
    private Integer sellerId;
    /**
     * 优惠券名称
     */
    private String name;
    /**
     * 折扣方式，0是百分比折扣，1是现金折扣
     */
    private Integer discountType;
    /**
     * 折扣面额，百分比折扣null
     */
    private BigDecimal cashDiscount;
    /**
     * 百分比折扣
     */
    private BigDecimal percentDiscount;
    /**
     * 优惠券条件，0只能使用一次，1可使用多次
     */
    private Integer discountCondition;
    /**
     * 预算
     */
    private BigDecimal budget;
    /**
     * 优惠券关键字
     */
    private String keyword;
    /**
     * 优惠全体，0所有卖家，1所有买家，2学术，3家庭用户
     */
    private Integer couponGroup;
    /**
     * 开始时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;
    /**
     * 结束时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;
    /**
     * 创建时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date createTime;
    /**
     * 最后更新时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
   private Date updateTime;
}
