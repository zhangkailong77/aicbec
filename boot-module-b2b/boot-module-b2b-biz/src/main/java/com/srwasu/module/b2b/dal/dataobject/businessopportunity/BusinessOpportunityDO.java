package com.srwasu.module.b2b.dal.dataobject.businessopportunity;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * b2b-rfq商机信息 DO
 *
 * @author BOOT源码
 */
@TableName("b2b_business_opportunity")
@KeySequence("b2b_business_opportunity_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data

@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BusinessOpportunityDO extends BaseDO  {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 公司ID
     */
    private Integer comid;
    /**
     * 产品名称
     */
    private String productName;
    /**
     * 产品详细信息的JSON格式
     */
    private String content;
    /**
     * 总报价座位数
     */
    private Integer quotationSeat;
    /**
     *  剩余报价座位数
     */
    private Integer surplusQuotationSeat;
    /**
     * 类别ID
     */
    private String categoryIds;
    /**
     * 类别名称
     */
    private String categoryNames;
    /**
     * 采购类型
     */
    private String purchaseType;
    /**
     * 其他采购类型
     */
    private String purchaseTypeOrther;
    /**
     * 定制类型
     */
    private String purchaseTypeCustomized;
    /**
     * 其他定制类型
     */
    private String purchaseTypeCustomizedOrther;
    /**
     * 采购目标
     */
    private String purchaseObjective;
    /**
     * 其他采购目标
     */
    private String purchaseObjectiveOrther;
    /**
     * 数量
     */
    private Integer num;
    /**
     * 件数
     */
    private String pieces;
    /**
     * 贸易条款
     */
    private String tradeTerms;
    /**
     * 最大预算
     */
    private BigDecimal maxBudget;
    /**
     * 价格类型
     */
    private String priceType;
    /**
     * 产品详细信息
     */
    private String details;
    /**
     * 文件附件
     */
    private String files;
    /**
     * 额外文件附件
     */
    private String filesTwo;
    /**
     * 邮件
     */
    private String mail;
    /**
     * 目的地国家ID
     */
    private Integer destinationCountryId;
    /**
     * 目的地国家
     */
    private String destinationCountry;
    /**
     * 目的地国家图片URL
     */
    private String destinationCountryImg;
    /**
     * 交付天数
     */
    private Integer deliveryDay;
    /**
     * 状态
     */
    private Integer status;
    /**
     * 完整性
     */
    private Integer integrity;
    /**
     * 支付类型
     */
    private String payType;
    /**
     * 白名单号
     */
    private String whiteNo;
    /**
     * 公司名称
     */
    private String companyName;
    /**
     * 电子邮件
     */
    private String email;
    /**
     * 公司电话
     */
    private String companyTel;
    /**
     * 负责人
     */
    private String personCharge;
    /**
     * 个人图片
     */
    private String personImg;
    /**
     * 签名
     */
    private Integer sign;
    /**
     * 存在状态
     */
    private Integer isExist;
    /**
     * 过期时间戳
     */
    private LocalDateTime overTime;
    /**
     * 个人姓名
     */
    private String personalName;
    /**
     * 头像图片URL
     */
    private String avatar;

}