package com.srwasu.module.b2b.dal.dataobject.entity;

import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.util.Date;

/**
 * 最小库存单元(B2bSku)实体类
 *
 * @author makejava
 * @since 2024-01-11 14:27:59
 */
public class B2bSku implements Serializable {
    private static final long serialVersionUID = -22851598958441653L;

    @TableId
    private Long id;
    /**
     * 类型
     */
    private String skuName;

    private Long spuId;

    private Long comid;

    private String stock;

    private Double price;

    private String img;

    private Integer spuNumber;

    private String isEnable;

    private Date gmtCreate;

    private Date gmtUpdate;

    private String isMandatory;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSkuName() {
        return skuName;
    }

    public void setSkuName(String skuName) {
        this.skuName = skuName;
    }

    public Long getSpuId() {
        return spuId;
    }

    public void setSpuId(Long spuId) {
        this.spuId = spuId;
    }

    public Long getComid() {
        return comid;
    }

    public void setComid(Long comid) {
        this.comid = comid;
    }

    public String getStock() {
        return stock;
    }

    public void setStock(String stock) {
        this.stock = stock;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public Integer getSpuNumber() {
        return spuNumber;
    }

    public void setSpuNumber(Integer spuNumber) {
        this.spuNumber = spuNumber;
    }

    public String getIsEnable() {
        return isEnable;
    }

    public void setIsEnable(String isEnable) {
        this.isEnable = isEnable;
    }

    public Date getGmtCreate() {
        return gmtCreate;
    }

    public void setGmtCreate(Date gmtCreate) {
        this.gmtCreate = gmtCreate;
    }

    public Date getGmtUpdate() {
        return gmtUpdate;
    }

    public void setGmtUpdate(Date gmtUpdate) {
        this.gmtUpdate = gmtUpdate;
    }

    public String getIsMandatory() {
        return isMandatory;
    }

    public void setIsMandatory(String isMandatory) {
        this.isMandatory = isMandatory;
    }

}

