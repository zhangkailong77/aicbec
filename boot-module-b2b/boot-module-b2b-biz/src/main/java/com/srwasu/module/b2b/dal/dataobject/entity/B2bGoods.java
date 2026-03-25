package com.srwasu.module.b2b.dal.dataobject.entity;

import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.util.Date;

/**
 * 商品(B2bGoods)实体类
 *
 * @author makejava
 * @since 2024-01-11 14:26:24
 */
public class B2bGoods implements Serializable {
    private static final long serialVersionUID = 382097374640382301L;

    @TableId
    private Long id;

    private String title;

    private Long categoryId;

    private Long comid;
    /**
     * 曝光次数
     */
    private Integer exposureNum;
    /**
     * 产品分组
     */
    private Integer productLayering;
    /**
     * 运费模板
     */
    private Integer freightTemplateId;

    private Date gmtCreate;

    private Date gmtUpdate;

    private Integer groupId;
    /**
     * 产品图片
     */
    private String img;
    /**
     * 产品可溯源性
     */
    private Integer isCommodityTraceability;
    /**
     * 自定义服务
     */
    private Integer isCustomizedServices;
    /**
     * 关键词
     */
    private String keywords;
    /**
     * 包装方式
     */
    private String packingMethod;
    /**
     * 包装图片
     */
    private String packingPicture;
    /**
     * 价格
     */
    private Double price;

    private Integer status;
    /**
     * 计量单位
     */
    private String unit;

    private Integer spuNumber;

    private Integer spuType;
    /**
     * 产品描述
     */
    private String detail;
    /**
     * 市场地区
     */
    private String languageMarket;

    private String content;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public Long getComid() {
        return comid;
    }

    public void setComid(Long comid) {
        this.comid = comid;
    }

    public Integer getExposureNum() {
        return exposureNum;
    }

    public void setExposureNum(Integer exposureNum) {
        this.exposureNum = exposureNum;
    }

    public Integer getProductLayering() {
        return productLayering;
    }

    public void setProductLayering(Integer productLayering) {
        this.productLayering = productLayering;
    }

    public Integer getFreightTemplateId() {
        return freightTemplateId;
    }

    public void setFreightTemplateId(Integer freightTemplateId) {
        this.freightTemplateId = freightTemplateId;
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

    public Integer getGroupId() {
        return groupId;
    }

    public void setGroupId(Integer groupId) {
        this.groupId = groupId;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public Integer getIsCommodityTraceability() {
        return isCommodityTraceability;
    }

    public void setIsCommodityTraceability(Integer isCommodityTraceability) {
        this.isCommodityTraceability = isCommodityTraceability;
    }

    public Integer getIsCustomizedServices() {
        return isCustomizedServices;
    }

    public void setIsCustomizedServices(Integer isCustomizedServices) {
        this.isCustomizedServices = isCustomizedServices;
    }

    public String getKeywords() {
        return keywords;
    }

    public void setKeywords(String keywords) {
        this.keywords = keywords;
    }

    public String getPackingMethod() {
        return packingMethod;
    }

    public void setPackingMethod(String packingMethod) {
        this.packingMethod = packingMethod;
    }

    public String getPackingPicture() {
        return packingPicture;
    }

    public void setPackingPicture(String packingPicture) {
        this.packingPicture = packingPicture;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public Integer getSpuNumber() {
        return spuNumber;
    }

    public void setSpuNumber(Integer spuNumber) {
        this.spuNumber = spuNumber;
    }

    public Integer getSpuType() {
        return spuType;
    }

    public void setSpuType(Integer spuType) {
        this.spuType = spuType;
    }

    public String getDetail() {
        return detail;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }

    public String getLanguageMarket() {
        return languageMarket;
    }

    public void setLanguageMarket(String languageMarket) {
        this.languageMarket = languageMarket;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

}

