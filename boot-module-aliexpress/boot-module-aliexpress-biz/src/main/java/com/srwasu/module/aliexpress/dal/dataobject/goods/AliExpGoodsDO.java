package com.srwasu.module.aliexpress.dal.dataobject.goods;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 速卖通-商品 DO
 *
 * @author BOOT源码
 */
@TableName("aliexpress_goods")
@KeySequence("aliexpress_goods_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AliExpGoodsDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;

    /**
     * 队伍id
     */
    private Long teamId;
    /**
     * 商品标题
     */
    private String title;
    /**
     * 商品图片（多个图片）
     */
    private String img;
    /**
     * 计量单位
     */
    private Integer unit;
    /**
     * 销售方式
     */
    private Integer saleType;
    /**
     * 库存减少方式
     */
    private Integer inventoryReduceType;
    /**
     * 零售价
     */
    private BigDecimal retailPrice;
    /**
     * 库存
     */
    private Long inventory;
    /**
     * 发货期
     */
    private Integer deliveryDate;
    /**
     * 商品视频
     */
    private String videoUrl;
    /**
     * 商品视频封面
     */
    private String vodeoCoverUrl;
    /**
     * 商品描述
     */
    private String description;
    /**
     * 重量（kg）
     */
    private BigDecimal weight;
    /**
     * 长宽高
     */
    private String size;
    /**
     * 是否上架
     */
    private Integer putAway;
    /**
     * 是否橱窗推荐
     */
    private Integer recommend;
    /**
     * 运费模板
     */
    private Long freightTemplateId;
    /**
     * 商品类别
     */
    private Long category;
    /**
     * 销售数量
     */
    private Long sellNum;
    /**
     * 创建者姓名
     */
    private String createName;
    /**
     * 商品规格
     */
    private String goodsSpec;

}