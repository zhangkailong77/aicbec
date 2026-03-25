package com.srwasu.module.b2b.dal.dataobject.entity;

import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.util.Date;

/**
 * 公司实地认证(B2bSiteCertification)实体类
 *
 * @author makejava
 * @since 2024-01-11 14:26:23
 */
public class B2bSiteCertification implements Serializable {
    private static final long serialVersionUID = 954921971982040621L;

    @TableId
    private Long id;
    /**
     * 邮箱
     */
    private String email;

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
    private Date licenseStartTime;
    /**
     * 执照截止时间
     */
    private Date licenseEndTime;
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


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getComid() {
        return comid;
    }

    public void setComid(Long comid) {
        this.comid = comid;
    }

    public String getEnterpriseRegName() {
        return enterpriseRegName;
    }

    public void setEnterpriseRegName(String enterpriseRegName) {
        this.enterpriseRegName = enterpriseRegName;
    }

    public String getEnterpriseRegEnglishName() {
        return enterpriseRegEnglishName;
    }

    public void setEnterpriseRegEnglishName(String enterpriseRegEnglishName) {
        this.enterpriseRegEnglishName = enterpriseRegEnglishName;
    }

    public String getCompanyType() {
        return companyType;
    }

    public void setCompanyType(String companyType) {
        this.companyType = companyType;
    }

    public String getLegalPerson() {
        return legalPerson;
    }

    public void setLegalPerson(String legalPerson) {
        this.legalPerson = legalPerson;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Long getRegCapitalMoney() {
        return regCapitalMoney;
    }

    public void setRegCapitalMoney(Long regCapitalMoney) {
        this.regCapitalMoney = regCapitalMoney;
    }

    public Date getLicenseStartTime() {
        return licenseStartTime;
    }

    public void setLicenseStartTime(Date licenseStartTime) {
        this.licenseStartTime = licenseStartTime;
    }

    public Date getLicenseEndTime() {
        return licenseEndTime;
    }

    public void setLicenseEndTime(Date licenseEndTime) {
        this.licenseEndTime = licenseEndTime;
    }

    public String getBusinessLicenseImg() {
        return businessLicenseImg;
    }

    public void setBusinessLicenseImg(String businessLicenseImg) {
        this.businessLicenseImg = businessLicenseImg;
    }

    public String getBusinessAddress() {
        return businessAddress;
    }

    public void setBusinessAddress(String businessAddress) {
        this.businessAddress = businessAddress;
    }

    public String getAddressEnglish() {
        return addressEnglish;
    }

    public void setAddressEnglish(String addressEnglish) {
        this.addressEnglish = addressEnglish;
    }

    public String getBusinessAddressEnglish() {
        return businessAddressEnglish;
    }

    public void setBusinessAddressEnglish(String businessAddressEnglish) {
        this.businessAddressEnglish = businessAddressEnglish;
    }

    public String getCertifierName() {
        return certifierName;
    }

    public void setCertifierName(String certifierName) {
        this.certifierName = certifierName;
    }

    public String getCertifierPhone() {
        return certifierPhone;
    }

    public void setCertifierPhone(String certifierPhone) {
        this.certifierPhone = certifierPhone;
    }

    public String getCertifierEmail() {
        return certifierEmail;
    }

    public void setCertifierEmail(String certifierEmail) {
        this.certifierEmail = certifierEmail;
    }

    public String getCertifierPosition() {
        return certifierPosition;
    }

    public void setCertifierPosition(String certifierPosition) {
        this.certifierPosition = certifierPosition;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

}

