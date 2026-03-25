package com.srwasu.module.tiktok.controller.admin.activity.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.srwasu.module.tiktok.dal.dataobject.activitygift.ActivityGiftDO;
import com.srwasu.module.tiktok.dal.dataobject.activityproducts.ActivityProductsDO;
import com.srwasu.module.tiktok.dal.dataobject.vouchersetting.VoucherSettingDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - tiktok促销活动 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ActivityRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "10439")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "活动类型 0产品折扣 1闪购 2买的多省的多 3购买赠礼 4 运费折扣 5优惠券 6 捆绑交易", example = "2")
    @ExcelProperty("活动类型 0产品折扣 1闪购 2买的多省的多 3购买赠礼 4 运费折扣 5优惠券 6 捆绑交易")
    private Integer type;
    @Schema(description = "卖家id", example = "1")
    private Integer sellerId;
    @Schema(description = "促销活动名称", example = "芋艿")
    @ExcelProperty("促销活动名称")
    private String name;

    @Schema(description = "开始使用期限")
    @ExcelProperty("开始使用期限")
    private LocalDateTime beginTime;

    @Schema(description = "结束使用期限")
    @ExcelProperty("结束使用期限")
    private LocalDateTime endTime;

    @Schema(description = "折扣类型(折扣活动） 0折扣百分比 1固定价格", example = "1")
    @ExcelProperty("折扣类型(折扣活动） 0折扣百分比 1固定价格")
    private Integer discountType;

    @Schema(description = "智能折扣（用于折扣活动） 0未开启 1开启 ", example = "5723")
    @ExcelProperty("智能折扣（用于折扣活动） 0未开启 1开启 ")
    private Integer discountSmartDiscount;

    @Schema(description = "显示频道(用于闪购) 0是所有频道 1是仅限直播")
    @ExcelProperty("显示频道(用于闪购) 0是所有频道 1是仅限直播")
    private String sanDisplayChannel;

    @Schema(description = "促销时间类型(闪购使用） 0是立即生效 1是安排时间", example = "1")
    @ExcelProperty("促销时间类型(闪购使用） 0是立即生效 1是安排时间")
    private Integer sanPromotionType;

    @Schema(description = "持续时间（闪购）分钟数")
    @ExcelProperty("持续时间（闪购）分钟数")
    private Integer sanDurationTime;

    @Schema(description = "买多省多一级 ，其中数量和折扣用,分开")
    @ExcelProperty("买多省多一级 ，其中数量和折扣用,分开")
    private String buyTier1;

    @Schema(description = "买多省多二级 ，其中数量和折扣用,分开")
    @ExcelProperty("买多省多二级 ，其中数量和折扣用,分开")
    private String buyTier2;

    @Schema(description = "限制 0无限次 1限制一次")
    @ExcelProperty("限制 0无限次 1限制一次")
    private Integer useLimit;

    @Schema(description = "(买多省多）预算")
    @ExcelProperty("(买多省多）预算")
    private BigDecimal buyBudget;

    @Schema(description = "促销时间类型 0是不确定 1是具体时间", example = "1")
    @ExcelProperty("促销时间类型 0是不确定 1是具体时间")
    private Integer shippingPromotionType;

    @Schema(description = "发货地区类型（运费） 0所有区域 1指定区域", example = "2")
    @ExcelProperty("发货地区类型（运费） 0所有区域 1指定区域")
    private Integer shippingType;

    @Schema(description = "发货地址 用,隔开")
    @ExcelProperty("发货地址 用,隔开")
    private String shippingAreas;

    @Schema(description = "运费折扣类型 0免运费 1部分折扣", example = "1")
    @ExcelProperty("运费折扣类型 0免运费 1部分折扣")
    private Integer shippingDiscountType;

    @Schema(description = "运费折扣值")
    @ExcelProperty("运费折扣值")
    private BigDecimal shippingDiscounts;

    @Schema(description = "运费折扣标准 0无限制 1最低消费 2最小购买数量")
    @ExcelProperty("运费折扣标准 0无限制 1最低消费 2最小购买数量")
    private Integer shippingCriteria;

    @Schema(description = "最低消费额")
    @ExcelProperty("最低消费额")
    private BigDecimal shippingMinMoney;

    @Schema(description = "最低购买数量", example = "26289")
    @ExcelProperty("最低购买数量")
    private Integer shippingMinCount;

    @Schema(description = "适用于类型 0整个商店 1部分产品")
    @ExcelProperty("适用于类型 0整个商店 1部分产品")
    private Integer appliesTo;

    @Schema(description = "优惠券类型 0常规 1卖家新客户 2 重复客户 3创造者专属 4 聊天券", example = "2")
    @ExcelProperty("优惠券类型 0常规 1卖家新客户 2 重复客户 3创造者专属 4 聊天券")
    private Integer voucherType;

    @Schema(description = "常规优惠券类型 0普通 1现场互动券", example = "1")
    @ExcelProperty("常规优惠券类型 0普通 1现场互动券")
    private Integer voucherInType;

    @Schema(description = "展示频道 0所有频道 1购物中心", example = "1")
    @ExcelProperty("展示频道 0所有频道 1购物中心")
    private Integer voucherChannelType;

    @Schema(description = "优惠券有效期类型 0是天数 1是具体日期")
    @ExcelProperty("优惠券有效期类型 0是天数 1是具体日期")
    private Integer voucherValidityPeriod;

    @Schema(description = "优惠券开始日期")
    @ExcelProperty("优惠券开始日期")
    private LocalDateTime voucherStartTime;

    @Schema(description = "优惠券结束日期")
    @ExcelProperty("优惠券结束日期")
    private LocalDateTime voucherEndTime;

    @Schema(description = "创建者用户名或者ID")
    @ExcelProperty("创建者用户名或者ID")
    private String voucherCreator;

    @Schema(description = "捆绑优惠券中最多购买数量，0是无限制，非0就是限制数量", example = "3354")
    @ExcelProperty("捆绑优惠券中最多购买数量，0是无限制，非0就是限制数量")
    private Integer voucherMaxCount;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
    @Schema(description = "赠礼活动关联信息list", example = "{}")
    private List<ActivityGiftDO> activityGiftDOList;
    @Schema(description = "优惠券活动关联信息list", example = "{}")
    private List<VoucherSettingDO> voucherSettingDOList;
    @Schema(description = "促销活动产品关联信息list", example = "{}")
    private List<ActivityProductsDO> activityProductsDOList;
}