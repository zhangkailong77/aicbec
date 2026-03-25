package com.srwasu.module.ozon.controller.admin.brand.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.Size;

/**
 * @Author: lambyang
 * @CreateTime: 2025-02-06
 * @Description:
 * @Version: 1.0
 */
@Schema(description = "ozon - 品牌添加 Request DTO")
@Data
public class AddProductBrandDTO {

    @Schema(description = "品牌名称", required = true)
    @Size(min = 1,max = 20,message = "品牌名称长度必须在1到20之间")
    private String name;

    @Schema(description = "品牌分类ID", required = true)
    private Long categoryId;

    @Schema(description = "品牌logo地址", required = true)
    private String logoUrl;

    @Schema(description = "品牌产品链接", required = true)
    private String productUrl;

    @Schema(description = "审核备注")
    private String remark;

    @Schema(description = "团队ID",required = true)
    private Long storeId;

    @Schema(description = "比赛ID",required = true)
    private Long matchId;
}
