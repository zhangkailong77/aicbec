package com.srwasu.module.aliexpress.dal.dataobject.activity;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 速卖通-店铺活动 DO
 *
 * @author BOOT源码
 */
@TableName("aliexpress_activity")
@KeySequence("aliexpress_activity_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ActivityDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 队伍ID
     */

    private Long teamId;
    /**
     * 活动名称
     */
    @TableField(value = "`name`")
    private String name;
    /**
     * 店铺活动类型
     */
    private Integer type;
    /**
     * 开始时间
     */
    private LocalDateTime activeBeginTime;
    /**
     * 结束时间
     */
    private LocalDateTime activeEndTime;
    /**
     * 折扣率
     */
    private BigDecimal discount;
    /**
     * 活动商品类型 全店铺满立减 商品满立减
     */
    private Integer activeGoodsType;
    /**
     * 满减条件 1多梯度满减 2单层级满减
     */
    @TableField(value = "`condition`")
    private Integer condition;
    /**
     * 梯度一满减价
     */
    private BigDecimal firActualPrice;
    /**
     * 梯度一减免价
     */
    private BigDecimal firDiscountPrice;
    /**
     * 梯度一满减价
     */
    private BigDecimal secActualPrice;
    /**
     * 梯度二减免价
     */
    private BigDecimal secDiscountPrice;
    /**
     * 梯度三满减价
     */
    private BigDecimal thiActualPrice;
    /**
     * 梯度三减免价
     */
    private BigDecimal thiDiscountPrice;
    /**
     * 创建者姓名
     */
    private String createName;
    /**
     * 状态 0 未开始 1 进行中 2 已结束
     */
    private Integer status;

}