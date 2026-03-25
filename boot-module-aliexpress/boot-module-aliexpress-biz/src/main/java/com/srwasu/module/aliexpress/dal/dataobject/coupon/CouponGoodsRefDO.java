package com.srwasu.module.aliexpress.dal.dataobject.coupon;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 速卖通-优惠券-商品关联 DO
 *
 * @author BOOT源码
 */
@TableName("aliexpress_coupon_goods_ref")
@KeySequence("aliexpress_coupon_goods_ref_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CouponGoodsRefDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 商品主键
     */
    private Long goodsId;
    /**
     * 优惠券id
     */
    private Long couponId;
    /**
     * 创建姓名
     */
    private String createName;

}