package com.srwasu.module.shopee.dal.dataobject.login;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 卖家中心登录 DO
 *
 * @author 管理员账号
 */
@TableName("shopee_login")
@KeySequence("shopee_login_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginDO extends BaseDO {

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
     * 队伍id
     */
    private Long teamId;
    /**
     * 手机号
     */
    private Long phone;
    /**
     * 密码
     */
    private String password;

    private Integer scheduleId;

    private Integer money;

}