package com.srwasu.module.tiktok.dal.dataobject.activitygift;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.math.BigDecimal;

/**
 * tiktok促销活动创建赠送礼物关联 DO
 *
 * @author 管理员账号
 */
@TableName("tiktok_activity_gift")
@KeySequence("tiktok_activity_gift_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ActivityGiftDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 购买数量达标即可获得礼物
     */
    private Integer count;
    /**
     * 促销活动id
     */
    private Long activityId;
    /**
     * 商品名称
     */
    private String productName;
    /**
     * 变体名称，比如32g 64g 128g
     */
    private String variation;
    /**
     * 原价
     */
    private BigDecimal actualPrice;
    /**
     * 库存
     */
    private BigDecimal amount;
    /**
     * 每个订单索赔数量
     */
    private Integer claimPerOrder;
    /**
     * 总索赔限额
     */
    private BigDecimal totalClaim;
    /**
     * 状态 0未使用 1可使用
     */
    private Integer status;
    /**
     * 等级 1和2级
     */
    private Integer level;

}