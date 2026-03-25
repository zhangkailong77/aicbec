package com.srwasu.module.lazada.dal.dataobject.store;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * lazada-店铺 DO
 *
 * @author 管理员账号
 */
@TableName("lazada_store")
@KeySequence("lazada_store_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LazadaStoreDO extends BaseDO {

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
     * 店铺名称
     */
    private String name;
    /**
     * 身份证号码/护照号码
     */
    private String card;
    /**
     * 店铺英文名称
     */
    private String nameEnglish;
    /**
     * 店铺连接
     */
    private String stroeLink;
    /**
     * 店铺粉丝券显示模式
     */
    private String showModel;
    /**
     * banner图
     */
    private String banner;

}