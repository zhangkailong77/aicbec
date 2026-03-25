package com.srwasu.module.aliexpress.dal.dataobject.activity;

import lombok.*;

import java.math.BigDecimal;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 速卖通-店铺活动 DO
 *
 * @author BOOT源码
 */
@TableName("aliexpress_activity_goods_ref")
@KeySequence("aliexpress_activity_goods_ref_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ActivityGoodsRefDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 商品id
     */
    private Long goodsId;

    /**
     * 活动id
     */
    private Long activityId;
    /**
     * 创建者姓名
     */
    private String createName;
    /**
     * 商品数量
     */
    private Integer num;
    /**
     * 折扣率
     */
    private BigDecimal discount;

}