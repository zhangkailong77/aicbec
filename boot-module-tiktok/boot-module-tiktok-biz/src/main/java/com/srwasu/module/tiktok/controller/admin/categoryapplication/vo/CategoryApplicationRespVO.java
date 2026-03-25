package com.srwasu.module.tiktok.controller.admin.categoryapplication.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.srwasu.module.tiktok.dal.dataobject.categoryapplicationdetail.CategoryApplicationDetailDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - tiktok商品分类资质申请 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CategoryApplicationRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "5814")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "商业登记证url,可用,隔开")
    @ExcelProperty("商业登记证url,可用,隔开")
    private String ssm;
    @Schema(description = "卖家id", example = "1")
    private Integer sellerId;
    @Schema(description = "商业登记证到期日")
    @ExcelProperty("商业登记证到期日")
    private LocalDateTime ssmEndTime;

    @Schema(description = "授权委托书url,可用,隔开")
    @ExcelProperty("授权委托书url,可用,隔开")
    private String powerAttorney;

    @Schema(description = "授权委托书结束日期")
    @ExcelProperty("授权委托书结束日期")
    private LocalDateTime pEndTime;

    @Schema(description = "发票url,可用,隔开")
    @ExcelProperty("发票url,可用,隔开")
    private String invoice;

    @Schema(description = "产品注册号或合格证url")
    @ExcelProperty("产品注册号或合格证url")
    private String certification;

    @Schema(description = "审核状态 0未审核 1通过 2 未通过 ", example = "2")
    @ExcelProperty("审核状态 0未审核 1通过 2 未通过 ")
    private Integer status;

    @Schema(description = "分类名称 用,隔开", example = "芋艿")
    @ExcelProperty("分类名称 用,隔开")
    private String categoryName;

    @Schema(description = "创建人姓名;创建人姓名", example = "王五")
    @ExcelProperty("创建人姓名;创建人姓名")
    private String createName;

    @Schema(description = "创建时间;创建时间")
    @ExcelProperty("创建时间;创建时间")
    private LocalDateTime createTime;
    @Schema(description = "关联资质数据list", example = "")
    private List<CategoryApplicationDetailDO> categoryApplicationDetailDOList;
}