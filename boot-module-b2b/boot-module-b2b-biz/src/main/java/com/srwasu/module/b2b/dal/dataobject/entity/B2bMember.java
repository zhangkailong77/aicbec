package com.srwasu.module.b2b.dal.dataobject.entity;

import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;

/**
 * 商家(B2bMember)实体类
 *
 * @author makejava
 * @since 2024-01-11 14:26:24
 */
public class B2bMember implements Serializable {
    private static final long serialVersionUID = 921121165754400189L;

    @TableId
    private Long id;
    /**
     * 公司名称
     */
    private String companyName;
    /**
     * 公司注册地
     */
    private String country;
    /**
     * 公司运营地址
     */
    private String address;
    /**
     * 街道地址
     */
    private String area;
    /**
     * 主营类型
     */
    private String businessModel;
    /**
     * 主营业务
     */
    private String mainBusiness;
    /**
     * 更多经营产品
     */
    private String businessProduct;
    /**
     * 公司注册年份
     */
    private String companyRegYear;
    /**
     * 公司员工总数
     */
    private String staffNum;
    /**
     * 公司网址
     */
    private String companyWebsite;
    /**
     * 法人代表
     */
    private String englishName;
    /**
     * 办公面积
     */
    private String officeSpace;
    /**
     * 核心优势
     */
    private String advantages;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getBusinessModel() {
        return businessModel;
    }

    public void setBusinessModel(String businessModel) {
        this.businessModel = businessModel;
    }

    public String getMainBusiness() {
        return mainBusiness;
    }

    public void setMainBusiness(String mainBusiness) {
        this.mainBusiness = mainBusiness;
    }

    public String getBusinessProduct() {
        return businessProduct;
    }

    public void setBusinessProduct(String businessProduct) {
        this.businessProduct = businessProduct;
    }

    public String getCompanyRegYear() {
        return companyRegYear;
    }

    public void setCompanyRegYear(String companyRegYear) {
        this.companyRegYear = companyRegYear;
    }

    public String getStaffNum() {
        return staffNum;
    }

    public void setStaffNum(String staffNum) {
        this.staffNum = staffNum;
    }

    public String getCompanyWebsite() {
        return companyWebsite;
    }

    public void setCompanyWebsite(String companyWebsite) {
        this.companyWebsite = companyWebsite;
    }

    public String getEnglishName() {
        return englishName;
    }

    public void setEnglishName(String englishName) {
        this.englishName = englishName;
    }

    public String getOfficeSpace() {
        return officeSpace;
    }

    public void setOfficeSpace(String officeSpace) {
        this.officeSpace = officeSpace;
    }

    public String getAdvantages() {
        return advantages;
    }

    public void setAdvantages(String advantages) {
        this.advantages = advantages;
    }

}

