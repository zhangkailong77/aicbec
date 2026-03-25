package com.srwasu.module.ozon.controller.admin.brand.vo;


import lombok.Data;

import java.util.Date;

/**
 * @Author: lambyang
 * @CreateTime: 2025-02-06
 * @Description:
 * @Version: 1.0
 */
@Data
public class ProductBrandFileVO {

    private Long id;

    private String name;

    private String fileType;

    private String registerCode;

    private String fileDesc;

    private String status;

    private Date createTime;

    private Date signParty;

    private Date endTime;

    private String comment;

    private String fileUrl;
}
