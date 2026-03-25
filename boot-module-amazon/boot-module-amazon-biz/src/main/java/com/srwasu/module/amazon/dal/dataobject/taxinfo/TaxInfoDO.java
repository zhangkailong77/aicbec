package com.srwasu.module.amazon.dal.dataobject.taxinfo;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 税务信息 DO
 *
 * @author BOOT源码
 */
@TableName("amazon_tax_info")
@KeySequence("amazon_tax_info_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaxInfoDO implements Serializable {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 是否拥有RFC，1拥有
     */
    private Integer isRfc;
    /**
     * RFC编号
     */
    private String rfcCode;
    /**
     * 用于目的
     */
    private String legalName;
    /**
     * 国家
     */
    private String country;
    /**
     * 省
     */
    private String province;
    /**
     * 城市
     */
    private String city;
    /**
     * 地址
     */
    private String address;
    /**
     * 地址2
     */
    private String address2;
    /**
     * 邮编
     */
    private String postcode;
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
