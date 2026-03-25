package com.srwasu.module.b2b.dal.dataobject.companycustomscase;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 公司外贸出口能力--用户案例 DO
 *
 * @author BOOT源码
 */
@TableName("b2b_company_customs_case")
@KeySequence("b2b_company_customs_case_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data

@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompanyCustomsCaseDO  extends BaseDO{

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
     * exportCapacityId
     */
    private Long exportCapacityId;
    /**
     * 客户名称
     */
    private String customerName;
    /**
     * 客户所在国家
     */
    private String country;
    /**
     * 产品名称
     */
    private String productName;
    /**
     * 年交易额
     */
    private String yearAmount;
    /**
     * 合作照片
     */
    private String cooperationImg;
    /**
     * 交易凭证
     */
    private String transactionReceipt;

}