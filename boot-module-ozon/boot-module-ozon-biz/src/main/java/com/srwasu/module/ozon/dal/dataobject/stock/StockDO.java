package com.srwasu.module.ozon.dal.dataobject.stock;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;
import org.apache.ibatis.type.Alias;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * ozon店铺表
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@TableName("ozon_stock")
@Alias("OzonStockDO")
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StockDO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 商品详情ID,外键 ozon_product_detail.id
     */
    private Long productDetailId;

    /**
     * 仓库ID，外键 ozon_warehouse.id
     */
    private Long warehouseId;

    /**
     * 库存数量
     */
    private Integer stockQuantity;

    /**
     * 是否被删除，0为健在，1为被删除
     */
    private Integer isLive;

    /**
     * 参赛ID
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

    /**
     * 修改时间
     */
    private Date updateTime;


}
