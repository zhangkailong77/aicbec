package com.srwasu.module.lazada.dal.dataobject.sellerinfo;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * lazada注册信息 DO
 *
 * @author 管理员账号
 */
@TableName("lazada_seller_info")
@KeySequence("lazada_seller_info_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LazadaSellerInfoDO extends BaseDO {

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
    /**
     * 手机号
     */
    private String phoneNumber;
    /**
     * 竞赛id练习模式没有id
     */
    private Integer scheduleId;

}