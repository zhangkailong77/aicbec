package com.srwasu.module.b2b.dal.dataobject.promotionkeywords;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * b2b-外贸直通车-关键字 DO
 *
 * @author BOOT源码
 */
@TableName("b2b_promotion_keywords")
@KeySequence("b2b_promotion_keywords_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PromotionKeywordsDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;


    /**
     * 点击率
     */
    private Integer clickRate;
    /**
     * 竞争力
     */
    private Integer competitivePower;
    /**
     * 成本
     */
    private Integer cost;
    /**
     * 曝光量
     */
    private Integer exposure;
    /**
     * 热度
     */
    private Integer heat;
    /**
     * 点击数
     */
    private Integer hits;
    /**
     * 关键词
     */
    private String keyword;
    /**
     * 报价
     */
    private Integer offer;
    /**
     * 平均报价
     */
    private Integer offerAvg;
    /**
     * 推广ID
     */
    private Integer promoteId;
    /**
     * 排名
     */
    private Integer ranking;
    /**
     * 平均排名
     */
    private Integer rankingAvg;
    /**
     * 分数
     */
    private Integer score;
    /**
     * SPU数量
     */
    private Integer spuNum;
    /**
     * 状态
     */
    private Integer state;

}