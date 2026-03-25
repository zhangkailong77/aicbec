package com.srwasu.module.ozon.dal.dataobject.detail;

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
 * 
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@TableName("ozon_product_detail")
@Alias("OzonProductDetailDO")
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductDetailDO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 参赛组ID
     */
    private Long storeId;

    /**
     * 商品ID
     */
    private Long productId;

    /**
     * 状态(0-上架 1-下架)
     */
    private Integer status;


    /**
     * 原价
     */
    private BigDecimal originalPrice;

    /**
     * 价格
     */
    private BigDecimal price;

    /**
     * 库存
     */
    private Integer num;

    /**
     * 体积
     */
    private String volume;

    private String frontVolume;

    /**
     * 重量
     */
    private String weight;

    private String frontWeight;

    /**
     * 特征与变体
     */
    private String feature;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 修改时间
     */
    private Date updateTime;

    /**
     * 比赛ID
     */
    private Long matchId;

    private String imgUrl;

    private String videoUrl;

    private String sku;

    private String code;

    private String barCode;

    private String colorSample;

    private String videoImgUrl;

    private String imgxUrl;

    /**
     * 证书ID
     */
    private Long certificateId;

    public ProductDetailDO(Long id, Long certificateId, Date updateTime) {
        this.id = id;
        this.certificateId = certificateId;
        this.updateTime = updateTime;
    }

}
