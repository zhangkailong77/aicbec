package com.srwasu.module.ozon.controller.admin.warehouse.dto;

import com.srwasu.module.ozon.controller.admin.warehouse.vo.OzonAddressVO;
import com.srwasu.module.ozon.controller.admin.warehouse.vo.OzonDayVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author 这货不是酷盖
 */
@Schema(description = "Ozon管理后台 - Ozon仓库新增/修改 Request VO")
@Data
public class WarehouseSaveReqDTO {

    @Schema(description = "仓库名称", example = "颜值立方")
    private String name;

    @Schema(description = "仓库电话", example = "+1 234567890")
    private String phone;

    @Schema(description = "仓库地址")
    private OzonAddressVO address;

    @Schema(description = "准备时间", example = "5")
    private Integer preparationTime;

    @Schema(description = "工作日")
    private List<OzonDayVO> workDays;

    @Schema(description = "退货处理方式", example = "destroy")
    private String returnHandling;

    @Schema(description = "退货物流方式", example = "IML")
    private String returnLogistics;

    @Schema(description = "退货地址")
    private OzonAddressVO returnAddress;

    @Schema(description = "退货电话", example = "234567890")
    private String returnPhone;

    @Schema(description = "退货收件人", example = "John Doe")
    private String returnAddressee;

    @Schema(description = "比赛ID", example = "123")
    private Long matchId;

    @Schema(description = "店铺ID", example = "123")
    private Long storeId;

    @Schema(description = "是否启用与仓库电话一致", example = "true")
    private Boolean isSamePhone;

    @Schema(description = "是否启用与仓库地址一致", example = "true")
    private Boolean isSameAddress;

    @Schema(description = "是否启用与公司名称一致", example = "false")
    private Boolean isSameCompany;
}

