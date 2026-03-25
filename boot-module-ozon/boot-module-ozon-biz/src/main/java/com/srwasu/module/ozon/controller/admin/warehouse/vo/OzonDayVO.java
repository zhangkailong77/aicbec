package com.srwasu.module.ozon.controller.admin.warehouse.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;


/**
 * srwasu-cbec-null.java
 *
 * @author 这货不是酷盖
 * @date 2025/02/05
 **/

@Schema(description = "Ozon管理后台 - Ozon工作日")
@Data
public class OzonDayVO {

    @Schema(description = "月份")
    private String month;

    @Schema(description = "日期")
    private String date;

}
