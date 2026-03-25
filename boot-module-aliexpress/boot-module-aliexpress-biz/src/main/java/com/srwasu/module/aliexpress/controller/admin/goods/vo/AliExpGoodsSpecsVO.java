package com.srwasu.module.aliexpress.controller.admin.goods.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author huanx
 * @date 2024/1/16 10:56
 */
@Data
public class AliExpGoodsSpecsVO {

    @Schema(description = "主键id,存在时更新，不存在时新增", example = "26829")
    private Long id;

    @Schema(description = "规格序号",example = "1")
    private Integer specCode;

    @Schema(description = "规格名称", example = "尺码")
    private String specName;

    @Schema(description = "规格详情（逗号分割）",example = "35,36")
    private String specValue;

    @Schema(description = "删除符,默认false", example = "false")
    private Boolean deleted = false;


}
