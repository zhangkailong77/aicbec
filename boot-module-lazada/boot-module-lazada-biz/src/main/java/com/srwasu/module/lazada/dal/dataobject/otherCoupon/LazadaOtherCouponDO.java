package com.srwasu.module.lazada.dal.dataobject.otherCoupon;

import lombok.*;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * Lazada优惠券 DO
 */
@TableName("lazada_other_coupon")
@KeySequence("lazada_coupon_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LazadaOtherCouponDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;

    /**
     * s_id
     */
    private Long sId;

    /**
     * 优惠券类型 0商品 1新买家优惠券 2回购买家优惠券 3商店优惠券
     */
    private Integer type;

    /**
     * 优惠券名称
     */
    private String name;

    /**
     * 优惠码
     */
    private String code;

    /**
     * 优惠券使用开始时间
     */
    private LocalDateTime useBeginTime;

    /**
     * 优惠券使用结束时间
     */
    private LocalDateTime useEndTime;

    /**
     * 奖励类型 0折扣 1shopee回扣
     */
    private Integer rewardType;

    /**
     * 折扣类型 0折扣 1折扣金额
     */
    private Integer reward;

    /**
     * 折扣金额
     */
    private BigDecimal rewardMoney;

    /**
     * 最高优惠金额
     */
    private BigDecimal limitMax;

    /**
     * 最低消费金额
     */
    private BigDecimal limitMin;

    /**
     * 可使用数量
     */
    private Integer count;

    /**
     * 每个买家的最大配额
     */
    private Integer quota;

    /**
     * 优惠券显示设置 0显示全部页面 1不要显示
     */
    private Integer showType;

    /**
     * 关联商品IDs，逗号分隔
     */
    private String couponGoodsIds;

    /**
     * 回购买家过去90天购买2次--90，2
     */
    private String shopParam;

    /**
     * 提早显示优惠券标志
     */
    private String earlyFlag;

    /**
     * 提早显示日期
     */
    private LocalDateTime earlyTime;

}
