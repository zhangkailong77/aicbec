package com.srwasu.module.b2b.dal.dataobject.entity;

import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.util.Date;

/**
 * 海外分支机构(B2bOverseasBranch)实体类
 *
 * @author makejava
 * @since 2024-01-11 14:26:24
 */
public class B2bOverseasBranch implements Serializable {
    private static final long serialVersionUID = 818348821675322827L;

    @TableId
    private Long id;

    private Long comid;
    /**
     * exportCapacityId
     */
    private Long exportCapacityId;
    /**
     * 国家
     */
    private String country;
    /**
     * 省份
     */
    private String province;
    /**
     * 城市
     */
    private String city;
    /**
     * 街道地址
     */
    private String streetAddress;
    /**
     * 联系电话
     */
    private String contactTel;
    /**
     * 职能
     */
    private String functional;
    /**
     * 负责人
     */
    private String personInCharge;
    /**
     * 工作人数
     */
    private Integer workPersonNum;
    /**
     * 房产/租赁证明
     */
    private String leaseCertificateImg;
    /**
     * 办公室照片
     */
    private String officeImg;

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

    public Long getExportCapacityId() {
        return exportCapacityId;
    }

    public void setExportCapacityId(Long exportCapacityId) {
        this.exportCapacityId = exportCapacityId;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getStreetAddress() {
        return streetAddress;
    }

    public void setStreetAddress(String streetAddress) {
        this.streetAddress = streetAddress;
    }

    public String getContactTel() {
        return contactTel;
    }

    public void setContactTel(String contactTel) {
        this.contactTel = contactTel;
    }

    public String getFunctional() {
        return functional;
    }

    public void setFunctional(String functional) {
        this.functional = functional;
    }

    public String getPersonInCharge() {
        return personInCharge;
    }

    public void setPersonInCharge(String personInCharge) {
        this.personInCharge = personInCharge;
    }

    public Integer getWorkPersonNum() {
        return workPersonNum;
    }

    public void setWorkPersonNum(Integer workPersonNum) {
        this.workPersonNum = workPersonNum;
    }

    public String getLeaseCertificateImg() {
        return leaseCertificateImg;
    }

    public void setLeaseCertificateImg(String leaseCertificateImg) {
        this.leaseCertificateImg = leaseCertificateImg;
    }

    public String getOfficeImg() {
        return officeImg;
    }

    public void setOfficeImg(String officeImg) {
        this.officeImg = officeImg;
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

