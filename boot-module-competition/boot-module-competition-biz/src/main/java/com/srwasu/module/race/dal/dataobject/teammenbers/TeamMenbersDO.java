package com.srwasu.module.race.dal.dataobject.teammenbers;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 参赛队员团队关联表	 DO
 *
 * @author 评委2
 */
@TableName("race_team_menbers")
@KeySequence("race_team_menbers_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeamMenbersDO extends BaseDO {

    /**
     * 团队id
     */
    @TableId
    private Integer tid;
    /**
     * 参赛人id
     */
    private Integer uid;
    /**
     * 班级
     */
    private String classes;
    /**
     * 手机号
     */
    private String phone;
    /**
     * 姓名昵称
     */
    private String nickname;

    /**
     * 1是队长，0是队员
     */
    private Integer type;

    @TableField(exist = false)

    private String avatar;

}