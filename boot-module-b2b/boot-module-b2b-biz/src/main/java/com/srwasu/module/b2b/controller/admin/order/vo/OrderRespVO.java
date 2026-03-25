package com.srwasu.module.b2b.controller.admin.order.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - b2b-交易订单 Response VO")
@Data
@ExcelIgnoreUnannotated
public class OrderRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "12535")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "卖家id")
    @ExcelProperty("卖家id")
    private Long sellInfo;

    @Schema(description = "产品信息", example = "25047")
    @ExcelProperty("产品信息")
    private Long productId;

    @Schema(description = "订单金额")
    @ExcelProperty("订单金额")
    private Double orderMoney;

    @Schema(description = "出口/运输")
    @ExcelProperty("出口/运输")
    private Integer transFlag;

    @Schema(description = "状态", example = "1")
    @ExcelProperty("状态")
    private Integer status;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    private String sellName;

}