package com.srwasu.module.aliexpress.controller.admin.order.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 速卖通-订单分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OrderPageReqVO extends PageParam {

    @Schema(description = "订单编号")
    private String orderNo;

    @Schema(description = "数量")
    private Integer num;

    @Schema(description = "卖家主键", example = "23857")
    private Long sellerId;

    @Schema(description = "总金额", example = "3481")
    private BigDecimal amountPrice;

    @Schema(description = "订单状态", example = "1")
    private String status;

    @Schema(description = "邮费", example = "22159")
    private BigDecimal freightPrice;

    @Schema(description = "折扣活动减免", example = "1786")
    private BigDecimal discountedPrice;

    @Schema(description = "实付价", example = "29207")
    private BigDecimal actualPrice;

    @Schema(description = "创建者姓名", example = "赵六")
    private String createName;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}