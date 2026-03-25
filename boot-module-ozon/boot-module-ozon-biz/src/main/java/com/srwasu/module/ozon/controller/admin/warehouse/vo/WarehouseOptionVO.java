package com.srwasu.module.ozon.controller.admin.warehouse.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * srwasu-cbec-null.java
 *
 * @author 这货不是酷盖
 * @date 2025/02/04
 **/
@Schema(description = "Ozon管理后台 - Ozon仓库选择选项")
@Data
public class WarehouseOptionVO {
    private Long id;
    private String name;

    public WarehouseOptionVO(Long id, String name) {
        this.id = id;
        this.name = name;
    }
}
