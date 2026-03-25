package com.srwasu.module.aliexpress.dal.dataobject.sellerinfo;

import lombok.*;

import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * 速卖通-卖家信息 DO
 *
 * @author BOOT源码
 */
@TableName("aliexpress_seller_info")
@KeySequence("aliexpress_seller_info_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SellerInfoDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 队伍ID
     */

    private Long teamId;
    /**
     * 公司名称（中）
     */
    private String companyCnhName;
    /**
     * 公司名称（英）
     */
    private String companyEngName;
    /**
     * 企业法人（中）
     */
    private String companyCnhLegalPerson;
    /**
     * 企业法人（英）
     */
    private String companyEngLegalPerson;
    /**
     * 企业地址（中）
     */
    private String companyCnhAddress;
    /**
     * 企业地址（英）
     */
    private String companyEngAddress;
    /**
     * 商业类型
     */
    private String companyBusinessType;
    /**
     * 公司创建时间
     */
    private LocalDateTime companyCreateTime;
    /**
     * 公司规模
     */
    private String companyScale;
    /**
     * 联系方式
     */
    private String telephone;
    /**
     * 传真
     */
    private String fax;
    /**
     * 邮件
     */
    private String email;
    /**
     * 店铺名称（英）
     */
    private String storeEngName;
    /**
     * 店铺推广语
     */
    private String storeAd;
    /**
     * 店铺标志
     */
    private String storeLogoUrl;
    /**
     * 店铺介绍
     */
    private String storeIntroduce;
    /**
     * 店铺关键词（店铺商品）
     */
    private String storeBuyKeyword;
    /**
     * 店铺关键词（店铺服务）
     */
    private String storeSellKeyword;
    /**
     * 店铺横幅url
     */
    private String storeBannerUrl;
    /**
     * 连接打开方式 0新窗口 1 当前窗口
     */
    private Boolean storeBannerOpenType;
    /**
     * 创建者姓名
     */
    private String createName;
    /**
     * 店铺样式
     */
    private String storeStyle;
    /**
     * 店铺配色
     */
    private String storeColorMatching;

}