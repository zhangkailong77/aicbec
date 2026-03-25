package com.srwasu.module.tiktok.controller.admin.categoryapplicationdetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - tiktok商品分类资质申请详细新增/修改 Request VO")
@Data
public class CategoryApplicationDetailSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "3664")
    private Long id;

    @Schema(description = "商业登记证url,可用,隔开")
    private String ssm;

    @Schema(description = "商业登记证到期日")
    private LocalDateTime ssmEndTime;
    @Schema(description = "商业登记证到期日")
    private LocalDateTime powerEndTime;

    @Schema(description = "授权委托书结束日期")
    private LocalDateTime pEndTime;

    @Schema(description = "发票url,可用,隔开")
    private String invoice;

    @Schema(description = "产品注册号或合格证url")
    private String certification;

    @Schema(description = "审核状态 0未审核 1通过 2 未通过 ", example = "2")
    private Integer status;

    @Schema(description = "分类名称 用,隔开", example = "王五")
    private String categoryName;

    @Schema(description = "创建人姓名;创建人姓名", example = "张三")
    private String createName;

    @Schema(description = "资质申请id", example = "17394")
    private Long categoryId;

    @Schema(description = "标题名")
    private String title;

}