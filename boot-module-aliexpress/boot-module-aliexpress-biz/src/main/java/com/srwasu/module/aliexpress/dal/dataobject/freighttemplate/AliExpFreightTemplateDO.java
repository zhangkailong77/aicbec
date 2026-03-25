package com.srwasu.module.aliexpress.dal.dataobject.freighttemplate;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 速卖通-物流模板 DO
 *
 * @author BOOT源码
 */
@TableName("aliexpress_freight_template")
@KeySequence("aliexpress_freight_template_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AliExpFreightTemplateDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Integer id;
    private Long teamId;
    /**
     * 物流名称（中文）
     */
    private String expressCnhName;
    /**
     * 物流名称（英文）
     */
    private String expressEngName;
    /**
     * 模板名称
     */
    private String name;
    /**
     * 到达时间类型
     */
    private Integer arrivalTimeType;
    /**
     * 自定义送达时间
     */
    private LocalDateTime arrivalTime;
    /**
     * 运达时间
     */
    private Integer arrivalDay;
    /**
     * 运费设置名称
     */
    private Integer freightTemplateCode;
    /**
     * 运费设置类型
     */
    private Integer freightTemplateType;
    /**
     * 运费金额
     */
    private BigDecimal freightPrice;
    /**
     * 创建人姓名
     */
    private String createName;

    /**
     * 默认
     */
    private Integer isDefault;

}