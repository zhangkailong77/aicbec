package com.srwasu.module.aliexpress.dal.dataobject.goods;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 速卖通-商品基本属性 DO
 *
 * @author BOOT源码
 */
@TableName("aliexpress_goods_basic_attr")
@KeySequence("aliexpress_goods_basic_attr_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoodsBasicAttrDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 属性
     */
    private String attribute;
    /**
     * 属性值
     */
    private String attributeValue;
    /**
     * 商品主键
     */
    private Long goodsId;
    /**
     * 创建者姓名
     */
    private String createName;

}