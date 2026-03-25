package com.srwasu.module.shopee.controller.admin.address.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - shioee发货地址 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AddressRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "6305")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "卖家id", example = "9084")
    @ExcelProperty("卖家id")
    private Long sId;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "名字", example = "张三")
    @ExcelProperty("名字")
    private String name;

    @Schema(description = "电话")
    @ExcelProperty("电话")
    private String phone;

    @Schema(description = "地址")
    @ExcelProperty("地址")
    private String address;

    @Schema(description = "预设地址0否1是")
    @ExcelProperty("预设地址0否1是")
    private int flag1;

    @Schema(description = "取货地址0否1是")
    @ExcelProperty("取货地址0否1是")
    private int flag2;

    @Schema(description = "退货地址0否1是")
    @ExcelProperty("退货地址0否1是")
    private int flag3;


    @Schema(description = "邮编")
    private String postalCode;

    private String area;

}