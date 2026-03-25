package com.srwasu.module.b2b.dal.dataobject.keywordsdata;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * b2b-外贸直通车关键字数据 DO
 *
 * @author BOOT源码
 */
@TableName("b2b_keywords_data")
@KeySequence("b2b_keywords_data_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KeywordsDataDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 关键词
     */
    private String keyword;
    /**
     * 搜索次数
     */
    private Integer searchCount;
    /**
     * 购买竞争度
     */
    private Integer purchaseCompetition;
    /**
     * 保留价格
     */
    private BigDecimal reservePrice;
    /**
     * 搜索热度
     */
    private Integer searchHot;
    /**
     * 购买数量
     */
    private Integer buyCount;
    /**
     * 平均价格
     */
    private BigDecimal priceAvg;
    /**
     * SPU标题
     */
    private String spuTitle;
    /**
     * SPU图片
     */
    private String spuImg;
    /**
     * SPU ID
     */
    private String spuId;
    /**
     * 分数
     */
    private Integer score;
    /**
     * 是否推广
     */
    private String inPromote;
    /**
     * 推荐原因
     */
    private String reasons;

}