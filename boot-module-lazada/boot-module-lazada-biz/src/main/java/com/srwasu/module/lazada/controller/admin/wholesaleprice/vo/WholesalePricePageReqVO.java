package com.srwasu.module.lazada.controller.admin.wholesaleprice.vo;

import lombok.*;
import java.time.LocalDateTime;
import javax.validation.constraints.*;

import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;

@Schema(description = "批发价格分页查询请求 VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WholesalePricePageReqVO extends PageParam {

    @Schema(description = "s_id", example = "114")
    private Long sId;

    @Schema(description = "批发促销名称", example = "夏季促销")
    private String name;

    @Schema(description = "批发促销使用期限开始时间")
    private LocalDateTime[] useBeginTime;

    @Schema(description = "批发促销使用期限结束时间")
    private LocalDateTime[] useEndTime;

    @Schema(description = "产品ID", example = "12345")
    private Long productId;

    @Schema(description = "是否删除", example = "0")
    private Boolean deleted;
}
