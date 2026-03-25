package com.srwasu.module.race.dal.dataobject.platformscore;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;

/**
 * 平台操作得分 DO
 *
 * @author BOOT源码
 */
@TableName("race_platform_score")
@KeySequence("race_platform_score_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlatformScoreDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 平台类型，0是亚马逊,1是速卖通,2是Shopee,4是Ozon
     */
    private Integer type;
    /**
     * 团队id
     */
    private Integer teamId;
    /**
     * 分数
     */
    private BigDecimal grade;
    private Integer scheduleId;
    private String gradeDetail;

    @Schema(description = "提交状态")
    private Integer status;

    @Schema(description = "图片得分")
    private Double imgGrade;
    @Schema(description = "详情得分")
    private Double detailGrade;
    @Schema(description = "标题得分")
    private Double titleGrade;
    @Schema(description = "是否已评分")
    private Integer evaluated;

}