package com.srwasu.module.ozon.controller.admin.brand.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.Size;
import java.util.Date;

/**
 * @Author: lambyang
 * @CreateTime: 2025-02-06
 * @Description:
 * @Version: 1.0
 */
@Schema(description = "ozon - 品牌文件添加 Request DTO")
@Data
public class AddProductBrandFileDTO {

    @Schema(description = "品牌ID",required = true)
    private Long id;

    @Schema(description = "文件类型(直接传入类型名)",required = true)
    @Size(min = 1, max = 20, message = "文件类型长度必须在1到20之间")
    private String fileType;

    @Schema(description = "商标注册证编号",required = true)
    @Size(min = 1, max = 50, message = "商标注册证编号长度必须在1到50之间")
    private String registerCode;

    @Schema(description = "描述",required = true)
    @Size(min = 1, max = 100, message = "描述长度必须在1到100之间")
    private String fileDesc;

    @Schema(description = "签发方")
    private Date signParty;

    @Schema(description = "即将到期")
    private Date endTime;

    @Schema(description = "评论")
    private String comment;

    @Schema(description = "品牌文件")
    private String fileUrl;
}
