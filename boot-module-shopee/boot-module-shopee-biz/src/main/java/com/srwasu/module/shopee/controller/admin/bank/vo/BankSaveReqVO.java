package com.srwasu.module.shopee.controller.admin.bank.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;

@Schema(description = "管理后台 - shopee-银行账户新增/修改 Request VO")
@Data
public class BankSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "3915")
    private Long id;

    @Schema(description = "s_id", example = "3622")
    private Long sId;

    @Schema(description = "账户名称", example = "10488")
    private String bankCount;

    @Schema(description = "银行名称", example = "张三")
    private String bankName;

    @Schema(description = "银行账号")
    private String bankNum;

    @Schema(description = "余额")
    private String money;

    @Schema(description = "是否默认")
    private Integer flag;

}