package com.srwasu.module.b2b.dal.dataobject.entity;

import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.util.Date;

/**
 * 最小售卖规格(B2bSpuAttribute)实体类
 *
 * @author makejava
 * @since 2024-01-11 14:26:15
 */
public class B2bSpuAttribute implements Serializable {
    private static final long serialVersionUID = 732084594998691049L;

    @TableId
    private Long id;

    private Long spuId;
    /**
     * 原产地
     */
    private String attribute;

    private String attrEnglishName;

    private String attributeValue;

    private Date gmtUpdate;

    private String gmtCreate;

    private Integer comid;

    private String isMandatory;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getSpuId() {
        return spuId;
    }

    public void setSpuId(Long spuId) {
        this.spuId = spuId;
    }

    public String getAttribute() {
        return attribute;
    }

    public void setAttribute(String attribute) {
        this.attribute = attribute;
    }

    public String getAttrEnglishName() {
        return attrEnglishName;
    }

    public void setAttrEnglishName(String attrEnglishName) {
        this.attrEnglishName = attrEnglishName;
    }

    public String getAttributeValue() {
        return attributeValue;
    }

    public void setAttributeValue(String attributeValue) {
        this.attributeValue = attributeValue;
    }

    public Date getGmtUpdate() {
        return gmtUpdate;
    }

    public void setGmtUpdate(Date gmtUpdate) {
        this.gmtUpdate = gmtUpdate;
    }

    public String getGmtCreate() {
        return gmtCreate;
    }

    public void setGmtCreate(String gmtCreate) {
        this.gmtCreate = gmtCreate;
    }

    public Integer getComid() {
        return comid;
    }

    public void setComid(Integer comid) {
        this.comid = comid;
    }

    public String getIsMandatory() {
        return isMandatory;
    }

    public void setIsMandatory(String isMandatory) {
        this.isMandatory = isMandatory;
    }

}

