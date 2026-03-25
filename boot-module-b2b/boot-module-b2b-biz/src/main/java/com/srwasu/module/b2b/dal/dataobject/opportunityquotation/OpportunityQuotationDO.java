package com.srwasu.module.b2b.dal.dataobject.opportunityquotation;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * b2b -商机-报价单关系 DO
 *
 * @author BOOT源码
 */
@TableName("b2b_opportunity_quotation")
@KeySequence("b2b_opportunity_quotation_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data

@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OpportunityQuotationDO   {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 报价id
     */
    private String rfqPriceQuotationIds;
    /**
     * 商机id
     */
    private Long businessOpportunityId;
    /**
     * 创建时间
     */
    private LocalDateTime createDate;

}