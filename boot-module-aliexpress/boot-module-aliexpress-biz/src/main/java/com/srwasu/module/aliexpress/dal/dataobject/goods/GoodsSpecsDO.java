package com.srwasu.module.aliexpress.dal.dataobject.goods;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 速卖通-商品规格 DO
 *
 * @author BOOT源码
 */
@TableName("aliexpress_goods_specs")
@KeySequence("aliexpress_goods_specs_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoodsSpecsDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 规格序号
     */
    private Integer specCode;
    /**
     * 规格名称
     */
    private String specName;
    /**
     * 规格详情（逗号分割）
     */
    private String specValue;
    /**
     * 商品主键
     */
    private Long goodsId;
    /**
     * 创建者姓名
     */
    private String createName;

}