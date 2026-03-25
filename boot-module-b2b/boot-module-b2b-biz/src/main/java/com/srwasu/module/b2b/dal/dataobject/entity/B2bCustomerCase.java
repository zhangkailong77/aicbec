package com.srwasu.module.b2b.dal.dataobject.entity;

import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.util.Date;

/**
 * 用户案例(B2bCustomerCase)实体类
 *
 * @author makejava
 * @since 2024-01-11 14:27:26
 */
public class B2bCustomerCase implements Serializable {
    private static final long serialVersionUID = 954294550239190378L;

    @TableId
    private Long id;
    /**
     * memberId
     */
    private Long comid;
    /**
     * exportCapacityId
     */
    private Long exportCapacityId;
    /**
     * 客户名称
     */
    private String customerName;
    /**
     * 客户所在国家
     */
    private String country;
    /**
     * 产品名称
     */
    private String productName;
    /**
     * 年交易额
     */
    private String yearAmount;
    /**
     * 合作照片
     */
    private String cooperationImg;
    /**
     * 交易凭证
     */
    private String transactionReceipt;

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

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getYearAmount() {
        return yearAmount;
    }

    public void setYearAmount(String yearAmount) {
        this.yearAmount = yearAmount;
    }

    public String getCooperationImg() {
        return cooperationImg;
    }

    public void setCooperationImg(String cooperationImg) {
        this.cooperationImg = cooperationImg;
    }

    public String getTransactionReceipt() {
        return transactionReceipt;
    }

    public void setTransactionReceipt(String transactionReceipt) {
        this.transactionReceipt = transactionReceipt;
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

