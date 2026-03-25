package com.srwasu.module.shopee.dal.dataobject.store;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * shopee-店铺 DO
 *
 * @author 管理员账号
 */
@TableName("shopee_store")
@KeySequence("shopee_store_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StoreDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 卖家id
     */
    private Long sId;
    /**
     * 卖家队伍id
     */
    private Long teamId;
    /**
     * 	商店名称
     */
    private String storeName;
    /**
     * logo
     */
    private String logo;
    /**
     * 商店介绍
     */
    private String description;
    /**
     * 卖家类型0个人1商家
     */
    private Integer type;
    /**
     * 姓名
     */
    private String name;
    /**
     * 身份证号码/护照号码
     */
    private String card;

}