package com.srwasu.module.aliexpress.controller.admin.goods.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author huanx
 * @date 2024/1/16 10:44
 */
@Data
public class AliExpGoodsImgsVO {

    @Schema(description = "主键id", example = "23238")
    private Long id;

    @Schema(description = "文件id", example = "30880")
    private Long fileId;

//    @Schema(description = "是否代表图（0否 1是）")
//    private Integer isMain;

    @Schema(description = "文件url", example = "123.png")
    private String url;

    @Schema(description = "删除符，默认false", example = "1")
    private Boolean deleted = false;

}
