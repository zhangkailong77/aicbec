package com.srwasu.module.b2b.controller.admin.inquiry.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - b2b-询盘数据 Response VO")
@Data
@ExcelIgnoreUnannotated
public class InquiryRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "24978")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "询价单号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("询价单号")
    private Long inquiryNum;

    @Schema(description = "国家地区", example = "赵六")
    @ExcelProperty("国家地区")
    private String countryName;

    @Schema(description = "负责人id", example = "32328")
    @ExcelProperty("负责人id")
    private Long headPersonId;

    @Schema(description = "旗标")
    @ExcelProperty("旗标")
    private Integer flags;

    @Schema(description = "卖家消息")
    @ExcelProperty("卖家消息")
    private String sellMessage;

    @Schema(description = "单据状态 0 未读 1:已读 2:待确认 3:已下单 4:待支付", example = "2")
    @ExcelProperty("单据状态 0 未读 1:已读 2:待确认 3:已下单 4:待支付")
    private Integer status;

    @Schema(description = "分组信息", example = "10446")
    @ExcelProperty("分组信息")
    private Long groupId;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime updateTime;

    @Schema(description = "产品图片", example = "https://www.iocoder.cn")
    private String productImgUrl;



}