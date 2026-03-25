package com.srwasu.module.amazon.dal.dataobject.freighttemplatecarrier;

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
 * 运费模板承运商 DO
 *
 * @author BOOT源码
 */
@TableName("amazon_freight_template_carrier")
@KeySequence("amazon_freight_template_carrier_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FreightTemplateCarrierDO implements Serializable {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 模板id
     */
    private Integer freightTemplateId;
    /**
     * 服务类型,1仓到们 DPV
     */
    private Integer type;
    /**
     * 详细配置
     */
    private String detailConfig;
    /**
     * 承运商
     */
    private String carrier;
    /**
     * 发往国家,用,隔开
     */
    private String country;
    /**
     * 计费类型
     */
    private String chargeType;
    /**
     * 收费细则，运费比例
     */
    private BigDecimal chargingRulesProportion;
    /**
     * 送货时间最早
     */
    private Integer deliveryTimeMin;
    /**
     * 送货时间最晚
     */
    private Integer deliveryTimeMax;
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
