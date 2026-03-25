package com.srwasu.module.aliexpress.controller.admin.imagebank.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;

@Schema(description = "管理后台 - 速卖通-图片银行-详情新增/修改 Request VO")
@Data
public class ImageBankInfoSaveReqVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1616")
    private Long id;

    @Schema(description = "图片名称", example = "赵六")
    private String name;

    @Schema(description = "图片url", example = "https://www.iocoder.cn")
    private String url;

    @Schema(description = "分组主键", example = "12250")
    private Long groupId;

    @Schema(description = "文件主键", example = "12250")
    private Long fileId;

    @Schema(description = "创建者姓名", example = "芋艿")
    private String createName;

}