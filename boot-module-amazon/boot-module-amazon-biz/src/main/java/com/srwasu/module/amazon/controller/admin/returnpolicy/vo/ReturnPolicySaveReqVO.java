package com.srwasu.module.amazon.controller.admin.returnpolicy.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "亚马逊管理后台 - 退货信息设置新增/修改 Request VO")
@Data
public class ReturnPolicySaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "15561")
    private Integer id;

    @Schema(description = "批准邮件,0不批准，1批准")
    private Integer emailEnable;

    @Schema(description = "退货申请规则，0批准每一个，1亚马逊自动批准符合，2亚马逊自动所有")
    private Integer rule;
    @Schema(description = "卖家id")
    private Integer sellerId;;
    @Schema(description = "退货标准编号，0亚马逊生成，1自己生成")
    private Integer customRma;

}
