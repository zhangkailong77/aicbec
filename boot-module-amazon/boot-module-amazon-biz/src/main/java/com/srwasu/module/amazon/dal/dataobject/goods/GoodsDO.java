package com.srwasu.module.amazon.dal.dataobject.goods;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 亚马逊库存商品 DO
 *
 * @author BOOT源码
 */
@TableName("amazon_goods")
@KeySequence("amazon_goods_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoodsDO implements Serializable {

    /**
     * 商品id
     */
    @TableId
    private Long id;
    /**
     * 商品类别id,关联商品分类表
     */
    private Long categoryId;
    /**
     * 最大售价
     */
    private BigDecimal maxPrice;
    /**
     * 最低售价
     */
    private BigDecimal minPrice;
    /**
     * 运费模板id,关联运费模板表
     */
    private Integer freightTemplateId;
    /**
     * 商品价格
     */
    private BigDecimal price;
    /**
     * 在售状态，1在售，0未在售
     */
    private Integer goodsStatus;
    /**
     * 商品名称标题
     */
    private String title;
    /**
     * 库存商品条形码，库存号
     */
    private String spuNumber;
    /**
     * 商品是否删除，0未删除，1删除
     */
    private Integer isDelete;
    /**
     * 购买后发货时间，例如7天内，单位天
     */
    private Integer deliveryDate;
    /**
     * 库存数量
     */
    private Long stock;
    /**
     * 发货类型，0自己发货，1亚马逊发货
     */
    private Integer agreement;
    /**
     * 最大订单量
     */
    private Integer maxOrderNum;
    /**
     * 运费
     */
    private BigDecimal postPrice;
    /**
     * 商品尺寸
     */
    private String size;
    /**
     * 商品重量
     */
    private BigDecimal weight;

    /**
     * 卖家id
     */
    private Integer sellerId;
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
