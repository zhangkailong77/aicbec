package com.srwasu.module.tiktok.controller.admin.productspecdetail.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 商品规格详情分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TikTokProductSpecDetailPageReqVO extends PageParam {

    @Schema(description = "规格ID", example = "1275")
    private Integer specId;

    @Schema(description = "选项名称", example = "王五")
    private String optionName;

    @Schema(description = "选项图片")
    private String optionImage;

    @Schema(description = "创建人姓名", example = "张三")
    private String createName;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}