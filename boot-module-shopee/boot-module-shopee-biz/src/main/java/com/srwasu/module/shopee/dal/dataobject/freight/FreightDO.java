package com.srwasu.module.shopee.dal.dataobject.freight;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * shopee-快递 DO
 *
 * @author 管理员账号
 */
@TableName("shopee_freight")
@KeySequence("shopee_freight_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FreightDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * s_id
     */
    private Long sId;
    /**
     * 运费促销名称
     */
    private String name;
    /**
     * 0没有限时1所选的促销期间
     */
    private Integer during;
    /**
     * 这块预算
     */
    private Integer discountBudget;
    /**
     * 渠道
     */
    private String chanel;
    /**
     * 运费json数组
     */
    private String value;

    @Schema(description = "折扣预算开始时间")
    private String beginTime;

    @Schema(description = "折扣预算结束时间")
    private String endTime;

    @Schema(description = "折扣预算value")
    private String discountValue;

    @TableField(exist = false)
    private String status;

}