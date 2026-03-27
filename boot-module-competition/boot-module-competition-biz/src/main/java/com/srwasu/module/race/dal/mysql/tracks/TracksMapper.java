package com.srwasu.module.race.dal.mysql.tracks;

import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.QueryWrapperX;
import com.srwasu.module.race.dal.dataobject.tracks.SchoolTracksDO;
import com.srwasu.module.race.dal.dataobject.tracks.SocialTracksDO;
import com.srwasu.module.race.controller.admin.tracks.vo.SocialTrackPageReqVO;
import com.srwasu.module.race.controller.admin.tracks.vo.SchoolTrackPageReqVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * @author yxs
 * @description 赛道操作
 * @create 2025/7/4 10:32
 */
@Mapper
public interface TracksMapper extends BaseMapperX<SocialTracksDO> {

    // 社会通道
    int insertSocialTrack(SocialTracksDO socialTracksDO);
    void deleteSocialTrackById(Long id);
    SocialTracksDO selectSocialTrackById(Long id);
    void updateSocialTrack(SocialTracksDO socialTracksDO);
    Long countSocialTracks(SocialTrackPageReqVO pageReqVO);
    List<SocialTracksDO> selectSocialTracks(SocialTrackPageReqVO pageReqVO);
    List<SocialTracksDO> selectAllSocialTracks();
    SocialTracksDO selectSocialByPhone(String phone);
    void updateSocialAttachmentByPhone(@Param("phone") String phone, @Param("teamCommitmentUrl") String teamCommitmentUrl);

    // 院校通道
    int insertSchoolTrack(SchoolTracksDO schoolTracksDO);
    void deleteSchoolTrackById(Long id);
    SchoolTracksDO selectSchoolTrackById(Long id);
    void updateSchoolTrack(SchoolTracksDO schoolTracksDO);
    int countSchoolTracks(SchoolTrackPageReqVO pageReqVO);
    List<SchoolTracksDO> selectSchoolTracks(SchoolTrackPageReqVO pageReqVO);
    List<SchoolTracksDO> selectAllSchoolTracks();
    SchoolTracksDO selectSchoolByPhone(String phone);
    void updateSchoolAttachmentByPhone(@Param("leaderPhone") String leaderPhone,
                                       @Param("teamPhotoUrl") String teamPhotoUrl,
                                       @Param("teamCommitmentUrl") String teamCommitmentUrl);
}
