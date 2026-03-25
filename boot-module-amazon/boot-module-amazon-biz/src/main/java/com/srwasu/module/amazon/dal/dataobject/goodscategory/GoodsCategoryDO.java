package com.srwasu.module.amazon.dal.dataobject.goodscategory;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.io.Serializable;

/**
 * 商品分类 DO
 *
 * @author BOOT源码
 */
@TableName("amazon_goods_category")
@KeySequence("amazon_goods_category_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoodsCategoryDO implements Serializable {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 类别名称
     */
    private String name;
    /**
     * 父级id
     */
    private Long parentId;
    /**
     * 排序
     */
    private Integer sort;
    /**
     * 状态
     */
    private Boolean status;
    /**
     * 级别
     */
    private Boolean level;
    /**
     * 图片url
     */
    private String url;
    /**
     * 子节点ids(含自己)
     */
    private String childNodes;
    /**
     * 创建者姓名
     */
    private String createName;

}
