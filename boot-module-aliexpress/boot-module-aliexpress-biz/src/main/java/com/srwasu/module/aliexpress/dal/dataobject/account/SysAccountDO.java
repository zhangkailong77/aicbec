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
 * 速卖通-系统账户 DO
 *
 * @author BOOT源码
 */
@TableName("aliexpress_sys_account")
@KeySequence("aliexpress_sys_account_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SysAccountDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 账户类型1 人民币 2美元
     */
    private Integer accountType;
    /**
     * 账户总额
     */
    private BigDecimal totalAmount;
    /**
     * 冻结金额
     */
    private BigDecimal freezeAmount;
    /**
     * 可用金额
     */
    private BigDecimal usableAmount;
    /**
     * 创建者姓名
     */
    private String createName;

}