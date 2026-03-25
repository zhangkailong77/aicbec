package com.srwasu.module.aliexpress.controller.admin.goods.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;

@Schema(description = "管理后台 - 速卖通-商品图片关联新增/修改 Request VO")
@Data
public class GoodsImgRefSaveReqVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "23238")
    private Long id;

    @Schema(description = "商品id", example = "24374")
    private Long goodsId;

    @Schema(description = "文件id", example = "30880")
    private Long fileId;

    @Schema(description = "是否代表图（0否 1是）")
    private Boolean isMain;

    @Schema(description = "创建人姓名", example = "赵六")
    private String createName;

}