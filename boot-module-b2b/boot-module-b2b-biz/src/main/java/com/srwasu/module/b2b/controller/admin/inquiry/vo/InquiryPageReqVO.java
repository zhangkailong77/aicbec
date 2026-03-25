package com.srwasu.module.b2b.controller.admin.inquiry.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - b2b-询盘数据分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class InquiryPageReqVO extends PageParam {

    @Schema(description = "询价单号")
    private Long inquiryNum;

    @Schema(description = "国家地区", example = "赵六")
    private String countryName;

    @Schema(description = "负责人id", example = "32328")
    private Long headPersonId;

    @Schema(description = "旗标")
    private Integer flags;

    @Schema(description = "卖家消息")
    private String sellMessage;

    @Schema(description = "单据状态 0 未读 1:已读 2:待确认 3:已下单 4:待支付", example = "2")
    private Integer status;

    @Schema(description = "分组信息", example = "10446")
    private Long groupId;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "创建人", example = "10446")
    private Long creator;

    @Schema(description = "更新时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] updateTime;

    @Schema(description = "排序字段", example = "10446")
    private String orderCloumn;

    @Schema(description = "排序顺序", example = "10446")
    private String orderBy;

    @Schema(description = "开始时间", example = "13274")
    private String beginTime;

    @Schema(description = "结束时间", example = "13274")
    private String endTime;



}