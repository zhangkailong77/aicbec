package com.srwasu.module.race.dal.dataobject.group;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 赛程分组 DO
 *
 * @author 管理员账号
 */
@TableName("race_group")
@KeySequence("race_group_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GroupDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 赛程id
     */
    private Integer sId;
    /**
     * 评委ids
     */
    private String jIds;
    /**
     * 团队ids
     */
    private String tIds;

}