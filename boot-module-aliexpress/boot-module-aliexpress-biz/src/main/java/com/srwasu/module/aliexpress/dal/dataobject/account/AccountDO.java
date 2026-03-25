package com.srwasu.module.aliexpress.dal.dataobject.account;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 速卖通-银行账户 DO
 *
 * @author BOOT源码
 */
@TableName("aliexpress_account")
@KeySequence("aliexpress_account_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 主键id
     */
    private Long teamId;
    /**
     * sc
     */
    private String swiftCode;
    /**
     * 账户名称
     */
    private String accountName;
    /**
     * 银行账户
     */
    private String bankAccount;
    /**
     * 账户类型 人民币 美元
     */
    private Integer accountType;
    /**
     * 总额
     */
    private BigDecimal totalAmount;
    /**
     * 冻结额度
     */
    private BigDecimal freezeAmount;
    /**
     * 可用额度
     */
    private BigDecimal usableAmount;
    /**
     * 创建人姓名
     */
    private String createName;
    private LocalDateTime createTime;

}