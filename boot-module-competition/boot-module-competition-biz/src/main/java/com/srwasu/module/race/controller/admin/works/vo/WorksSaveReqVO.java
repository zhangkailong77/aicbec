package com.srwasu.module.race.controller.admin.works.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
 

@Schema(description = " 竞赛管理后台 - 作品新增/修改 Request VO")
@Data
public class WorksSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "21588")
    private Integer id;

    @Schema(description = "赛事id", example = "30603")
    private Integer scheduleId;

    @Schema(description = "作品名", example = "芋艿")
    private String name;

    @Schema(description = "作品地址", example = "https://www.iocoder.cn")
    private String url;


    @Schema(description = "teamId", requiredMode = Schema.RequiredMode.REQUIRED, example = "21588")
    private Integer teamId;
    @Schema(description = "类型", example = "0是文字类型，1是视频")
    private Integer type;

}