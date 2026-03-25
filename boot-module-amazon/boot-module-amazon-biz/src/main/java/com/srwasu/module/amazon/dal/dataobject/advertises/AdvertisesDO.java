package com.srwasu.module.amazon.dal.dataobject.advertises;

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
 * 广告 DO
 *
 * @author BOOT源码
 */
@TableName("amazon_advertises")
@KeySequence("amazon_advertises_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdvertisesDO implements Serializable {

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
     * 广告标题
     */
    private String title;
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
     * 每日预算
     */
    private BigDecimal dailyBudget;
    /**
     * 定位，0自动投放。。。
     */
    private Integer position;
    /**
     * 广告组
     */
    private String groupName;
    /**
     * 默认竞价
     */
    private BigDecimal price;
    /**
     * 关键词
     */
    private String keyword;
    /**
     * 类型,0否定类型
     */
    private Integer type;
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
