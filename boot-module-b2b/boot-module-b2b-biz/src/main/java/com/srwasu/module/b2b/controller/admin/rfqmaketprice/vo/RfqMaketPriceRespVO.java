package com.srwasu.module.b2b.controller.admin.rfqmaketprice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - b2b-rfq市场报价价格信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class RfqMaketPriceRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "23582")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "产品名称", example = "张三")
    @ExcelProperty("产品名称")
    private String productName;

    @Schema(description = "产品编号")
    @ExcelProperty("产品编号")
    private String productCode;

    @Schema(description = "产品详情")
    @ExcelProperty("产品详情")
    private String productInfo;

    @Schema(description = "产品图片", example = "https://www.iocoder.cn")
    @ExcelProperty("产品图片")
    private String productImgUrl;

    @Schema(description = "装运条款")
    @ExcelProperty("装运条款")
    private String shippingTerms;

    @Schema(description = "港口")
    @ExcelProperty("港口")
    private String port;

    @Schema(description = "报价有效期")
    @ExcelProperty("报价有效期")
    private LocalDateTime period;

    @Schema(description = "货币单位")
    @ExcelProperty("货币单位")
    private String unit;

    @Schema(description = "数量单位")
    @ExcelProperty("数量单位")
    private String numberUnit;

    @Schema(description = "付款方式", example = "1")
    @ExcelProperty("付款方式")
    private String payType;

    @Schema(description = "区间价格json格式", example = "1721")
    @ExcelProperty("区间价格json格式")
    private String intervalPrice;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createDate;

}