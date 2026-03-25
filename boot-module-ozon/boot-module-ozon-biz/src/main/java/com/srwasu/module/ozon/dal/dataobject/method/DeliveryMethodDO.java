package com.srwasu.module.ozon.dal.dataobject.method;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import org.apache.ibatis.type.Alias;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * ozon 配送方式表
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@TableName("ozon_delivery_method")
@Alias("OzonDeliveryMethod")
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryMethodDO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 配送方式名称
     */
    private String name;

    /**
     * 配送方式状态,eg:active,archived
     */
    private String status;

    /**
     * 所属仓库ID
     */
    private Long warehouseId;

    /**
     * 配送服务ID
     */
    private Integer deliveryServiceId;

    /**
     * 配送服务提供商名称
     */
    private String deliveryServiceProvider;

    /**
     * 发运地点名称
     */
    private String shippingPointName;

    /**
     * 发运地点地址
     */
    private String shippingPointAddress;

    /**
     * 发运地点ID
     */
    private Integer shippingPointId;

    /**
     * 发运时间
     */
    private String shippingTime;

    /**
     * 是否被删除，0为健在，1为被删除
     */
    private Integer isLive;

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

    /**
     * 修改时间
     */
    private Date updateTime;


    /**
     * 配送方式类型
     */
    private String categoryName;
}
