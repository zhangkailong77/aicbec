package com.srwasu.module.shopee.controller.admin.bank.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - shopee-银行账户 Response VO")
@Data
@ExcelIgnoreUnannotated
public class BankRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "3915")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "s_id", example = "3622")
    @ExcelProperty("s_id")
    private Long sId;

    @Schema(description = "账户名称", example = "10488")
    @ExcelProperty("账户名称")
    private String bankCount;

    @Schema(description = "银行名称", example = "张三")
    @ExcelProperty("银行名称")
    private String bankName;

    @Schema(description = "银行账号")
    @ExcelProperty("银行账号")
    private String bankNum;

    @Schema(description = "余额")
    @ExcelProperty("余额")
    private String money;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "是否默认")
    @ExcelProperty("是否默认")
    private Integer flag;

}