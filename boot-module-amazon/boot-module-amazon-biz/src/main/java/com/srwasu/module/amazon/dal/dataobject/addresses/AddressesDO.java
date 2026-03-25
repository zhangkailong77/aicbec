package com.srwasu.module.amazon.dal.dataobject.addresses;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 地址 DO
 *
 * @author BOOT源码
 */
@TableName("amazon_addresses")
@KeySequence("amazon_addresses_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddressesDO implements Serializable {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 卖家id，关联作用
     */
    private Integer sellerId;
    /**
     * 地址
     */
    private String address;
    /**
     * 详细地址
     */
    private String address2;
    /**
     * 市/城区
     */
    private String city;
    /**
     * 省
     */
    private String province;
    /**
     * 国家
     */
    private String country;
    /**
     * 邮编
     */
    private String postcode;
    /**
     * 电话
     */
    private String telephone;
    /**
     * 地址类型，0公司地址，1亚马逊账单地址，2正式注册公司地址，3退货地址，4发货地址 ，5办公地址
     */
    private Integer type;
    /**
     * 是否使用，0未使用，1默认地址
     */
    private Integer enable;
    /**
     * 退货发送时间，周几，7即是周天
     */
    private Integer deliveryDate;
    /**
     * 说明，0无说明，1我授权承运人在次地址无人时离开包裹
     */
    private Integer instructions;
    /**
     * 地址全名
     */
    private String fullName;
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
