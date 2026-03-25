package com.srwasu.module.tiktok.controller.admin.activitygift.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - tiktok促销活动创建赠送礼物关联分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ActivityGiftPageReqVO extends PageParam {

    @Schema(description = "购买数量达标即可获得礼物", example = "7326")
    private Integer count;

    @Schema(description = "促销活动id", example = "1217")
    private Long activityId;

    @Schema(description = "商品名称", example = "赵六")
    private String productName;

    @Schema(description = "变体名称，比如32g 64g 128g")
    private String 
variation;

    @Schema(description = "原价", example = "29708")
    private BigDecimal actualPrice;

    @Schema(description = "库存")
    private BigDecimal amount;

    @Schema(description = "每个订单索赔数量")
    private Integer claimPerOrder;

    @Schema(description = "总索赔限额")
    private BigDecimal totalClaim;

    @Schema(description = "状态 0未使用 1可使用", example = "1")
    private Integer status;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "等级 1和2级")
    private Integer level;

}