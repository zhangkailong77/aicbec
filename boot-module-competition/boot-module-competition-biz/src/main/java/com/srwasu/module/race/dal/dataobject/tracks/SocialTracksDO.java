package com.srwasu.module.race.dal.dataobject.tracks;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author yxs
 * @description 社会赛道DO
 * @create 2025/7/4 10:30
 */
@Data
public class SocialTracksDO {
    private Long id;
    private String companyName;
    private String projectName;
    private String projectLeader;
    private String country;
    private String phone;
    private String email;
    private String certificateUrl;
    private String teamCommitmentUrl;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private Integer status;
}
