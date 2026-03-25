package com.srwasu.module.b2b.controller.admin.maketcategory.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;


@Schema(description = "管理后台 - b2b-市场类目新增/修改 Request VO")
@Data
public class MaketCategorySaveReqVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "23475")
    private Long id;

    @Schema(description = "类别名称", example = "张三")
    private String name;

    @Schema(description = "父级id", example = "14967")
    private Long parentId;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "状态", example = "1")
    private Boolean status;

    @Schema(description = "级别")
    private Boolean level;

    @Schema(description = "图片url", example = "https://www.iocoder.cn")
    private String url;

    @Schema(description = "子节点ids(含自己)")
    private String childNodes;

    @Schema(description = "创建者姓名", example = "李四")
    private String createName;

}