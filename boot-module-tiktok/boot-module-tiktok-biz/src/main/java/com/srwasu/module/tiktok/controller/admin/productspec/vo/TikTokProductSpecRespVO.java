package com.srwasu.module.tiktok.controller.admin.productspec.vo;

import com.srwasu.module.tiktok.controller.admin.productspecdetail.vo.TikTokProductSpecDetailRespVO;
import com.srwasu.module.tiktok.controller.admin.productspecdetail.vo.TikTokProductSpecDetailSaveReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 商品规格 Response VO")
@Data
@ExcelIgnoreUnannotated
public class TikTokProductSpecRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "23366")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "规格名称;规格名称", example = "张三")
    @ExcelProperty("规格名称;规格名称")
    private String specName;

    @Schema(description = "是否添加图片;0 否 1 是")
    @ExcelProperty("是否添加图片;0 否 1 是")
    private Boolean addImage;

    @Schema(description = "关联商品ID", example = "17901")
    @ExcelProperty("关联商品ID")
    private Long productId;

    @Schema(description = "创建人姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("创建人姓名")
    private String createName;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
    @Schema(description = "规格明细", example = "[]")
    @ExcelProperty("规格明细")
    private List<TikTokProductSpecDetailRespVO> specDetailList;

}