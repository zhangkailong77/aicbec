package com.srwasu.module.b2b.dal.dataobject.companyfactory;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;
import static com.srwasu.framework.common.util.date.DateUtils.TIME_ZONE_DEFAULT;

/**
 * 公司合作厂家 DO
 *
 * @author BOOT源码
 */
@TableName("b2b_company_factory")
@KeySequence("b2b_company_factory_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data

@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompanyFactoryDO   {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * companyId
     */
    private Long comid;
    /**
     * 工厂名
     */
    private String factoryName;
    /**
     * 合同
     */
    private String contract;
    /**
     * 合作年限
     */
    private Integer cooperationYears;
    /**
     * 上年合作金额
     */
    private String cooperationAmount;
    /**
     * 合作工厂供应详细
     */
    private String detail;

    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, timezone = TIME_ZONE_DEFAULT)
    private Date createTime;

}