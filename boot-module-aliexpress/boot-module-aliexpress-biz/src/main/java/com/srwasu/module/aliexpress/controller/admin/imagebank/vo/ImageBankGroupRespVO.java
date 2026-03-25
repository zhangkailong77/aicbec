package com.srwasu.module.aliexpress.controller.admin.imagebank.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 速卖通-图片银行-分组 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ImageBankGroupRespVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "10992")
    @ExcelProperty("主键id")
    private Long id;

    @Schema(description = "分组名", example = "赵六")
    @ExcelProperty("分组名")
    private String groupName;

    @Schema(description = "创建者姓名", example = "张三")
    @ExcelProperty("创建者姓名")
    private String createName;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}