package com.srwasu.module.lazada.controller.admin.activity.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.srwasu.module.lazada.dal.dataobject.activitygoods.LazadaActivityGoodsDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - lazada折扣 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ActivityRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "31176")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "s_id", example = "29757")
    @ExcelProperty("s_id")
    private Long sId;

    @Schema(description = "名称", example = "李四")
    @ExcelProperty("名称")
    private String name;

    @Schema(description = "开始时间")
    @ExcelProperty("开始时间")
    private String beginTime;

    @Schema(description = "结束时间")
    @ExcelProperty("结束时间")
    private String endTime;

    @Schema(description = "0促销1套装2加购3商店限时选购", example = "1")
    @ExcelProperty("0促销1套装2加购3商店限时选购")
    private Integer type;

    @Schema(description = "关联商品逗号分隔")
    @ExcelProperty("关联商品逗号分隔")
    private String goodsIds;

    @Schema(description = "折扣类型0折扣巴仙率 1固定折扣金额2套装价格", example = "2")
    @ExcelProperty("折扣类型0折扣巴仙率 1固定折扣金额2套装价格")
    private String discountType;

    @Schema(description = "阶梯数据")
    @ExcelProperty("阶梯数据")
    private String discountValue;

    @Schema(description = "购买限制")
    @ExcelProperty("购买限制")
    private Integer limited;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "促销类型0加购折扣1赠品满最低消费")
    @ExcelProperty("促销类型0加购折扣1赠品满最低消费")
    private Integer promotion;

    @Schema(description = "赠品规则 满1获得2赠品 1，2")
    @ExcelProperty("赠品规则 满1获得2赠品 1，2")
    private String promotionValue;

    @Schema(description = "批次设定-折扣", example = "5275")
    @ExcelProperty("批次设定-折扣")
    private String batchDiscount;

    @Schema(description = "批次设定-促销库存 0不更新1无限制2设定限制")
    @ExcelProperty("批次设定-促销库存 0不更新1无限制2设定限制")
    private Integer batchAmountFlag;

    @Schema(description = "批次设定-购买限制 0不更新1无限制2设定限制")
    @ExcelProperty("批次设定-购买限制 0不更新1无限制2设定限制")
    private Integer batchBuy;

    @Schema(description = "批次设定-促销库存")
    @ExcelProperty("批次设定-促销库存")
    private Integer batchAmount;

    @Schema(description = "批次设定-购买限制")
    @ExcelProperty("批次设定-购买限制")
    private Integer batchBuyFlag;

    @Schema(description = "商品活动库存")
    @ExcelProperty("商品活动库存")
    private Integer activityAmount;


    private List<LazadaActivityGoodsDO> goods;


    private Integer status;

}