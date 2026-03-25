package com.srwasu.module.lazada.dal.dataobject.LazadaFreeShipping;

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
@TableName("lazada_free_shipping")
public class LazadaFreeShippingDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 店铺ID
     */
    private Long sId;

    /**
     * 活动名称
     */
    private String name;

    /**
     * 活动时间类型，1=长期有效，2=特定时间段有效
     */
    private Integer validityType;

    /**
     * 活动开始时间
     */
    private LocalDateTime useBeginTime;

    /**
     * 活动结束时间
     */
    private LocalDateTime useEndTime;

    /**
     * 活动预算类型，1=无预算上限，2=有限预算
     */
    private Integer budgetType;

    /**
     * 预算金额
     */
    private Double budgetAmount;

    /**
     * 补贴类型，1=全部包邮，2=部分包邮
     */
    private Integer subsidyType;

    /**
     * 单笔订单最多补贴邮费金额
     */
    private Double maxSubsidy;

    /**
     * 优惠门槛类型，1=满件，2=订单金额达到门槛，3=无门槛
     */
    private Integer thresholdType;

    /**
     * 购买数量大于等于
     */
    private Integer minItems;

    /**
     * 当订单金额大于等于
     */
    private Double minAmount;

    /**
     * 适用范围，1=全部商品，2=部分商品
     */
    private Integer applicableRange;

    /**
     * 配送方式，1=Standard，2=Economy，3=Priority，4=Delivered by Seller
     */
    private Integer deliveryMethod;

    /**
     * 区域，1=所有地区，2=部分区域
     */
    private Integer area;

    /**
     * 创建者
     */
    private String creator;

    /**
     * 更新者
     */
    private String updater;

    /**
     * 是否删除，0=未删除，1=已删除
     */
    @TableLogic
    private Boolean deleted;
    /**
     * 状态 0: 进行中, 1: 暂停
     */
    private Integer status;
}
