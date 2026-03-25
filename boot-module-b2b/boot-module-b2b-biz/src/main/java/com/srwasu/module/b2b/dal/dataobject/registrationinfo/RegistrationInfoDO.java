package com.srwasu.module.b2b.dal.dataobject.registrationinfo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;
import org.springframework.format.annotation.DateTimeFormat;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * b2b-AV认证 DO
 *
 * @author BOOT源码
 */
@TableName("b2b_registration_info")
@KeySequence("b2b_registration_info_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data

@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegistrationInfoDO   {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 用户的电子邮件
     */
    private String email;
    /**
     * 公司ID
     */
    private Integer comid;

    /**
     * 企业类型
     */
    private String companyType;

    /**
     * 企业名称（中文）
     */
    private String enterpriseRegName;
    /**
     * 企业名称（英文
     */
    private String enterpriseRegEnglishName;
    /**
     * 注册国家
     */
    private String regCountry;
    /**
     * 企业地址（中文）
     */
    private String address;
    /**
     * 企业地址（英文）
     */
    private String addressEnglish;
    /**
     * 注册资本货币类型
     */
    private String regCapitalMoneyType;
    /**
     * 注册资本金额
     */
    private BigDecimal regCapitalMoney;
    /**
     * 法定代表人姓名
     */
    private String legalPerson;
    /**
     * 法定代表人姓名（英文）
     */
    private String legalPersonEnglish;
    /**
     * 营业执照起始日期
     */
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date licenseStartTime;
    /**
     * 营业执照结束日期
     */
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date licenseEnTime;
    /**
     * 营业执照图片URL
     */
    private String businessLicenseImg;
    /**
     *  经营国家
     */
    private String businessCountry;
    /**
     * 经营地址
     */
    private String businessAddress;
    /**
     *  经营地址（英文）
     */
    private String businessAddressEnglish;
    /**
     * 上传营业场所证明的指示器
     */
    private String uploadBusinessSiteCertificate;
    /**
     * 出租方指示器
     */
    private Integer lessor;
    /**
     * 承租方指示器
     */
    private Integer tenantry;
    /**
     * 租赁证明信息
     */
    private String leaseCertificate;
    /**
     * 鉴定人姓名
     */
    private String certifierName;
    /**
     * 鉴定人姓名（英文）
     */
    private String certifierNameEnglish;
    /**
     * 鉴定人性别
     */
    private Integer certifierSex;
    /**
     *  证件类型
     */
    private String cardType;
    /**
     *  证件号码
     */
    private String cardNumber;
    /**
     * 鉴定人电话
     */
    private String certifierPhone;
    /**
     * 鉴定人电话号码
     */
    private String certifierTel;
    /**
     * 鉴定人电子邮件
     */
    private String certifierEmail;
    /**
     * 鉴定人职位
     */
    private String certifierPosition;
    /**
     * 鉴定人部门
     */
    private String department;
    /**
     * 鉴定人职位（英文）
     */
    private String certifierPositionEnglish;
    /**
     * 鉴定人部门（英文）
     */
    private String departmentEnglish;

    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date createTime;

    @Schema(description = "创建人id")
    private Integer creator;

    private int flag;

}