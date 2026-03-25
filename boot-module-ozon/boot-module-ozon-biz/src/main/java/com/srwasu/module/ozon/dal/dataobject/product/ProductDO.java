package com.srwasu.module.ozon.dal.dataobject.product;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;
import org.apache.ibatis.type.Alias;

import java.io.Serializable;
import java.util.Date;

/**
 * 商品基本信息 DO
 *
 * @author Lambyang
 */
@TableName("ozon_product")
@Alias("OzonProductDO")
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductDO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 比赛组ID
     */
    private Long storeId;

    /**
     * 分类ID
     */
    private Long categoryId;

    /**
     * 商品名称
     */
    private String name;

    private String description;

    /**
     * 评价
     */
    private Integer eval;

    /**
     * 商品综合评级
     */
    private Integer rating;

    /**
     * 商品内容评分
     */
    private Integer contentRating;

    /**
     * 商品是否公开（0-公开 1-不公开）
     */
    private Integer visibility;

    /**
     * 比赛ID（NULL表示非比赛状态）
     */
    private Long matchId;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 修改时间
     */
    private Date updateTime;

    /**
     * 品牌ID
     */
    private Long brandId;

    private String info;

    private String origin;

    private String property;


    // 添加一个包含 id, name, 和 imgUrl 的构造器
    public ProductDO(Long id, String name) {
        this.id = id;
        this.name = name;
    }
}