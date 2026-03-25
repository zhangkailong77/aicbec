package com.srwasu.module.aliexpress.controller.admin.freighttemplate.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 速卖通-物流模板分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AliExpFreightTemplatePageReqVO extends PageParam {

    @Schema(description = "物流名称（中文）", example = "李四")
    private String expressCnhName;

    @Schema(description = "物流名称（英文）", example = "李四")
    private String expressEngName;

    @Schema(description = "模板名称", example = "张三")
    private String name;

    @Schema(description = "到达时间类型", example = "2")
    private Integer arrivalTimeType;

    @Schema(description = "自定义送达时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] arrivalTime;

    @Schema(description = "运达时间")
    private Integer arrivalDay;

//    @Schema(description = "运费设置名称")
//    private Integer freightTemplateCode;

    @Schema(description = "运费设置类型", example = "1")
    private Integer freightTemplateType;

    @Schema(description = "运费金额", example = "1048")
    private BigDecimal freightPrice;

    @Schema(description = "创建人姓名", example = "李四")
    private String createName;

    private Long creator;
    private Long teamId;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "是否设为默认 0否（默认）1是", example = "1")
    private Integer isDefault;
    private Date startTime;
}