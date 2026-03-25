package com.srwasu.module.race.service.tracks;


import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.race.controller.admin.tracks.vo.*;

import javax.validation.Valid;
import java.io.IOException;

/**
 * @author yxs
 * @description 报名通道服务接口
 * @create 2025/7/4 9:56
 */
public interface TrackService {
    // 社会通道操作

    /**
     * * 创建社会赛道团队
     * @param createReqVO
     * @return
     */
    Integer createSocialTrack(@Valid SocialTrackSaveReqVO createReqVO);

    /**
     * * 更新社会赛道团队
     * @param updateReqVO
     * @return
     */
    void updateSocialTrack(@Valid SocialTrackSaveReqVO updateReqVO);

    /**
     * * 删除社会赛道团队
     * @param id
     * @return
     */
    void deleteSocialTrack(Long id);

    /**
     * * 获得社会赛道团队
     * @param id
     * @return
     */
    SocialTrackRespVO getSocialTrackById(Long id);

    /**
     * * 获得社会赛道团队分页
     * @param pageReqVO
     * @return
     */
    PageResult<SocialTrackRespVO> getSocialTrackPage(SocialTrackPageReqVO pageReqVO);

    /**
     * * 审核社会赛道团队
     * @param socialTrackReviewRespVO
     * @return
     */
    Boolean reviewSocialTrack(SocialTrackReviewReqVO socialTrackReviewRespVO);

    /**
     * * 导出社会赛道团队
     * @param response
     * @throws IOException
     */
    // void exportSocialTrackExcel(HttpServletResponse response) throws IOException;


    // 院校通道操作
    /**
     * * 创建院校赛道团队
     * @param createReqVO
     * @return
     */
    Integer createSchoolTrack(SchoolTrackSaveReqVO createReqVO);
    /**
     * * 更新院校赛道团队
     * @param updateReqVO
     * @return
     */
    Boolean updateSchoolTrack(SchoolTrackSaveReqVO updateReqVO);
    /**
     * * 删除院校赛道团队
     * @param id
     * @return
     */
    Boolean deleteSchoolTrack(Long id);
    /**
     * * 获得院校赛道团队
     * @param id
     * @return
     */
    SchoolTrackRespVO getSchoolTrackById(Long id);
    /**
     * * 获得院校赛道团队分页
     * @param pageReqVO
     * @return
     */
    PageResult<SchoolTrackRespVO> getSchoolTrackPage(SchoolTrackPageReqVO pageReqVO);
    /**
     * * 导出院校赛道团队
     * @param response
     * @throws IOException
     */
    // void exportSchoolTrackExcel(HttpServletResponse response) throws IOException;
    /**
     * * 审核团队
     * @param reviewReqVO
     * @return
     */
    Boolean reviewSchoolTrack(SchoolTrackReviewReqVO reviewReqVO);

}
