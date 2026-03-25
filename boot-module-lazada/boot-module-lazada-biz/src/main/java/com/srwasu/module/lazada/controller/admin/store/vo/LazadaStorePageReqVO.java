package com.srwasu.module.lazada.controller.admin.store.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - lazada-店铺分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class LazadaStorePageReqVO extends PageParam {

    @Schema(description = "卖家id", example = "4270")
    private Long sId;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "	商店名称", example = "李四")
    private String storeName;

    @Schema(description = "logo")
    private String logo;

    @Schema(description = "商店介绍", example = "你猜")
    private String description;

    @Schema(description = "卖家类型0个人1商家", example = "2")
    private Integer type;

    @Schema(description = "店铺名称", example = "芋艿")
    private String name;

    @Schema(description = "身份证号码/护照号码")
    private String card;

    @Schema(description = "店铺英文名称")
    private String nameEnglish;

    @Schema(description = "店铺连接")
    private String stroeLink;

    @Schema(description = "店铺粉丝券显示模式")
    private String showModel;

    @Schema(description = "banner图")
    private String banner;

}