package com.srwasu.module.ozon.dal.dataobject.discount;

/*
 * @Author: Pear
 * @Date: 2025/2/5 15:39
 * @LastEditors: Pear
 * @LastEditTime: 2025/2/5 15:39
 * @Descripttion:
 */

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author Pear
 */
@Setter
@Getter
@TableName("ozon_promotion")
public class DiscountDO {
    @TableId
    private Long id;

    private String name;
    private Date startDate;

    private Date endDate;
    // 促销类型：discount, full-reduction, gift
    private String type;
    // 折扣比例 (1-100%)
    private BigDecimal discount;
    // 折扣金额
    private BigDecimal discountAmount;
    // 开始折扣的金额
    private BigDecimal startAmount;
    // 促销码
    private String promotionCode;
    // 受众类型：all, specific
    private String audienceType;
    // 仓库类型：all, specific
    private String warehouseType;
    // 城市类型：all, specific
    private String cityType;
    private Date createdAt;
    private Date updatedAt;
    // 持续天数
    private Integer duration;

    // 商品ID列表，逗号分隔，这里假设希望以List<Long>的形式处理
    private String productIds;
    // 或者定义为List<Long>类型，根据业务需求选择
    // private List<Long> productIds;

    // 比赛组ID
    private Long storeId;

    // 比赛ID
    private Integer matchId;

    private int deleted;
    // 使用限制
    private String usageCount;
    // 货币单位
    private String currency;
    // 使用次数
    private int count;
}
