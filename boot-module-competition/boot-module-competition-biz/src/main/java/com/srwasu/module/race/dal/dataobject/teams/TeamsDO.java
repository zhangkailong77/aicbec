package com.srwasu.module.race.dal.dataobject.teams;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 竞赛单元团队 DO
 *
 * @author 评委2
 */
@TableName("race_teams")
@KeySequence("race_teams_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeamsDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * t团队名字
     */
    private String name;
    /**
     * 学校名称
     */
    private String school;
    /**
     * 所属省份
     */
    private String province;

    /**
     *  学历
     */
    private String degree;


}