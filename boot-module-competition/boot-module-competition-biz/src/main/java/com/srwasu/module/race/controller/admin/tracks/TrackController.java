package com.srwasu.module.race.controller.admin.tracks;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.race.controller.admin.tracks.vo.*;
import com.srwasu.module.race.service.tracks.TrackService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.security.PermitAll;
import javax.validation.Valid;


import static com.srwasu.framework.common.pojo.CommonResult.success;

/**
 * @author yxs
 * @description 报名通道接口
 * @create 2025/7/4 9:55
 */
@Tag(name = " 竞赛管理后台 - 报名赛道")
@RestController
@RequestMapping("/race/tracks")
@Validated
public class TrackController {

    @Autowired
    private TrackService trackService;

    // 社会通道接口
    @PostMapping("/social/create")
    @Operation(summary = "创建社会赛道队伍")
    // @NoOperateLog
    @PermitAll
    public CommonResult<Integer> createSocialTrack(@RequestBody @Valid SocialTrackSaveReqVO createReqVO) {
        return success(trackService.createSocialTrack(createReqVO));
    }

    @PutMapping("/social/update")
    @Operation(summary = "更新社会赛道队伍")
    @PermitAll
    public CommonResult<Boolean> updateSocialTrack(@RequestBody @Valid SocialTrackSaveReqVO updateReqVO) {
        trackService.updateSocialTrack(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/social/delete")
    @Operation(summary = "删除社会赛道队伍")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> removeSocialTrack(@RequestParam("id") Long id) {
        trackService.deleteSocialTrack(id);
        return success(true);
    }

    @GetMapping("/social/get")
    @Operation(summary = "获得社会赛道队伍")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<SocialTrackRespVO> getSocialTrack(@RequestParam("id") Long id) {
        return success(trackService.getSocialTrackById(id));
    }

    @GetMapping("/social/page")
    @Operation(summary = "获得社会赛道队伍分页")
    @PermitAll
    public CommonResult<PageResult<SocialTrackRespVO>> getSocialTrackPage(@Valid SocialTrackPageReqVO pageReqVO) {
        return success(trackService.getSocialTrackPage(pageReqVO));
    }

    @PostMapping("/social/review")
    @Operation(summary = "审核社会赛道队伍")
    @PermitAll
    @Parameter()
    public CommonResult<Boolean> reviewSocialTrack(@Valid @RequestBody SocialTrackReviewReqVO reviewRespVO) {
        trackService.reviewSocialTrack(reviewRespVO);
        return CommonResult.success(true);
    }

    @PostMapping("/social/attachment")
    @Operation(summary = "上传社会赛道附件")
    @PermitAll
    public CommonResult<Boolean> updateSocialAttachment(@Valid @RequestBody SocialTrackAttachmentReqVO reqVO) {
        return CommonResult.success(trackService.updateSocialAttachment(reqVO));
    }

    @GetMapping("/social/attchmentStatus")
    @Operation(summary = "查询社会赛道附件状态(兼容历史拼写)")
    @PermitAll
    public CommonResult<SocialTrackAttachmentStatusRespVO> getSocialAttchmentStatus(@RequestParam("phone") String phone) {
        return CommonResult.success(trackService.getSocialAttachmentStatus(phone));
    }

    @GetMapping("/social/attachmentStatus")
    @Operation(summary = "查询社会赛道附件状态")
    @PermitAll
    public CommonResult<SocialTrackAttachmentStatusRespVO> getSocialAttachmentStatus(@RequestParam("phone") String phone) {
        return CommonResult.success(trackService.getSocialAttachmentStatus(phone));
    }

    // 院校赛道
    @PostMapping("/school/create")
    @Operation(summary = "创建院校赛道队伍")
    @PermitAll
    public CommonResult<Integer> createSchoolTrack(@Valid @RequestBody SchoolTrackSaveReqVO createReqVO) {
        return CommonResult.success(trackService.createSchoolTrack(createReqVO));
    }

    @PutMapping("/school/update")
    @Operation(summary = "更新院校赛道队伍")
    @PermitAll
    public CommonResult<Boolean> updateSchoolTrack(@Valid @RequestBody SchoolTrackSaveReqVO updateReqVO) {
        trackService.updateSchoolTrack(updateReqVO);
        return CommonResult.success(true);
    }

    @DeleteMapping("/school/delete")
    @Operation(summary = "删除院校赛道队伍")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteSchoolTrack(@RequestParam("id") Long id) {
        trackService.deleteSchoolTrack(id);
        return CommonResult.success(true);
    }

    @GetMapping("/school/get")
    @Operation(summary = "获得院校赛道队伍")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<SchoolTrackRespVO> getSchoolTrack(@RequestParam("id") Long id) {
        return CommonResult.success(trackService.getSchoolTrackById(id));
    }

    @GetMapping("/school/page")
    @Operation(summary = "获得院校赛道队伍分页")
    @PermitAll
    public CommonResult<PageResult<SchoolTrackRespVO>> getSchoolTrackPage(@Valid SchoolTrackPageReqVO pageReqVO) {
        return CommonResult.success(trackService.getSchoolTrackPage(pageReqVO));
    }

    // @GetMapping("/school/export-excel")
    // @Operation(summary = "导出团队Excel")
    // @PermitAll
    // @OperateLog(type = EXPORT)
    // public void exportSchoolTrackExcel(HttpServletResponse response) throws IOException {
    //     trackService.exportSchoolTrackExcel(response);
    // }

    @PostMapping("/school/review")
    @Operation(summary = "审核院校赛道队伍")
    @PermitAll
    public CommonResult<Boolean> reviewSchoolTrack(@Valid @RequestBody SchoolTrackReviewReqVO reviewReqVO) {
        trackService.reviewSchoolTrack(reviewReqVO);
        return CommonResult.success(true);
    }

    @PostMapping("/school/attachment")
    @Operation(summary = "上传院校赛道附件")
    @PermitAll
    public CommonResult<Boolean> updateSchoolAttachment(@Valid @RequestBody SchoolTrackAttachmentReqVO reqVO) {
        return CommonResult.success(trackService.updateSchoolAttachment(reqVO));
    }

    @GetMapping("/school/attchmentStatus")
    @Operation(summary = "查询院校赛道附件状态(兼容历史拼写)")
    @PermitAll
    public CommonResult<SchoolTrackAttachmentStatusRespVO> getSchoolAttchmentStatus(@RequestParam("leaderPhone") String leaderPhone) {
        return CommonResult.success(trackService.getSchoolAttachmentStatus(leaderPhone));
    }

    @GetMapping("/school/attachmentStatus")
    @Operation(summary = "查询院校赛道附件状态")
    @PermitAll
    public CommonResult<SchoolTrackAttachmentStatusRespVO> getSchoolAttachmentStatus(@RequestParam("leaderPhone") String leaderPhone) {
        return CommonResult.success(trackService.getSchoolAttachmentStatus(leaderPhone));
    }
}
