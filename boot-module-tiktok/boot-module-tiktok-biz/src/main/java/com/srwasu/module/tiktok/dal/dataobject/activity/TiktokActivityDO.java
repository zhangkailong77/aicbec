package com.srwasu.module.tiktok.dal.dataobject.activity;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * tiktok促销活动 DO
 *
 * @author 管理员账号
 */
@TableName("tiktok_activity")
@KeySequence("tiktok_activity_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TiktokActivityDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 活动类型 0产品折扣 1闪购 2买的多省的多 3购买赠礼 4 运费折扣 5优惠券 6 捆绑交易
     */
    private Integer type;

    /**
     * 卖家id
     */
    private Integer sellerId;
    /**
     * 促销活动名称
     */
    private String name;
    /**
     * 开始使用期限
     */
    private LocalDateTime beginTime;
    /**
     * 结束使用期限
     */
    private LocalDateTime endTime;
    /**
     * 折扣类型(折扣活动） 0折扣百分比 1固定价格
     */
    private Integer discountType;
    /**
     * 智能折扣（用于折扣活动） 0未开启 1开启 
     */
    private Integer discountSmartDiscount;
    /**
     * 显示频道(用于闪购) 0是所有频道 1是仅限直播
     */
    private String sanDisplayChannel;
    /**
     * 促销时间类型(闪购使用） 0是立即生效 1是安排时间
     */
    private Integer sanPromotionType;
    /**
     * 持续时间（闪购）分钟数
     */
    private Integer sanDurationTime;
    /**
     * 买多省多一级 ，其中数量和折扣用,分开
     */
    private String buyTier1;
    /**
     * 买多省多二级 ，其中数量和折扣用,分开
     */
    private String buyTier2;
    /**
     * 限制 0无限次 1限制一次
     */
    private Integer useLimit;
    /**
     * (买多省多）预算
     */
    private BigDecimal buyBudget;
    /**
     * 促销时间类型 0是不确定 1是具体时间
     */
    private Integer shippingPromotionType;
    /**
     * 发货地区类型（运费） 0所有区域 1指定区域
     */
    private Integer shippingType;
    /**
     * 发货地址 用,隔开
     */
    private String shippingAreas;
    /**
     * 运费折扣类型 0免运费 1部分折扣
     */
    private Integer shippingDiscountType;
    /**
     * 运费折扣值
     */
    private BigDecimal shippingDiscounts;
    /**
     * 运费折扣标准 0无限制 1最低消费 2最小购买数量
     */
    private Integer shippingCriteria;
    /**
     * 最低消费额
     */
    private BigDecimal shippingMinMoney;
    /**
     * 最低购买数量
     */
    private Integer shippingMinCount;
    /**
     * 适用于类型 0整个商店 1部分产品
     */
    private Integer appliesTo;
    /**
     * 优惠券类型 0常规 1卖家新客户 2 重复客户 3创造者专属 4 聊天券
     */
    private Integer voucherType;
    /**
     * 常规优惠券类型 0普通 1现场互动券
     */
    private Integer voucherInType;
    /**
     * 展示频道 0所有频道 1购物中心
     */
    private Integer voucherChannelType;
    /**
     * 优惠券有效期类型 0是天数 1是具体日期
     */
    private Integer voucherValidityPeriod;
    /**
     * 优惠券开始日期
     */
    private LocalDateTime voucherStartTime;
    /**
     * 优惠券结束日期
     */
    private LocalDateTime voucherEndTime;
    /**
     * 创建者用户名或者ID
     */
    private String voucherCreator;
    /**
     * 捆绑优惠券中最多购买数量，0是无限制，非0就是限制数量
     */
    private Integer voucherMaxCount;

}