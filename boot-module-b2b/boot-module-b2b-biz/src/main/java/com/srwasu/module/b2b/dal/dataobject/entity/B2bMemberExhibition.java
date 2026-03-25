package com.srwasu.module.b2b.dal.dataobject.entity;

import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.util.Date;

/**
 * 商户展会(B2bMemberExhibition)实体类
 *
 * @author makejava
 * @since 2024-01-11 14:26:24
 */
public class B2bMemberExhibition implements Serializable {
    private static final long serialVersionUID = -67370457696003797L;

    @TableId
    private Long id;
    /**
     * memberId
     */
    private Long comid;
    /**
     * 展会名称
     */
    private String exhibitionName;
    /**
     * 参展年份
     */
    private Integer exhibitionYear;
    /**
     * 展会月份
     */
    private Integer exhibitionMonth;
    /**
     * 展会国家
     */
    private String exhibitionCountry;
    /**
     * 展会详情
     */
    private String exhibitionContent;
    /**
     * 参展照片
     */
    private String exhibitionImg;

    private Date updateTime;

    private Date createTime;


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

    public String getExhibitionName() {
        return exhibitionName;
    }

    public void setExhibitionName(String exhibitionName) {
        this.exhibitionName = exhibitionName;
    }

    public Integer getExhibitionYear() {
        return exhibitionYear;
    }

    public void setExhibitionYear(Integer exhibitionYear) {
        this.exhibitionYear = exhibitionYear;
    }

    public Integer getExhibitionMonth() {
        return exhibitionMonth;
    }

    public void setExhibitionMonth(Integer exhibitionMonth) {
        this.exhibitionMonth = exhibitionMonth;
    }

    public String getExhibitionCountry() {
        return exhibitionCountry;
    }

    public void setExhibitionCountry(String exhibitionCountry) {
        this.exhibitionCountry = exhibitionCountry;
    }

    public String getExhibitionContent() {
        return exhibitionContent;
    }

    public void setExhibitionContent(String exhibitionContent) {
        this.exhibitionContent = exhibitionContent;
    }

    public String getExhibitionImg() {
        return exhibitionImg;
    }

    public void setExhibitionImg(String exhibitionImg) {
        this.exhibitionImg = exhibitionImg;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

}

