package com.srwasu.module.lazada.controller.admin.activity.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - lazada折扣分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ActivityPageReqVO extends PageParam {

    @Schema(description = "s_id", example = "29757")
    private Long sId;

    @Schema(description = "名称", example = "李四")
    private String name;

    @Schema(description = "开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private String[] beginTime;

    @Schema(description = "结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private String[] endTime;

    @Schema(description = "0促销1套装2加购3商店限时选购", example = "1")
    private Integer type;

    @Schema(description = "关联商品逗号分隔")
    private String goodsIds;

    @Schema(description = "折扣类型0折扣巴仙率 1固定折扣金额2套装价格", example = "2")
    private String discountType;

    @Schema(description = "阶梯数据")
    private String discountValue;

    @Schema(description = "购买限制")
    private Integer limited;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "促销类型0加购折扣1赠品满最低消费")
    private Integer promotion;

    @Schema(description = "赠品规则 满1获得2赠品 1，2")
    private String promotionValue;

    @Schema(description = "批次设定-折扣", example = "5275")
    private String batchDiscount;

    @Schema(description = "批次设定-促销库存 0不更新1无限制2设定限制")
    private Integer batchAmountFlag;

    @Schema(description = "批次设定-购买限制 0不更新1无限制2设定限制")
    private Integer batchBuy;

    @Schema(description = "批次设定-促销库存")
    private Integer batchAmount;

    @Schema(description = "批次设定-购买限制")
    private Integer batchBuyFlag;

    @Schema(description = "商品活动库存")
    private Integer activityAmount;

    private Integer status;

    private String productName;

    private String productCode;

}