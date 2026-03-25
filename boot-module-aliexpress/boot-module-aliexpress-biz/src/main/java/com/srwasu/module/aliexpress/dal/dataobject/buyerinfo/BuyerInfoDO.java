package com.srwasu.module.aliexpress.dal.dataobject.buyerinfo;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 速卖通-买家信息 DO
 *
 * @author BOOT源码
 */
@TableName("aliexpress_buyer_info")
@KeySequence("aliexpress_buyer_info_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BuyerInfoDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 英文名
     */
    private String engName;
    /**
     * 中文名
     */
    private String cnhName;
    /**
     * 所在国家
     */
    private String country;
    /**
     * 所在城市
     */
    private String city;
    /**
     * 收获地址
     */
    private String address;
    /**
     * 联系电话
     */
    private String telephone;
    /**
     * 邮箱
     */
    private String email;
    /**
     * 创建者名称
     */
    private String createName;

}