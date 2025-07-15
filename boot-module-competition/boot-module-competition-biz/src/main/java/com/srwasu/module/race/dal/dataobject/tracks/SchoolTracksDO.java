package com.srwasu.module.race.dal.dataobject.tracks;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author yxs
 * @description 院校赛道DO
 * @create 2025/7/4 10:30
 */
@Data
public class SchoolTracksDO {
    private Long id;
    private String schoolName;
    private String schoolLeaderName;
    private String schoolLeaderOffice;
    private String country;
    private String phone;
    private String email;
    private String registrationFormUrl;
    private String certificateUrl;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private Integer status;
}
