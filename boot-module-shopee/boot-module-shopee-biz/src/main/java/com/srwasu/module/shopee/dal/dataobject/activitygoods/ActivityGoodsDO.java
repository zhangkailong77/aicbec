package com.srwasu.module.shopee.dal.dataobject.activitygoods;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * shopee促销关联商品 DO
 *
 * @author 管理员账号
 */
@TableName("shopee_activity_goods")
@KeySequence("shopee_activity_goods_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ActivityGoodsDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 折扣活动id
     */
    private Long activityId;
    /**
     * 颜色
     */
    private String color;
    /**
     * 商品名称
     */
    private String goodName;
    /**
     * 原价
     */
    private String actualPrice;
    /**
     * 售价
     */
    private String price;
    /**
     * 折扣
     */
    private String rate;
    /**
     * 库存
     */
    private String amount;
    /**
     * 促销库存
     */
    private String promotionAmount;
    /**
     * 0开启/1关闭
     */
    private Integer flag;
    /**
     * 购买限制flag0无限制1设定限制
     */
    private Integer buyFlag;
    /**
     * 购买限定值
     */
    private Integer buyLimit;
    /**
     * 规格
     */
    private String specifications;
    /**
     * 折扣金额
     */
    private String rateMoney;

    /**
     * url
     */
    private String img;


    private String shippingDays;

    private String mainProduct;

    private String productId;


}