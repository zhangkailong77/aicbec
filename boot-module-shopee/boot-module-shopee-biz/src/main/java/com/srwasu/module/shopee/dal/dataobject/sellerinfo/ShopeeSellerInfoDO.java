package com.srwasu.module.shopee.dal.dataobject.sellerinfo;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * shopee注册信息 DO
 *
 * @author 管理员账号
 */
@TableName("shopee_seller_info")
@KeySequence("shopee_seller_info_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShopeeSellerInfoDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 用户uid
     */
    private Long uid;
    /**
     * 队伍id
     */
    private Long teamId;
    /**
     * 卖家类型0:个人 1：企业
     */
    private Integer sellerType;
    /**
     * 全名
     */
    private String fullName;
    /**
     * 身份证号/护照号
     */
    private String cardNumber;
    /**
     * 公司名称
     */
    private String companyName;
    /**
     * 企业注册号
     */
    private String registration;
    /**
     * 店铺名称
     */
    private String shopName;
    /**
     * 收货地址
     */
    private String pickupAddress;
    /**
     * 电子邮箱
     */
    private String email;
    /**
     * 运输渠道
     */
    private String shippingChannel;

    private String phoneNumber;

    private Integer scheduleId;

}