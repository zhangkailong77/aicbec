package com.srwasu.module.race.dal.dataobject.counts;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 参赛选手练习时间 DO
 *
 * @author 管理员账号
 */
@TableName("race_counts")
@KeySequence("race_counts_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CountsDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 用户
     */
    private String acount;

}