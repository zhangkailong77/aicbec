package com.srwasu.module.tiktok.controller.admin.sellerapplication.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - tiktok卖家资质 Response VO")
@Data
@ExcelIgnoreUnannotated
public class SellerApplicationRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "81")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "公司名称", example = "王五")
    @ExcelProperty("公司名称")
    private String companyName;

    @Schema(description = "公司注册文件图片url ")
    @ExcelProperty("公司注册文件图片url ")
    private String imgs;
    @Schema(description = "卖家id", example = "1")
    private Integer sellerId;
    @Schema(description = "到期时间")
    @ExcelProperty("到期时间")
    private LocalDateTime endTime;

    @Schema(description = "公司注册号码")
    @ExcelProperty("公司注册号码")
    private String number;

    @Schema(description = "业务类型", example = "2")
    @ExcelProperty("业务类型")
    private String type;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}