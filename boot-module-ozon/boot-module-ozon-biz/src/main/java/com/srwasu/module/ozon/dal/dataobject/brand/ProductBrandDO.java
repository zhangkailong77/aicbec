package com.srwasu.module.ozon.dal.dataobject.brand;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;
import org.apache.ibatis.type.Alias;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * ozon商品品牌表
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@TableName("ozon_product_brand")
@Alias("OzonProductBrandDO")
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductBrandDO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 品牌名
     */
    private String name;

    /**
     * 商品类别ID
     */
    private Long categoryId;

    /**
     * 品牌状态 0-通过 1-拒绝
     */
    private Integer status;

    /**
     * 商标图url
     */
    private String logoUrl;

    private String productUrl;


    /**
     * 比赛ID
     */
    private Long matchId;

    /**
     * 店铺ID
     */
    private Integer storeId;

    /**
     * 备注
     */
    private String remark;

    private Date createTime;

    private String fileType;

    private String registerCode;

    private String fileDesc;

    private Date signParty;

    private Date endTime;

    private String comment;

    private String fileUrl;

    private Integer isFile;

    private Integer deleted;

    public ProductBrandDO(Long id, Integer deleted) {
        this.id = id;
        this.deleted = deleted;
    }
}
