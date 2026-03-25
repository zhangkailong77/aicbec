package com.srwasu.module.b2b.dal.dataobject.promotion;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * b2b-P4P外贸直通车 DO
 *
 * @author BOOT源码
 */
@TableName("b2b_promotion")
@KeySequence("b2b_promotion_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PromotionDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 应用标题
     */
    private String appTilt;
    /**
     * 自动更新
     */
    private String autoUpdate;
    /**
     * 自动更新规则
     */
    private String autoUpdateRule;
    /**
     * 出价类型
     */
    private String bidType;
    /**
     * 点击抓取流
     */
    private String bitGrabbingFlow;
    /**
     * 类别
     */
    private String category;
    /**
     * 类别ID
     */
    private Integer categoryId;
    /**
     * 点击率
     */
    private Integer clickRate;
    /**
     * 点击量
     */
    private Integer clickVolume;
    /**
     * 公司ID
     */
    private Integer comId;
    /**
     * 每日预算
     */
    private Integer dayBudget;
    /**
     * 每日预算开关
     */
    private String dayBudgetSwitch;
    /**
     * 曝光量
     */
    private Integer exposure;
    /**
     * 扩展匹配
     */
    private String extendedMatch;
    /**
     * 是否采纳
     */
    private String isAdopt;
    /**
     * 是否内部
     */
    private String isInner;
    /**
     * 是否SPU工作台
     */
    private String isSpuWorkBench;
    /**
     * 关键词数量
     */
    private Integer keywordsNum;
    /**
     * 手动竞价
     */
    private String manualBidding;
    /**
     * 营销类型
     */
    private String marketingType;
    /**
     * 多语言
     */
    private String multilingual;
    /**
     * 优化系数
     */
    private String premiumCoefficient;
    /**
     * 产品数量
     */
    private Integer productNum;
    /**
     * 推广关键词ids
     */
    private String promoteKeywordDos;
    /**
     * 推广SPU DOS
     */
    private String promoteSpuDos;
    /**
     * 屏蔽词
     */
    private String shieldingWords;
    /**
     * 智能图片
     */
    private String smartImg;
    /**
     * 智能标题
     */
    private String smartTitle;
    /**
     * 花费
     */
    private Integer spend;
    /**
     * 平均花费
     */
    private Integer spendAvg;
    /**
     * 实际花费
     */
    private Integer spendReality;
    /**
     * SPU范围
     */
    private String spuRange;
    /**
     * 状态
     */
    private String state;
    /**
     * 目标排名
     */
    private String targetRanking;
    /**
     * 标题
     */
    private String title;
    /**
     * 类型
     */
    private String type;

}