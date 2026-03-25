package com.srwasu.module.ozon.controller.admin.certificate.vo;


import lombok.Data;

import java.util.Date;

/**
 * @Author: lambyang
 * @CreateTime: 2025-01-21
 * @Description:
 * @Version: 1.0
 */
@Data
public class PageCertificateVO {

    private Long id;

    private String name;

    private String code;

    private String type;

    private String docUrl;

    private String status;

    private String startTime;

    private String endTime;

    private Integer productNum;

    private String productRefuseNum = "-";
}
