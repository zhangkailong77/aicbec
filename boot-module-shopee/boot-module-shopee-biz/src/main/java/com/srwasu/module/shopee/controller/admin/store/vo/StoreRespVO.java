package com.srwasu.module.shopee.controller.admin.store.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - shopee-店铺 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StoreRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "31511")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "卖家id", example = "11025")
    @ExcelProperty("卖家id")
    private Long sId;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "	商店名称", example = "赵六")
    @ExcelProperty("	商店名称")
    private String storeName;

    @Schema(description = "logo")
    @ExcelProperty("logo")
    private String logo;

    @Schema(description = "商店介绍", example = "你说的对")
    @ExcelProperty("商店介绍")
    private String description;

    @Schema(description = "卖家类型0个人1商家", example = "1")
    @ExcelProperty("卖家类型0个人1商家")
    private Integer type;

    @Schema(description = "姓名", example = "赵六")
    @ExcelProperty("姓名")
    private String name;

    @Schema(description = "身份证号码/护照号码")
    @ExcelProperty("身份证号码/护照号码")
    private String card;

}