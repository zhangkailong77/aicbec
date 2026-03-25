package com.srwasu.module.aliexpress.controller.admin.freighttemplate.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;
import static com.srwasu.framework.common.util.date.DateUtils.TIME_ZONE_DEFAULT;

@Schema(description = "管理后台 - 速卖通-物流模板新增/修改 Request VO")
@Data
public class AliExpFreightTemplateSaveReqVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "27403")
    private Integer id;
    @Schema(description = "队伍id", requiredMode = Schema.RequiredMode.REQUIRED, example = "27403")
    private Long teamId;

    @Schema(description = "物流名称（中文）", example = "李四")
    private String expressCnhName;

    @Schema(description = "物流名称（英文）", example = "李四")
    private String expressEngName;

    @Schema(description = "模板名称", example = "张三")
    private String name;

    @Schema(description = "到达时间类型", example = "1 承诺运达时间 2 自定义运达时间")
    private Integer arrivalTimeType;

    @Schema(description = "到达时间设置选择：自定义到达时间时传")
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, timezone = TIME_ZONE_DEFAULT)
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime arrivalTime;

    @Schema(description = "到达时间设置选择：承诺运达时间时传")
    private Integer arrivalDay;

//    @Schema(description = "运费设置名称")
//    private Integer freightTemplateCode;

    @Schema(description = "运费设置类型", example = "1 标准运费、2 卖家承担运费、3 自定义运费")
    private Integer freightTemplateType;

    @Schema(description = "运费金额", example = "运费设置类型选择自定义运费时传参")
    private BigDecimal freightPrice;

    @Schema(description = "创建人姓名", example = "不用传")
    private String createName;

    @Schema(description = "是否设为默认 0否（默认）1是", example = "0")
    private Integer isDefault;

}