package com.srwasu.module.tiktok.controller.admin.productcategory.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 商品分类分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TikTokProductCategoryPageReqVO extends PageParam {

    @Schema(description = "分类名称", example = "王五")
    private String categoryName;

    @Schema(description = "创建人姓名;创建人姓名", example = "王五")
    private String createName;

    @Schema(description = "创建时间;创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}