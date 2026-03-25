package com.srwasu.module.b2b.dal.dataobject.maketcategory;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * b2b-市场类目 DO
 *
 * @author BOOT源码
 */
@TableName("b2b_maket_category")
@KeySequence("b2b_maket_category_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data

@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MaketCategoryDO   {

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
    private LocalDateTime[] createName;

    /**
     * 创建者姓名
     */
    private LocalDateTime[] createTime;

}