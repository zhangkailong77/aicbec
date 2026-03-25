package com.srwasu.module.aliexpress.dal.dataobject.scores;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.math.BigDecimal;

/**
 * 速卖通发货退货计分 DO
 *
 * @author 管理员账号
 */
@TableName("aliexpress_scores")
@KeySequence("aliexpress_scores_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScoresDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 退货分数0
     */
    private BigDecimal tScore;
    /**
     * 退货分数1
     */
    private BigDecimal tScore1;
    /**
     * 退货分数2
     */
    private BigDecimal tScore2;
    /**
     * 发货分数
     */
    private BigDecimal fScore;
    /**
     * 创建者姓名
     */
    private String createName;
    private Integer teamId;

}