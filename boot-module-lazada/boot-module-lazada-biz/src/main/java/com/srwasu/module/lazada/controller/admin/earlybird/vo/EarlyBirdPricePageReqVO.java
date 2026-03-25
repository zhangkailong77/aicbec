package com.srwasu.module.lazada.controller.admin.earlybird.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import javax.validation.constraints.NotNull;
import com.srwasu.framework.common.pojo.PageParam;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - lazada早鸟价分页 Request VO")
@Data
public class EarlyBirdPricePageReqVO extends PageParam {

    @Schema(description = "店铺ID")
    private Long sId;

    @Schema(description = "商品ID")
    private Long productId;

    @Schema(description = "创建时间")
    private LocalDateTime[] createTime;
}
