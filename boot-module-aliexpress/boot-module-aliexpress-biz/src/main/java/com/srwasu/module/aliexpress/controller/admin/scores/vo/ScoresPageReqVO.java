package com.srwasu.module.aliexpress.controller.admin.scores.vo;

import com.srwasu.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 速卖通发货退货计分分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ScoresPageReqVO extends PageParam {

    @Schema(description = "退货分数")
    private BigDecimal tScore;
    @Schema(description = "退货分数1")
    private BigDecimal tScore1;
    @Schema(description = "退货分数2")
    private BigDecimal tScore2;

    @Schema(description = "发货分数")
    private BigDecimal fScore;

    @Schema(description = "创建者姓名", example = "李四")
    private String createName;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}