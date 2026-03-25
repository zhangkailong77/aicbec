package com.srwasu.module.tiktok.controller.admin.productspec.vo;

import com.srwasu.module.tiktok.controller.admin.productspecdetail.vo.TikTokProductSpecDetailSaveReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import javax.validation.constraints.NotEmpty;
import java.util.List;

@Schema(description = "管理后台 - 商品规格新增/修改 Request VO")
@Data
public class TikTokProductSpecSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "23366")
    private Long id;

    @Schema(description = "规格名称;规格名称", example = "张三")
    private String specName;

    @Schema(description = "是否添加图片;0 否 1 是")
    private Boolean addImage;

    @Schema(description = "关联商品ID", example = "17901")
    private Long productId;

    @Schema(description = "创建人姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotEmpty(message = "创建人姓名不能为空")
    private String createName;
    @Schema(description = "规格明细", example = "[]")
    private List<TikTokProductSpecDetailSaveReqVO> specDetailList;


}