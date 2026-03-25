package com.srwasu.module.race.dal.dataobject.score;

import lombok.*;

import java.math.BigDecimal;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 竞赛成绩 DO
 *
 * @author 管理员账号
 */
@TableName("race_score")
@KeySequence("race_score_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScoreDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 团队id
     */
    private Long teamId;
    /**
     * 选品方案得分
     */
    private BigDecimal score;
    /**
     * 平台操作得分
     */
    private BigDecimal mediaScore;
    /**
     * 总成绩
     */
    private BigDecimal totalScore;

    /**
     * 排名
     */
    @TableField(exist = false)
    private int ranking;

    /**
     * 几等奖
     */
    @TableField(exist = false)
    private String prize;

    /**
     * 竞赛id
     */
    private Integer scheduleId;


    private Integer pdfScore;


}