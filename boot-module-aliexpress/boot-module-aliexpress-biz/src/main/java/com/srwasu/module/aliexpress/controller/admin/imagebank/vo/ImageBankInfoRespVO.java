package com.srwasu.module.aliexpress.controller.admin.imagebank.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 速卖通-图片银行-详情 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ImageBankInfoRespVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1616")
    @ExcelProperty("主键id")
    private Long id;

    @Schema(description = "图片名称", example = "赵六")
    @ExcelProperty("图片名称")
    private String name;

    @Schema(description = "图片url", example = "https://www.iocoder.cn")
    @ExcelProperty("图片url")
    private String url;

    @Schema(description = "分组主键", example = "12250")
    @ExcelProperty("分组主键")
    private Long groupId;
    @Schema(description = "文件主键", example = "12250")
    @ExcelProperty("文件主键")
    private Long fileId;

    @Schema(description = "创建者姓名", example = "芋艿")
    @ExcelProperty("创建者姓名")
    private String createName;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}