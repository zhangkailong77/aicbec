package com.srwasu.module.race.controller.admin.schedules.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Schema(description = " 竞赛管理后台 - 导出ReqVO")
@Data
public class ExportRequest {

    @Schema(description = "导出ReqVo列表")
    private List<getDetailRespVO> getDetailResp;

}
