package com.srwasu.module.race.dal.dataobject.worksgrade;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 作品评分表	 DO
 *
 * @author 评委2
 */
@TableName("race_works_grade")
@KeySequence("race_works_grade_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WorksGradeDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 作品id
     */
    private Integer workId;
    /**
     * 作品名
     */
    private String name;
    /**
     * 团队id，团队编号
     */
    private Integer teamId;
    /**
     * 团队名
     */
    private String teamName;
    /**
     * 作品类型，0是文字类型，1是视频类型
     */
    private Integer type;
    /**
     * 分数
     */
    private BigDecimal grade;
    /**
     * 评委id
     */
    private Integer juryId;

    private String url;


    @Schema(description = "得分点", example = "得分点")
    private String gradePoint;

    private Integer pdfScore;
    private String comments;
    private String juryName;
    private String juryPhone;

}