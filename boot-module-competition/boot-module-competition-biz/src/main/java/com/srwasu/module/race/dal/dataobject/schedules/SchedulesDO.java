package com.srwasu.module.race.dal.dataobject.schedules;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 赛程 DO
 *
 * @author 评委2
 */
@TableName("race_schedules")
@KeySequence("race_schedules_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SchedulesDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 赛事名称
     */
    private String name;
    /**
     * 赛事类型，0是全国预选赛，1是总决赛
     */
    private Integer type;
    /**
     * 开始时间
     */
    private LocalDateTime startTime;
    /**
     * 结束时间
     */
    private LocalDateTime endTime;
    /**
     * 评审开始时间
     */
    private LocalDateTime pstartTime;
    /**
     * 评审结束时间
     */
    private LocalDateTime pendTime;
    /**
     * 团队ids, 使用,隔开
     */
    private String teamIds;
    /**
     * 评委ids , 使用,隔开
     */
    private String juryIds;

    /**
     * 省份
     */
    private String province;
    private Integer groupCount;
}