package com.srwasu.module.amazon.dal.dataobject.attributes;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.io.Serializable;

/**
 * 商品自定义属性 DO
 *
 * @author BOOT源码
 */
@TableName("amazon_attributes")
@KeySequence("amazon_attributes_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AttributesDO implements Serializable {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 商品id
     */
    private Integer spuId;
    /**
     * 属性名
     */
    private String attribute;
    /**
     * 属性值
     */
    private String attributeValue;
    /**
     * 是否定制，0默认品牌，1定制属性
     */
    private Integer isCustom;

}
