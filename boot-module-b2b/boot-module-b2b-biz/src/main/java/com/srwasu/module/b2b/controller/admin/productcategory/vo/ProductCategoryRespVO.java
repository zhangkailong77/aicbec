package com.srwasu.module.b2b.controller.admin.productcategory.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - b2b-产品类目 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProductCategoryRespVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "21761")
    @ExcelProperty("主键id")
    private Long id;

    @Schema(description = "类别名称", example = "李四")
    @ExcelProperty("类别名称")
    private String name;

    @Schema(description = "父级id", example = "27355")
    @ExcelProperty("父级id")
    private Long parentId;

    @Schema(description = "排序")
    @ExcelProperty("排序")
    private Integer sort;

    @Schema(description = "状态", example = "1")
    @ExcelProperty("状态")
    private Boolean status;

    @Schema(description = "级别")
    @ExcelProperty("级别")
    private Boolean level;

    @Schema(description = "图片url", example = "https://www.iocoder.cn")
    @ExcelProperty("图片url")
    private String url;

    @Schema(description = "子节点ids(含自己)")
    @ExcelProperty("子节点ids(含自己)")
    private String childNodes;

    @Schema(description = "创建者姓名", example = "王五")
    @ExcelProperty("创建者姓名")
    private String createName;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}