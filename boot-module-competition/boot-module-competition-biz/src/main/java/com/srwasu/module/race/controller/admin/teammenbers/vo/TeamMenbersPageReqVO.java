package com.srwasu.module.race.controller.admin.teammenbers.vo;

import com.srwasu.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = " 竞赛管理后台 - 参赛队员团队关联表	分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TeamMenbersPageReqVO extends PageParam {

    @Schema(description = "团队id", example = "20174")
    private Integer tid;

    @Schema(description = "参赛人id", example = "13784")
    private Integer uid;

    @Schema(description = "班级")
    private String classes;
    @Schema(description = "类型，1是队长，0是队员")
    private Integer type;
    /**
     * 手机号
     */
    @Schema(description = "手机号")
    private String phone;
    /**
     * 姓名昵称
     */
    @Schema(description = "姓名昵称")
    private String nickname;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}