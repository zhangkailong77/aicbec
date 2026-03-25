package com.srwasu.module.ozon.dal.dataobject.advert;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;
import org.apache.ibatis.type.Alias;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 * ozon广告表
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@TableName("ozon_advert")
@Alias("OzonAdvertDO")
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdvertDO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 活动名称
     */
    private String name;

    /**
     * 每周预算金额
     */
    private BigDecimal weeklyBudget;

    /**
     * 自动增长比例（0-50%）
     */

    private BigDecimal growthRate;

    /**
     * 活动状态（0-未开启 1-进行中 2-暂停/结束）
     */
    private Boolean status;

    /**
     * 比赛ID
     */
    private Long matchId;

    /**
     * 店铺ID
     */
    private Long storeId;

    /**
     * 创建时间
     */
    private Date createTime;


    private Integer deleted;
}
