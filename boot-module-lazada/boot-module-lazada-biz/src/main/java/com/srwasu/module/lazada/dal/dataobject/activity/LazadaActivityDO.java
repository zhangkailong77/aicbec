package com.srwasu.module.lazada.dal.dataobject.activity;

import com.srwasu.module.lazada.dal.dataobject.activitygoods.LazadaActivityGoodsDO;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * lazada折扣 DO
 *
 * @author 管理员账号
 */
@TableName("lazada_activity")
@KeySequence("lazada_activity_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LazadaActivityDO extends BaseDO {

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
     * 名称
     */
    private String name;
    /**
     * 开始时间
     */
    private String beginTime;
    /**
     * 结束时间
     */
    private String endTime;
    /**
     * 0促销1套装2加购3商店限时选购
     */
    private Integer type;
    /**
     * 关联商品逗号分隔
     */
    private String goodsIds;
    /**
     * 折扣类型0折扣巴仙率 1固定折扣金额2套装价格
     */
    private String discountType;
    /**
     * 阶梯数据
     */
    private String discountValue;
    /**
     * 购买限制
     */
    private Integer limited;
    /**
     * 促销类型0加购折扣1赠品满最低消费
     */
    private Integer promotion;
    /**
     * 赠品规则 满1获得2赠品 1，2
     */
    private String promotionValue;
    /**
     * 批次设定-折扣
     */
    private String batchDiscount;
    /**
     * 批次设定-促销库存 0不更新1无限制2设定限制
     */
    private Integer batchAmountFlag;
    /**
     * 批次设定-购买限制 0不更新1无限制2设定限制
     */
    private Integer batchBuy;
    /**
     * 批次设定-促销库存
     */
    private Integer batchAmount;
    /**
     * 批次设定-购买限制
     */
    private Integer batchBuyFlag;
    /**
     * 商品活动库存
     */
    private Integer activityAmount;

    @TableField(exist = false)
    private List<LazadaActivityGoodsDO> goods;

    @TableField(exist = false)
    private Integer status;

}