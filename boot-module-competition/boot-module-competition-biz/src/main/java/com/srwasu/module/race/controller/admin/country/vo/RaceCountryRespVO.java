package com.srwasu.module.race.controller.admin.country.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author yxs
 * @description 功能描述
 * @create 2025/7/7 13:53
 */
@Data
@Schema(description = " 竞赛管理后台 - 队伍国家信息 Response VO")
public class RaceCountryRespVO {
    @Schema(description = "国家代码", example = "CN")
    private String countryCode;
    @Schema(description = "国家名称(中文)", example = "中国")
    private String countryNameZh;
    @Schema(description = "国家名称(英文)", example = "China")
    private String countryNameEn;
    @Schema(description = "国家电话区号", example = "+86")
    private String dialCode;
}
