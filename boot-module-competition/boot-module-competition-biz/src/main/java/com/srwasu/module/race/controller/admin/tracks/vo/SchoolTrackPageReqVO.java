package com.srwasu.module.race.controller.admin.tracks.vo;

import lombok.Data;
import com.srwasu.framework.common.pojo.PageParam;

/**
 * @author yxs
 * @description 校园赛道分页请求VO
 * @create 2025/7/4 10:30
 */
@Data
public class SchoolTrackPageReqVO extends PageParam {
    private String schoolName;
    private String schoolLeaderName;
    private String schoolLeaderOffice;
    private Integer status;
}