package com.srwasu.module.aliexpress.controller.admin.order.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.srwasu.module.aliexpress.controller.admin.buyerinfo.vo.BuyerInfoRespVO;
import com.srwasu.module.aliexpress.controller.admin.sellerinfo.vo.SellerInfoRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;
import static com.srwasu.framework.common.util.date.DateUtils.TIME_ZONE_DEFAULT;

@Schema(description = "管理后台 - 速卖通-订单 Response VO")
@Data
@ExcelIgnoreUnannotated
public class OrderRespVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "4473")
    @ExcelProperty("主键id")
    private Long id;

    @Schema(description = "订单编号")
    @ExcelProperty("订单编号")
    private String orderNo;
    @Schema(description = "商品ID")
    @ExcelProperty("商品")
    private Long goodsId;
    @Schema(description = "数量")
    @ExcelProperty("数量")
    private Integer num;

    @Schema(description = "卖家主键", example = "23857")
    @ExcelProperty("卖家主键")
    private Long sellerId;
    @Schema(description = "卖家信息", example = "{}")
    private SellerInfoRespVO sellerInfo;
    @Schema(description = "总金额", example = "3481")
    @ExcelProperty("总金额")
    private BigDecimal amountPrice;

    @Schema(description = "订单状态：0 待付款 1 待发货 2 待收货 3 已完成", example = "1")
    @ExcelProperty("订单状态")
    private Integer status;

    @Schema(description = "邮费", example = "22159")
    @ExcelProperty("邮费")
    private BigDecimal freightPrice;

    @Schema(description = "折扣活动减免", example = "1786")
    @ExcelProperty("折扣活动减免")
    private BigDecimal discountedPrice;

    @Schema(description = "实付价", example = "29207")
    @ExcelProperty("实付价")
    private BigDecimal actualPrice;

    @Schema(description = "创建者姓名", example = "赵六")
    @ExcelProperty("创建者姓名")
    private String createName;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, timezone = TIME_ZONE_DEFAULT)
    private LocalDateTime createTime;
    @Schema(description = "买家主键", example = "23857")
    @ExcelProperty("买家主键")
    private Long buyerId;
    @Schema(description = "买家信息", example = "{}")
    private BuyerInfoRespVO buyerInfo;
    @Schema(description = "付款时间", example = "2024-01-21 12:12:12")
    @ExcelProperty("付款时间")
    private LocalDateTime payTime;


    /**
     * 商品名称
     */
    @Schema(description = "商品名称")
    @ExcelProperty("商品名称")
    private String goodsTitle;
    /**
     * 商品图片
     */
    @Schema(description = "商品图片,多个用,分开")
    @ExcelProperty("商品图片")
    private String goodsImg;
    @Schema(description = "商品列表展示图片")
    @ExcelProperty("商品列表展示图片")
    private String goodsFirImg;
    /**
     * 销售方式
     */
    @Schema(description = "销售方式，和商品表保持一致")
    @ExcelProperty("销售方式")
    private String saleType;
    /**
     * 库存扣减方式
     */
    @Schema(description = "库存扣减方式，和商品表保持一致")
    @ExcelProperty("库存扣减方式")
    private String inventoryReduceType;
    /**
     * 零售价
     */
    @Schema(description = "零售价")
    @ExcelProperty("零售价")
    private String retailPrice;

    /**
     * 买家
     */
    @Schema(description = "买家名称")
    @ExcelProperty("买家名称")
    private String buyerName;


}