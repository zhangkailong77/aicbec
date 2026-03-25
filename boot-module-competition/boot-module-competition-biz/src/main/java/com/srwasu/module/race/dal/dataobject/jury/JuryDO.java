package com.srwasu.module.race.dal.dataobject.jury;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 用户-评委关联信息表	 DO
 *
 * @author 评委2
 */
@TableName("race_jury")
@KeySequence("race_jury_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JuryDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 评委id
     */
    private Integer uid;
    /**
     * 公司单位
     */
    private String company;
    /**
     * 职务
     */
    private String job;
    /**
     * 电话
     */
    private String phone;
    /**
     * 所在地
     */
    private String address;



}