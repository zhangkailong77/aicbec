package com.srwasu.module.tiktok.dal.dataobject.vouchersetting;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.math.BigDecimal;

/**
 * tiktok优惠券设置 DO
 *
 * @author 管理员账号
 */
@TableName("tiktok_voucher_setting")
@KeySequence("tiktok_voucher_setting_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VoucherSettingDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 卖家id
     */
    private Integer sellerId;
    /**
     * 促销活动id
     */
    private Integer activityId;
    /**
     * 0是优惠金额，1是折扣百分比
     */
    private Integer type;
    /**
     * 优惠金额
     */
    private BigDecimal money;
    /**
     * 最低消费类型 0具体消费 1无限制
     */
    private Integer miniSpendType;
    /**
     * 最低消费值
     */
    private BigDecimal minSpend;
    /**
     * 使用数量
     */
    private Integer usageQuantity;
    /**
     * 索赔数量
     */
    private Integer claims;
    /**
     * 最大折扣值类型 0具体值 1无限制
     */
    private Integer maxDiscountType;
    /**
     * 最大折扣值
     */
    private BigDecimal maxDiscount;

}