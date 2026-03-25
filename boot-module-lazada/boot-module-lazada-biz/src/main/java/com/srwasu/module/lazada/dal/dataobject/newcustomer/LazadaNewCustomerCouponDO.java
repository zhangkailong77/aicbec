package com.srwasu.module.lazada.dal.dataobject.newcustomer;

import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("lazada_newcustomer_coupon")
public class LazadaNewCustomerCouponDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * s_id
     */
    private Long sId;

    /**
     * 优惠券名称
     */
    private String name;

    /**
     * 优惠券使用期限开始时间
     */
    private LocalDateTime useBeginTime;

    /**
     * 优惠券使用期限结束时间
     */
    private LocalDateTime useEndTime;

    /**
     * 优惠卷适用于 1全店商品
     */
    private Integer apply;

    /**
     * 最低消费金额
     */
    private Double limitMin;

    /**
     * 优惠金额
     */
    private Double limitMax;

    /**
     * 单笔订单优惠上限
     */
    private Double maxDiscount;

    /**
     * 可使用数量
     */
    private Integer count;

    /**
     * 每个买家的最大配额
     */
    private Integer quota;

    /**
     * 提早显示优惠券标志
     */
    private String earlyFlag;

    /**
     * 提早显示日期
     */
    private LocalDateTime earlyTime;

    /**
     * 优惠使用类型 1固定时间 2限时使用
     */
    private Integer usageType;

    /**
     * 领取后限时使用天数
     */
    private Integer days;

    /**
     * 领取后限时使用小时
     */
    private Integer hours;

    /**
     * 领取后限时使用分钟
     */
    private Integer minutes;

    /**
     * 创建者
     */
    private String creator;

    /**
     * 更新者
     */
    private String updater;

    /**
     * 是否删除 0未删除 1已删除
     */
    @TableLogic
    private Boolean deleted;
    /**
     * 状态 0: 进行中, 1: 暂停
     */
    private Integer status;
}
