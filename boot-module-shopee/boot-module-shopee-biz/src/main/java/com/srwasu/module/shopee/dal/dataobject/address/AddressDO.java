package com.srwasu.module.shopee.dal.dataobject.address;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * shioee发货地址 DO
 *
 * @author 管理员账号
 */
@TableName("shopee_address")
@KeySequence("shopee_address_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddressDO extends BaseDO {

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
     * 名字
     */
    private String name;
    /**
     * 电话
     */
    private String phone;
    /**
     * 地址
     */
    private String address;
    /**
     * 预设地址0否1是
     */
    private Integer flag1;
    /**
     * 取货地址0否1是
     */
    private Integer flag2;
    /**
     * 退货地址0否1是
     */
    private Integer flag3;

    private String postalCode;

    private String area;

}