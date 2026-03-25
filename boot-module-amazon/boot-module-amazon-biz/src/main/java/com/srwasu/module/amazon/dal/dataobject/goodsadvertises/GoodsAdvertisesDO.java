package com.srwasu.module.amazon.dal.dataobject.goodsadvertises;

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
 * 广告_商品关联 DO
 *
 * @author BOOT源码
 */
@TableName("amazon_goods_advertises")
@KeySequence("amazon_goods_advertises_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoodsAdvertisesDO implements Serializable {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 商品名称
     */
    private String goodsTitle;
    /**
     * 商品价格
     */
    private BigDecimal goodsPrice;
    /**
     * 商品图片地址
     */
    private String goodsImg;
    /**
     * 库存
     */
    private Integer goodsStock;
    /**
     * 广告id
     */
    private Integer refAdvertiseId;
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
