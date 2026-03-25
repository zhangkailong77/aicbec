package com.srwasu.module.tiktok.controller.admin.productspec.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 商品规格分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TikTokProductSpecPageReqVO extends PageParam {

    @Schema(description = "规格名称;规格名称", example = "张三")
    private String specName;

    @Schema(description = "是否添加图片;0 否 1 是")
    private Boolean addImage;

    @Schema(description = "关联商品ID", example = "17901")
    private Long productId;

    @Schema(description = "创建人姓名", example = "王五")
    private String createName;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}