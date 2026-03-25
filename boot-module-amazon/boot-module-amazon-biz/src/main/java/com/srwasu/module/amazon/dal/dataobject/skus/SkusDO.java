package com.srwasu.module.amazon.dal.dataobject.skus;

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
 * 商品规格 DO
 *
 * @author BOOT源码
 */
@TableName("amazon_skus")
@KeySequence("amazon_skus_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SkusDO implements Serializable {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 库存id
     */
    private Integer goodsId;
    /**
     * 规格,使用,隔开
     */
    private String skuContent;
    /**
     * 规格值,使用,隔开
     */
    private String skuValue;
    /**
     * 库存容量
     */
    private Integer stock;
    /**
     * 价格
     */
    private BigDecimal price;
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
