package com.srwasu.module.shopee.controller.admin.store.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - shopee-店铺分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class StorePageReqVO extends PageParam {

    @Schema(description = "卖家id", example = "11025")
    private Long sId;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "	商店名称", example = "赵六")
    private String storeName;

    @Schema(description = "logo")
    private String logo;

    @Schema(description = "商店介绍", example = "你说的对")
    private String description;

    @Schema(description = "卖家类型0个人1商家", example = "1")
    private Integer type;

    @Schema(description = "姓名", example = "赵六")
    private String name;

    @Schema(description = "身份证号码/护照号码")
    private String card;

}