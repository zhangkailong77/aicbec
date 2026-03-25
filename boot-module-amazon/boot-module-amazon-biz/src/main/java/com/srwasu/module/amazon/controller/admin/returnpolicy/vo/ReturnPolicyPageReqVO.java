package com.srwasu.module.amazon.controller.admin.returnpolicy.vo;

import com.srwasu.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "亚马逊管理后台 - 退货信息设置分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ReturnPolicyPageReqVO extends PageParam {

    @Schema(description = "批准邮件,0不批准，1批准")
    private Integer emailEnable;

    @Schema(description = "退货申请规则，0批准每一个，1亚马逊自动批准符合，2亚马逊自动所有")
    private Integer rule;

    @Schema(description = "退货标准编号，0亚马逊生成，1自己生成")
    private Integer customRma;
    @Schema(description = "卖家id")
    private Integer sellerId;;

    @Schema(description = "生成时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date[] createTime;

}
