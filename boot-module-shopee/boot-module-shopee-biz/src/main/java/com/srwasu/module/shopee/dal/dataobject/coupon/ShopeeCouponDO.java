package com.srwasu.module.shopee.dal.dataobject.coupon;

import com.srwasu.module.shopee.dal.dataobject.activitygoods.ActivityGoodsDO;
import lombok.*;
import java.util.*;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 优惠券 DO
 *
 * @author 管理员账号
 */
@TableName("shopee_coupon")
@KeySequence("shopee_coupon_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShopeeCouponDO extends BaseDO {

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
     * 优惠券类型0商品1新买家优惠券2回购买家优惠券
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
     * 优惠券使用期限
     */
    private String useBeginTime;
    /**
     * 优惠券使用期限
     */
    private String useEndTime;
    /**
     * 奖励类型 0折扣 1shopee回扣
     */
    private Integer rewardType;
    /**
     * 折扣类型 0折扣 1折扣金额
     */
    private Integer reward;
    /**
     * 折扣
     */
    private String rewardMoney;
    /**
     * 最高优惠金额
     */
    private String limitMax;
    /**
     * 最低消费金额
     */
    private String limitMin;
    /**
     * 可使用数量
     */
    private String count;
    /**
     * 每个买家的最大配额
     */
    private String quota;
    /**
     * 优惠券显示设置 0显示全部页面 1不要显示
     */
    private Integer showType;
    /**
     * coupon_goods_ids
     */
    private String couponGoodsIds;
    /**
     * 回购买家过去90天购买2次--90，2
     */
    private String shopParam;
    /**
     * 提早显示优惠券
     */
    private String earlyFlag;
    /**
     * 提早显示日期
     */
    private String earlyTime;

    @TableField(exist = false)

    private List<ActivityGoodsDO> goods;

    @TableField(exist = false)

    private Integer status;
}