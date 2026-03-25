package com.srwasu.module.shopee.dal.dataobject.bank;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * shopee-银行账户 DO
 *
 * @author 管理员账号
 */
@TableName("shopee_bank")
@KeySequence("shopee_bank_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BankDO extends BaseDO {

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
     * 账户名称
     */
    private String bankCount;
    /**
     * 银行名称
     */
    private String bankName;
    /**
     * 银行账号
     */
    private String bankNum;
    /**
     * 余额
     */
    private String money;
    /**
     * 是否默认
     */
    private Integer flag;

}