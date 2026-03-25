package com.srwasu.module.b2b.dal.dataobject.entity;

import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.util.Date;

/**
 * 出口能力(B2bExportCapacity)实体类
 *
 * @author makejava
 * @since 2024-01-11 14:26:24
 */
public class B2bExportCapacity implements Serializable {
    private static final long serialVersionUID = 923340014348213411L;

    @TableId
    private Long id;
    /**
     * memberId
     */
    private Long comid;
    /**
     * 上一年销售额
     */
    private String salesAmount;
    /**
     * 出口比率
     */
    private String exportRatio;
    /**
     * 最高比例
     */
    private String topProportion;
    /**
     * 主要市场比例
     */
    private String proportion;
    /**
     * 出口年份
     */
    private Integer exportYears;
    /**
     * 添加客户案例
     */
    private Integer isAddCaseCustomers;
    /**
     * 外贸部门员工
     */
    private String departmentStaff;

    private Integer isCross;
    /**
     * 研发数量
     */
    private String researchNum;
    /**
     * 质检人员数量
     */
    private String qualityTestingNum;
    /**
     * 出口方式
     */
    private Integer exportType;
    /**
     * 对外贸易经营者备案登记表编号
     */
    private String registrationNo;
    /**
     * 登记表中公司名英文名
     */
    private String registrationCompanyEnglishName;
    /**
     * 登记表图片
     */
    private String registrationImg;
    /**
     * 出口港口
     */
    private String exportPort;
    /**
     * 备货期
     */
    private Integer leadTime;
    /**
     * 海外办事处
     */
    private Integer isOverseasBranch;
    /**
     * 交货条款
     */
    private String deliveryTerms;
    /**
     * 接受的付款货币
     */
    private String paymentCurrency;
    /**
     * 接受的付款方式
     */
    private String payType;
    /**
     * 语言能力
     */
    private String language;

    private Date createTime;

    private Date updateTime;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getComid() {
        return comid;
    }

    public void setComid(Long comid) {
        this.comid = comid;
    }

    public String getSalesAmount() {
        return salesAmount;
    }

    public void setSalesAmount(String salesAmount) {
        this.salesAmount = salesAmount;
    }

    public String getExportRatio() {
        return exportRatio;
    }

    public void setExportRatio(String exportRatio) {
        this.exportRatio = exportRatio;
    }

    public String getTopProportion() {
        return topProportion;
    }

    public void setTopProportion(String topProportion) {
        this.topProportion = topProportion;
    }

    public String getProportion() {
        return proportion;
    }

    public void setProportion(String proportion) {
        this.proportion = proportion;
    }

    public Integer getExportYears() {
        return exportYears;
    }

    public void setExportYears(Integer exportYears) {
        this.exportYears = exportYears;
    }

    public Integer getIsAddCaseCustomers() {
        return isAddCaseCustomers;
    }

    public void setIsAddCaseCustomers(Integer isAddCaseCustomers) {
        this.isAddCaseCustomers = isAddCaseCustomers;
    }

    public String getDepartmentStaff() {
        return departmentStaff;
    }

    public void setDepartmentStaff(String departmentStaff) {
        this.departmentStaff = departmentStaff;
    }

    public Integer getIsCross() {
        return isCross;
    }

    public void setIsCross(Integer isCross) {
        this.isCross = isCross;
    }

    public String getResearchNum() {
        return researchNum;
    }

    public void setResearchNum(String researchNum) {
        this.researchNum = researchNum;
    }

    public String getQualityTestingNum() {
        return qualityTestingNum;
    }

    public void setQualityTestingNum(String qualityTestingNum) {
        this.qualityTestingNum = qualityTestingNum;
    }

    public Integer getExportType() {
        return exportType;
    }

    public void setExportType(Integer exportType) {
        this.exportType = exportType;
    }

    public String getRegistrationNo() {
        return registrationNo;
    }

    public void setRegistrationNo(String registrationNo) {
        this.registrationNo = registrationNo;
    }

    public String getRegistrationCompanyEnglishName() {
        return registrationCompanyEnglishName;
    }

    public void setRegistrationCompanyEnglishName(String registrationCompanyEnglishName) {
        this.registrationCompanyEnglishName = registrationCompanyEnglishName;
    }

    public String getRegistrationImg() {
        return registrationImg;
    }

    public void setRegistrationImg(String registrationImg) {
        this.registrationImg = registrationImg;
    }

    public String getExportPort() {
        return exportPort;
    }

    public void setExportPort(String exportPort) {
        this.exportPort = exportPort;
    }

    public Integer getLeadTime() {
        return leadTime;
    }

    public void setLeadTime(Integer leadTime) {
        this.leadTime = leadTime;
    }

    public Integer getIsOverseasBranch() {
        return isOverseasBranch;
    }

    public void setIsOverseasBranch(Integer isOverseasBranch) {
        this.isOverseasBranch = isOverseasBranch;
    }

    public String getDeliveryTerms() {
        return deliveryTerms;
    }

    public void setDeliveryTerms(String deliveryTerms) {
        this.deliveryTerms = deliveryTerms;
    }

    public String getPaymentCurrency() {
        return paymentCurrency;
    }

    public void setPaymentCurrency(String paymentCurrency) {
        this.paymentCurrency = paymentCurrency;
    }

    public String getPayType() {
        return payType;
    }

    public void setPayType(String payType) {
        this.payType = payType;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

}

