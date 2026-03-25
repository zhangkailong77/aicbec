package com.srwasu.module.ozon.controller.admin.certificate.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * @Author: lambyang
 * @CreateTime: 2025-01-21
 * @Description:
 * @Version: 1.0
 */
@Schema(description = "ozon - 证书修改 Request DTO")
@Data
public class UpdateCertificateDTO {

    @Schema(description = "ID",example = "1", required = true)
    private Long id;

    @Schema(description = "证书类型ID",example = "1", required = true)
    private Long typeId;

    @Schema(description = "证书标准ID",example = "8")
    private Long typeChildrenId;

    @Schema(description = "证书名称", required = true)
    private String name;

    @Schema(description = "文件编号", required = true)
    private String code;

    @Schema(description = "发出日期", required = true)
    private Date startTime;

    @Schema(description = "过期日期")
    private Date endTime;

    @Schema(description = "是否是无期限")
    private Integer isMaxTime;

    @Schema(description = "证书扫描件路径", required = true)
    private String docUrl;

    @Schema(description = "添加证书的商品ID（多个,隔开）",example = "1,2,3")
    private String productIds;

    @Schema(description = "比赛ID")
    private Long matchId;

    @Schema(description = "商家ID")
    private Long storeId;

}
