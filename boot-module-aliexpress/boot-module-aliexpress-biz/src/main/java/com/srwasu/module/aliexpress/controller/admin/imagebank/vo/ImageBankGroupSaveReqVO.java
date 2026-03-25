package com.srwasu.module.aliexpress.controller.admin.imagebank.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 速卖通-图片银行-分组新增/修改 Request VO")
@Data
public class ImageBankGroupSaveReqVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "10992")
    private Long id;

    @Schema(description = "分组名", example = "赵六")
    private String groupName;

    @Schema(description = "创建者姓名", example = "张三")
    private String createName;

}