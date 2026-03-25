package com.srwasu.module.ozon.controller.admin.login.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author: lambyang
 * @CreateTime: 2025-02-10
 * @Description:
 * @Version: 1.0
 */
@Data
@Schema(description = "修改店铺入参")
public class UpdateStoreDTO {

    @Schema(description = "ID",required = true)
    private Long id;

    @Schema(description = "店铺名称",required = true)
    private String storeName;
}
