package com.srwasu.module.ozon.controller.admin.warehouse.dto;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.srwasu.module.ozon.controller.admin.method.vo.DeliveryMethodRespVO;
import com.srwasu.module.ozon.controller.admin.warehouse.vo.OzonAddressVO;
import com.srwasu.module.ozon.controller.admin.warehouse.vo.OzonDayVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
import java.util.List;

/**
 * @author 这货不是酷盖
 */
@Schema(description = "Ozon管理后台 - Ozon仓库 Response VO")
@Data
@ExcelIgnoreUnannotated
public class WarehouseRespDTO {

    @Schema(description = "仓库ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30231")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "仓库名称", example = "芋艿")
    @ExcelProperty("仓库名称")
    private String name;

    @Schema(description = "仓库电话", example = "+86 1234567890")
    @ExcelProperty("仓库电话")
    private String phone;

    @Schema(description = "仓库地址")
    @ExcelProperty("仓库地址")
    private OzonAddressVO address;

    @Schema(description = "仓库状态", example = "draft, archived, active")
    @ExcelProperty("仓库状态")
    private String status;

    @Schema(description = "准备时间", example = "5")
    @ExcelProperty("准备时间")
    private Integer preparationTime;

    @Schema(description = "工作日")
    @ExcelProperty("工作日")
    private List<OzonDayVO> workDays;

    @Schema(description = "退货处理方式", example = "destroy, return")
    @ExcelProperty("退货处理方式")
    private String returnHandling;

    @Schema(description = "退货物流方式", example = "IML, TFS")
    @ExcelProperty("退货物流方式")
    private String returnLogistics;

    @Schema(description = "退货地址")
    @ExcelProperty("退货地址")
    private OzonAddressVO returnAddress;

    @Schema(description = "退货电话", example = "+86 1234567890")
    @ExcelProperty("退货电话")
    private String returnPhone;

    @Schema(description = "退货收件人", example = "John Doe")
    @ExcelProperty("退货收件人")
    private String returnAddressee;

    @Schema(description = "库存中具有唯一 Ozon ID的商品数量")
    @ExcelProperty("Ozon商品数量")
    private Integer ozonProductCount;

    @Schema(description = "已断货商品数量")
    @ExcelProperty("断货商品数量")
    private Integer soldOutCount;

    @Schema(description = "可用配送方式")
    private List<DeliveryMethodRespVO> deliveryMethods;

    @Schema(description = "是否有错误")
    private Boolean isError;


    @Schema(description = "生成时间")
    @ExcelProperty("生成时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

}

