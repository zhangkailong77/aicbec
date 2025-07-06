package com.srwasu.module.race.controller.admin.tracks.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.srwasu.framework.common.pojo.PageParam;

/**
 * @author yxs
 * @description 校园赛道分页请求VO
 * @create 2025/7/4 10:30
 */
@Schema(description = "竞赛管理后台 - 校园赛道队伍分页 Request VO")
@Data
public class SchoolTrackPageReqVO extends PageParam {
    @Schema(description = "学校名称", example = "xx学校")
    private String schoolName;
    @Schema(description = "学校负责人", example = "张三")
    private String schoolLeaderName;
    @Schema(description = "学校负责人职务", example = "负责人")
    private String schoolLeaderOffice;
    @Schema(description = "审核状态",  example = "0, 1, 2")
    private Integer status;
}