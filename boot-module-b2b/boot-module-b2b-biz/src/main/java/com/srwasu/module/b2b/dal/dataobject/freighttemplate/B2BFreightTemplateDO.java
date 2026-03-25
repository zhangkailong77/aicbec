package com.srwasu.module.b2b.dal.dataobject.freighttemplate;

import lombok.*;
import java.util.*;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * b2b-运费模板 DO
 *
 * @author BOOT源码
 */
@TableName("b2b_freight_template")
@KeySequence("b2b_freight_template_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data

@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class B2BFreightTemplateDO  {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 运费模板名称
     */
    private String templeteName;
    /**
     * 选择发货地
     */
    private String shippingLocation;
    /**
     * 发货地邮编
     */
    private String shippingCode;
    /**
     * 解决方案 0:普货解决方案（一件代发专区适用） 1:带电解决方案（一件代发专区适用）2:美容个护解决方案	解决方案
     */
    private String solution;
    /**
     * 运费调整比例
     */
    private String rate;

    private Long creator;

}