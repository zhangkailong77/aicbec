package com.srwasu.module.b2b.dal.dataobject.entity;

import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.util.Date;

/**
 * 合作厂家(B2bCooperativeFactory)实体类
 *
 * @author makejava
 * @since 2024-01-11 14:26:13
 */
public class B2bCooperativeFactory implements Serializable {
    private static final long serialVersionUID = -25082811098981762L;

    @TableId
    private Long id;
    /**
     * memberId
     */
    private Long comid;
    /**
     * 工厂名
     */
    private String factoryName;
    /**
     * 合同
     */
    private String contract;
    /**
     * 合作年限
     */
    private Integer cooperationYears;
    /**
     * 上年合作金额
     */
    private String cooperationAmount;
    /**
     * 合作工厂供应详细
     */
    private String detail;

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

    public String getFactoryName() {
        return factoryName;
    }

    public void setFactoryName(String factoryName) {
        this.factoryName = factoryName;
    }

    public String getContract() {
        return contract;
    }

    public void setContract(String contract) {
        this.contract = contract;
    }

    public Integer getCooperationYears() {
        return cooperationYears;
    }

    public void setCooperationYears(Integer cooperationYears) {
        this.cooperationYears = cooperationYears;
    }

    public String getCooperationAmount() {
        return cooperationAmount;
    }

    public void setCooperationAmount(String cooperationAmount) {
        this.cooperationAmount = cooperationAmount;
    }

    public String getDetail() {
        return detail;
    }

    public void setDetail(String detail) {
        this.detail = detail;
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

