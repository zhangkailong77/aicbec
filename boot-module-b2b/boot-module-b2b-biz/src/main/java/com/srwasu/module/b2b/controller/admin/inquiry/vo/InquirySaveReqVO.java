package com.srwasu.module.b2b.controller.admin.inquiry.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import javax.validation.constraints.NotNull;
import java.util.*;

import java.util.*;

@Schema(description = "管理后台 - b2b-询盘数据新增/修改 Request VO")
@Data
public class InquirySaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "24978")
    private Long id;

    @Schema(description = "询价单号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "询价单号不能为空")
    private Long inquiryNum;

    @Schema(description = "国家地区", example = "赵六")
    private String countryName;

    @Schema(description = "负责人id", example = "32328")
    private Long headPersonId;

    @Schema(description = "旗标")
    private Integer flags;

    @Schema(description = "卖家消息")
    private String sellMessage;

    @Schema(description = "单据状态 0 未读 1:已读 2:待确认 3:已下单 4:待支付", example = "2")
    private Integer status;

    @Schema(description = "分组信息", example = "10446")
    private Long groupId;

    @Schema(description = "创建人", example = "10446")
    private Long creator;
    @Schema(description = "更新人", example = "10446")
    private Long updater;



}