package com.srwasu.module.b2b.dal.dataobject.sitecertification;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 公司实地认证 DO
 *
 * @author BOOT源码
 */
@TableName("b2b_site_certification")
@KeySequence("b2b_site_certification_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SiteCertificationDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 邮箱
     */
    private String email;
    /**
     * memberId
     */
    private Long comid;
    /**
     * 公司中文名称
     */
    private String enterpriseRegName;
    /**
     * 公司英文名称
     */
    private String enterpriseRegEnglishName;
    /**
     * 公司类型
     */
    private String companyType;
    /**
     * 法人姓名
     */
    private String legalPerson;
    /**
     * 公司注册地址
     */
    private String address;
    /**
     * 注册资本
     */
    private Long regCapitalMoney;
    /**
     * 执照起始时间
     */
    private LocalDateTime licenseStartTime;
    /**
     * 执照截止时间
     */
    private LocalDateTime licenseEndTime;
    /**
     * 营业执照
     */
    private String businessLicenseImg;
    /**
     * 经营地址
     */
    private String businessAddress;
    /**
     * 公司注册地址英文
     */
    private String addressEnglish;
    /**
     * 经营地址英文
     */
    private String businessAddressEnglish;
    /**
     * 认证人姓名中文
     */
    private String certifierName;
    /**
     * 认证人手机号码
     */
    private String certifierPhone;
    /**
     * 认证人邮箱
     */
    private String certifierEmail;
    /**
     * 认证人职务
     */
    private String certifierPosition;
    /**
     * 认证人所在部门
     */
    private String department;

}
