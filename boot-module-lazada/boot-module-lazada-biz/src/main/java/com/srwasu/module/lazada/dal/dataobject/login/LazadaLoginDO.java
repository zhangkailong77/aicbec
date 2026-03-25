package com.srwasu.module.lazada.dal.dataobject.login;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * lazada卖家中心登录 DO
 *
 * @author 管理员账号
 */
@TableName("lazada_login")
@KeySequence("lazada_login_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LazadaLoginDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 用户uid
     */
    private Long uid;
    /**
     * 手机号
     */
    private Long phone;
    /**
     * 密码
     */
    private String password;
    /**
     * 竞赛id练习模式没有id
     */
    private Integer scheduleId;
    /**
     * 账户余额
     */
    private Integer money;

}