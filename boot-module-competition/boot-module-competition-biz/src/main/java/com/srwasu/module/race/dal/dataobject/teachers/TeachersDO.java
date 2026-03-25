package com.srwasu.module.race.dal.dataobject.teachers;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 指导老师表	 DO
 *
 * @author 评委2
 */
@TableName("race_teachers")
@KeySequence("race_teachers_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeachersDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 指导老师姓名
     */
    private String name;
    /**
     * 电话
     */
    private String phone;
    /**
     * 职务
     */
    private String job;
    /**
     * 团队id
     */
    private Integer teamId;

}