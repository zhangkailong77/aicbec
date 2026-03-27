package com.srwasu.module.race.dal.dataobject.tracks;

import io.swagger.v3.oas.annotations.media.Schema;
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
    private String teamName;
    private String leaderName;
    private String leaderCountry;
    private String leaderPhone;
    private String leaderEmail;
    private String memberName1;
    private String memberCountry1;
    private String memberSchool1;
    private String memberName2;
    private String memberCountry2;
    private String memberSchool2;
    private String memberName3;
    private String memberCountry3;
    private String memberSchool3;
    private String memberName4;
    private String memberCountry4;
    private String memberSchool4;
    private String teacherName1;
    private String teacherPhone1;
    private String teacherCollege1;
    private String teacherOffice1;
    private String teacherName2;
    private String teacherPhone2;
    private String teacherCollege2;
    private String teacherOffice2;
    private String certificateUrl;
    private String teamPhotoUrl;
    private String teamCommitmentUrl;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
