package com.srwasu.module.amazon.dal.dataobject.freighttemplate;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 运费模板 DO
 *
 * @author BOOT源码
 */
@TableName("amazon_freight_template")
@KeySequence("amazon_freight_template_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FreightTemplateDO implements Serializable {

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
     * 标题名
     */
    private String title;
    /**
     * 发货地
     */
    private String placeOfDelivery;
    /**
     * 邮编
     */
    private String placeOfDeliveryCode;
    /**
     * 支持物流方式，1快递，2空运快箱，3海运快箱
     */
    private Integer supportLogisticsMode;
    /**
     * 解决方案,1普货解决方案，2带电解决方案，3美容个护解决方案，4眼镜解决方案，5自定义方案
     */
    private Integer solution;
    /**
     * 是否带电,2带电，1普货
     */
    private Integer light;
    /**
     * 运费调整比例
     */
    private Integer rate;
    /**
     * 优选跨境直采
     */
    private String optimizationDirectMining;
    /**
     * 优选行业专线
     */
    private String optimizationDedicatedLine;
    /**
     * 标准跨境直采
     */
    private String standardDirectMining;
    /**
     * 标准行业专线
     */
    private String standardDedicatedLine;
    /**
     * 经济跨境直采
     */
    private String economicsDirectMining;
    /**
     * 经济行业专线
     */
    private String economicsDedicatedLine;
    /**
     * 小包跨境直采
     */
    private String smallBagDirectMining;
    /**
     * 小包行业专线
     */
    private String smallBagDedicatedLine;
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
