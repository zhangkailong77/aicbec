package com.srwasu.module.amazon.controller.admin.notices.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.*;

import java.util.*;

@Schema(description = "亚马逊管理后台 - 公告新增/修改 Request VO")
@Data
public class NoticesSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "24294")
    private Integer id;

    @Schema(description = "标题")
    private String title;

    @Schema(description = "1默认使用中")
    private Integer enable;

    @Schema(description = "内容")
    private String content;

}
