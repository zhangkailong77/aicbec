package com.srwasu.module.ozon.controller.admin.certificate.dto;


import com.srwasu.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @Author: lambyang
 * @CreateTime: 2025-01-21
 * @Description:
 * @Version: 1.0
 */
@Schema(description = "管理后台 - ozon证书分页 Request DTO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class QueryCertificateDTO extends PageParam {

    @Schema(description = "证书类型")
    private Integer type;

    @Schema(description = "筛选类型(1=货号，2=证书编号)")
    private Integer fifterType;

    @Schema(description = "搜索内容")
    private String query;

    @Schema(description = "团队ID",required = true)
    private Long storeId;

    @Schema(description = "比赛ID",required = true)
    private Long matchId;
}
