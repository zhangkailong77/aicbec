package com.srwasu.module.amazon.controller.admin.returnpolicy.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Schema(description = "亚马逊管理后台 - 退货信息设置 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ReturnPolicyRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "15561")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "批准邮件,0不批准，1批准")
    @ExcelProperty("批准邮件,0不批准，1批准")
    private Integer emailEnable;

    @Schema(description = "退货申请规则，0批准每一个，1亚马逊自动批准符合，2亚马逊自动所有")
    @ExcelProperty("退货申请规则，0批准每一个，1亚马逊自动批准符合，2亚马逊自动所有")
    private Integer rule;

    @Schema(description = "退货标准编号，0亚马逊生成，1自己生成")
    @ExcelProperty("退货标准编号，0亚马逊生成，1自己生成")
    private Integer customRma;
    @Schema(description = "卖家id")
    private Integer sellerId;;
    @Schema(description = "生成时间")
    @ExcelProperty("生成时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date createTime;

}
