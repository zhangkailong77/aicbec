package com.srwasu.module.tiktok.controller.admin.productimgref.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - TikTok-商品图片关联分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TikTokProductImgRefPageReqVO extends PageParam {

    @Schema(description = "商品id", example = "26754")
    private Long productId;

    @Schema(description = "文件id", example = "15562")
    private Long fileId;

    @Schema(description = "是否代表图（0否 1是）")
    private Boolean isMain;

    @Schema(description = "创建人姓名", example = "张三")
    private String createName;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}