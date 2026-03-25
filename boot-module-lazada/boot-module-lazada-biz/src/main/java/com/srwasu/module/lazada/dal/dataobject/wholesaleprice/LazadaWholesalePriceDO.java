package com.srwasu.module.lazada.dal.dataobject.wholesaleprice;

import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("lazada_wholesale_price")
public class LazadaWholesalePriceDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 活动名称
     */
    private String name;

    /**
     * 活动开始时间
     */
    private LocalDateTime useBeginTime;

    /**
     * 活动结束时间
     */
    private LocalDateTime useEndTime;

    /**
     * 商品ID
     */
    private Long productId;

    /**
     * 价格梯度（JSON格式）
     */
    private String priceTiers;

    /**
     * 创建者
     */
    private String creator;

    /**
     * 更新者
     */
    private String updater;

    /**
     * 店铺ID
     */
    private Long sId;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 是否删除 0未删除 1已删除
     */
    @TableLogic
    private Boolean deleted;
}
