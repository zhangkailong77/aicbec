package com.srwasu.module.tiktok.dal.dataobject.activityproducts;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.math.BigDecimal;

/**
 * tiktok促销关联商品 DO
 *
 * @author 管理员账号
 */
@TableName("tiktok_activity_products")
@KeySequence("tiktok_activity_products_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ActivityProductsDO extends BaseDO {
    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 促销活动id
     */
    private Long activityId;
    /**
     * 商品名称
     */
    private String productName;
    /**
     * 原价
     */
    private BigDecimal actualPrice;
    /**
     * 折扣值
     */
    private BigDecimal rate;
    /**
     * 库存
     */
    private Integer amount;
    /**
     * 0开启/1关闭
     */
    private Integer flag;
    /**
     * 总购买限制flag 0无限制1设定限制
     */
    private Integer totalBuyFlag;
    /**
     * 总购买限定值
     */
    private Integer totalBuyLimit;
    /**
     * 折扣金额
     */
    private BigDecimal rateMoney;
    /**
     * 商品ID
     */
    private String productIdNumber;
    /**
     * 买家购买限制flag 0无限制1设定限制
     */
    private Integer buyFlag;
    /**
     * 买家购买限定值
     */
    private Integer buyLimit;
    /**
     * 产品等级，0产品级 1变化级
     */
    private Integer level;
    /**
     * 智能折扣选项，0未选 1选择
     */
    private Integer smartDiscount;

}