package com.srwasu.module.lazada.controller.admin.wholesaleprice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - Lazada批发价格新增/修改 Request VO")
@Data
public class WholesalePriceSaveReqVO {

    @Schema(description = "id", example = "15753")
    private Long id;

    @Schema(description = "s_id", example = "31892")
    private Long sId;

    @Schema(description = "批发促销名称", example = "批发促销名称")
    private String name;

    @Schema(description = "批发促销使用开始时间")
    private LocalDateTime useBeginTime;

    @Schema(description = "批发促销使用结束时间")
    private LocalDateTime useEndTime;

    @Schema(description = "最低消费金额", example = "100")
    private Double limitMin;

    @Schema(description = "最高优惠金额", example = "20")
    private Double limitMax;

    @Schema(description = "梯度价格层级")
    private List<PriceTier> priceTiers;

    @Schema(description = "创建者", example = "admin")
    private String creator;

    @Schema(description = "更新者", example = "admin")
    private String updater;

    @Schema(description = "是否删除", example = "false")
    private Boolean deleted;

    @Schema(description = "状态", example = "0")
    private Integer status;
    @Schema(description = "商品id")
    private Long productId;

    @Data
    public static class PriceTier {
        @Schema(description = "最小数量", example = "10")
        private Integer minQuantity;

        @Schema(description = "价格", example = "8.0")
        private Double price;
    }
}
