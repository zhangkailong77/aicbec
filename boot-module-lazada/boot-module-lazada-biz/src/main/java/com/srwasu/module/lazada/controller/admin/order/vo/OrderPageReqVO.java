package com.srwasu.module.lazada.controller.admin.order.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - lazada-订单分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OrderPageReqVO extends PageParam {

    @Schema(description = "s_id", example = "19139")
    private Long sId;

    @Schema(description = "订单名称")
    private String title;

    @Schema(description = "购买人")
    private String owner;

    @Schema(description = "金额", example = "9367")
    private BigDecimal price;

    @Schema(description = "银行")
    private String bank;

    @Schema(description = "状态 0处理中 1已发货  -3有争议 -2接受退货 -4 待发货 -5 退款申请中 ", example = "2")
    private String status;

    @Schema(description = "中文状态")
    private String statusChinese;

    @Schema(description = "所有渠道")
    private String chanel;

    @Schema(description = "订单编号")
    private String orderNumber;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "打印出货单状态")
    private String printFlag;

    @Schema(description = "申请原因", example = "不好")
    private String reason;

    @Schema(description = "退款金额")
    private String refundAmount;

    @Schema(description = "赔偿金额")
    private String compensationAmount;

    @Schema(description = "申请解决方案", example = "2")
    private String refundType;

    @Schema(description = "0争议1:接受")
    private Integer flag;

    @Schema(description = "正向物流")
    private String logistics;

    @Schema(description = "商品图片")
    private String productImg;

    @Schema(description = "规格")
    private String specifications;

}