package com.srwasu.module.race.controller.admin.jury.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = " 竞赛管理后台 - 用户-评委关联信息表	分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class JuryPageReqVO extends PageParam {

    @Schema(description = "评委id", example = "24860")
    private Integer uid;

    @Schema(description = "公司单位")
    private String company;

    @Schema(description = "职务")
    private String job;

    @Schema(description = "电话")
    private String phone;

    @Schema(description = "所在地")
    private String address;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "名称")
    private String nickname;


    @Schema(description = "uidList")
    private List<Long> iudList;



}