package com.srwasu.module.b2b.controller.admin.rfqmaketprice.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - b2b-rfq市场报价价格信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RfqMaketPricePageReqVO extends PageParam {

    @Schema(description = "产品名称", example = "张三")
    private String productName;

    @Schema(description = "产品编号")
    private String productCode;

    @Schema(description = "产品详情")
    private String productInfo;

    @Schema(description = "产品图片", example = "https://www.iocoder.cn")
    private String productImgUrl;

    @Schema(description = "装运条款")
    private String shippingTerms;

    @Schema(description = "港口")
    private String port;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    @Schema(description = "报价有效期")
    private LocalDateTime period;

    @Schema(description = "货币单位")
    private String unit;

    @Schema(description = "数量单位")
    private String numberUnit;

    @Schema(description = "付款方式", example = "1")
    private String payType;

    @Schema(description = "区间价格json格式", example = "1721")
    private String intervalPrice;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createDate;

    @Schema(description = "区间价格json格式", example = "1721")
    private Long creator;

}