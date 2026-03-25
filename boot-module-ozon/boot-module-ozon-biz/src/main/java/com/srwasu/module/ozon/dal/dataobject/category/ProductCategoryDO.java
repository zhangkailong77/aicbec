package com.srwasu.module.ozon.dal.dataobject.category;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;
import org.apache.ibatis.type.Alias;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * ozon商品分类表
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@TableName("ozon_product_category")
@Alias("OzonProductCategoryDO")
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductCategoryDO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 类别名称
     */
    private String name;

    /**
     * 父ID
     */
    private Long parentId;

    /**
     * 顶级ID
     */
    private Long maxParentId;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 状态(0-正常 1-停用)
     */
    private Boolean status;

    /**
     * 级别(1-一级 2-二级 3-三级)
     */
    private Integer level;

    private Date createTime;

    private String property;

    private String variantProperty;

}
