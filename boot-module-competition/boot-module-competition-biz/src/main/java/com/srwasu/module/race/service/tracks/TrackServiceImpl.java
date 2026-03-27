package com.srwasu.module.race.service.tracks;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.race.controller.admin.tracks.vo.*;
import com.srwasu.module.race.dal.dataobject.tracks.SchoolTracksDO;
import com.srwasu.module.race.dal.dataobject.tracks.SocialTracksDO;
import com.srwasu.module.race.dal.mysql.tracks.TracksMapper;
import com.srwasu.module.race.service.mail.MailService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.race.enums.ErrorCodeConstants.*;

/**
 * @author yxs
 * @description 报名通道实现类
 * @create 2025/7/4 9:57
 */
@Service
@Validated
@Slf4j
public class TrackServiceImpl implements TrackService {

    @Resource
    private TracksMapper tracksMapper;

    @Autowired
    private MailService mailService;

    // 社会赛道实现
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer createSocialTrack(SocialTrackSaveReqVO createReqVO) {
        if (!isValidPhoneNumber(createReqVO.getPhone())) {
            throw exception(PHONE_CAN_NOT); // 手机号无效
        }

        if (!isValidEmail(createReqVO.getEmail())) {
            throw exception(EMAIL_CAN_NOT); // 邮箱无效
        }

        SocialTracksDO existing = tracksMapper.selectSocialByPhone(createReqVO.getPhone());
        if (existing != null) {
            throw exception(PHONE_IS_EXISTS);
        }

        SocialTracksDO socialTracksDO = new SocialTracksDO();
        socialTracksDO.setCompanyName(createReqVO.getCompanyName());
        socialTracksDO.setProjectName(createReqVO.getProjectName());
        socialTracksDO.setCountry(createReqVO.getCountry());
        socialTracksDO.setProjectLeader(createReqVO.getProjectLeader());
        socialTracksDO.setPhone(createReqVO.getPhone());
        socialTracksDO.setEmail(createReqVO.getEmail());
        socialTracksDO.setCertificateUrl(createReqVO.getCertificateUrl());
        socialTracksDO.setStatus(0);
        socialTracksDO.setCreateTime(LocalDateTime.now());
        socialTracksDO.setUpdateTime(LocalDateTime.now());
        return tracksMapper.insertSocialTrack(socialTracksDO);
    }

    @Override
    public void updateSocialTrack(SocialTrackSaveReqVO updateReqVO) {
        SocialTracksDO socialTracksDO = tracksMapper.selectSocialTrackById(updateReqVO.getId());
        if (socialTracksDO == null) {
            throw exception(TEAMS_NOT_EXISTS);
        }
        if (!isValidPhoneNumber(updateReqVO.getPhone())) {
            throw exception(PHONE_CAN_NOT); // 手机号无效
        }

        if (!isValidEmail(updateReqVO.getEmail())) {
            throw exception(EMAIL_CAN_NOT); // 邮箱无效
        }
        socialTracksDO.setCompanyName(updateReqVO.getCompanyName());
        socialTracksDO.setProjectName(updateReqVO.getProjectName());
        socialTracksDO.setCountry(updateReqVO.getCountry());
        socialTracksDO.setProjectLeader(updateReqVO.getProjectLeader());
        socialTracksDO.setPhone(updateReqVO.getPhone());
        socialTracksDO.setEmail(updateReqVO.getEmail());
        socialTracksDO.setCertificateUrl(updateReqVO.getCertificateUrl());
        socialTracksDO.setStatus(updateReqVO.getStatus());
        socialTracksDO.setUpdateTime(LocalDateTime.now());
        tracksMapper.updateSocialTrack(socialTracksDO);
    }

    @Override
    public void deleteSocialTrack(Long id) {
        tracksMapper.deleteSocialTrackById(id);
    }

    @Override
    public SocialTrackRespVO getSocialTrackById(Long id) {
        SocialTracksDO socialTracksDO = tracksMapper.selectSocialTrackById(id);
        if (socialTracksDO == null) {
            return null;
        }
        return convertToSocialTrackRespVO(socialTracksDO);
    }

    @Override
    public PageResult<SocialTrackRespVO> getSocialTrackPage(SocialTrackPageReqVO pageReqVO) {
        // System.out.println(pageReqVO.getStartTime());
        // System.out.println(pageReqVO.getEndTime());
        Long total = tracksMapper.countSocialTracks(pageReqVO);
        // System.out.println(total);
        List<SocialTracksDO> dataList = tracksMapper.selectSocialTracks(pageReqVO);
        
        List<SocialTrackRespVO> voList = dataList.stream()
                .map(this::convertToSocialTrackRespVO)
                .collect(Collectors.toList());
        
        return new PageResult<>(voList, total);
    }

    @Override
    public Boolean reviewSocialTrack(SocialTrackReviewReqVO reviewRespVO) {
        SocialTracksDO socialTracksDO = tracksMapper.selectSocialTrackById(reviewRespVO.getId());
        if (socialTracksDO == null) {
            throw exception(TEAMS_NOT_EXISTS);
        }
        socialTracksDO.setStatus(reviewRespVO.getStatus());
        tracksMapper.updateSocialTrack(socialTracksDO);
        if (reviewRespVO.getStatus() == 1) {
            String projectLeader = socialTracksDO.getProjectLeader();
            String leaderEmail = socialTracksDO.getEmail();
            String projectName = socialTracksDO.getProjectName();
            String content = "尊敬的" + projectLeader + "：\n" +
                    "\n" +
                    "恭喜您的项目" + projectName + "已成功报名2025面向东盟“AI+跨境电商”创新应用大赛，感谢您对本次大赛的支持，祝您在本次大赛中取得优异成绩！ \n" +
                    "\n" +
                    "请登录大赛官方网站https://aicbec.cn/ 查看更多信息，加入竞赛官方QQ群：\n" +
                    "社会赛道：946010645\n" +
                    "\n" +
                    "竞赛过程中有任何疑问，可直接回复本邮件进行询问，感谢您的理解与支持！\n" +
                    "\n" +
                    "\n" +
                    "\n" +
                    "2025面向东盟“AI+跨境电商”创新应用大赛组委会";
            try {
                mailService.sendTextMailMessage(leaderEmail, "社会赛道审核结果", content);
            } catch (Exception e) {
                log.warn("[reviewSocialTrack] 邮件发送失败，不影响审核通过。to={}, id={}", leaderEmail, reviewRespVO.getId(), e);
            }
        }
        // else {
        //     mailService.sendTextMailMessage(socialTracksDO.getEmail(), "社会赛道审核结果", "很抱歉！您的报名审核未通过！");
        // }
        return true;
    }

    @Override
    public Boolean updateSocialAttachment(SocialTrackAttachmentReqVO reqVO) {
        SocialTracksDO socialTracksDO = tracksMapper.selectSocialByPhone(reqVO.getPhone());
        if (socialTracksDO == null) {
            throw exception(TEAMS_NOT_EXISTS);
        }
        if (!StringUtils.hasText(reqVO.getTeamCommitmentUrl())) {
            return true;
        }
        tracksMapper.updateSocialAttachmentByPhone(reqVO.getPhone(), reqVO.getTeamCommitmentUrl());
        return true;
    }

    @Override
    public SocialTrackAttachmentStatusRespVO getSocialAttachmentStatus(String phone) {
        SocialTracksDO socialTracksDO = tracksMapper.selectSocialByPhone(phone);
        SocialTrackAttachmentStatusRespVO respVO = new SocialTrackAttachmentStatusRespVO();
        if (socialTracksDO == null) {
            return respVO;
        }
        respVO.setTeamCommitmentUrl(socialTracksDO.getTeamCommitmentUrl());
        return respVO;
    }

    // 校园赛道实现
    @Override
    public Integer createSchoolTrack(SchoolTrackSaveReqVO createReqVO) {
        if (!isValidPhoneNumber(createReqVO.getLeaderPhone())) {
            throw exception(PHONE_CAN_NOT); // 手机号无效
        }

        if (!isValidEmail(createReqVO.getLeaderEmail())) {
            throw exception(EMAIL_CAN_NOT); // 邮箱无效
        }

        SchoolTracksDO existing = tracksMapper.selectSchoolByPhone(createReqVO.getLeaderPhone());
        if (existing != null) {
            throw exception(PHONE_IS_EXISTS);
        }
        SchoolTracksDO schoolTracksDO = new SchoolTracksDO();
        schoolTracksDO.setSchoolName(createReqVO.getSchoolName());
        schoolTracksDO.setTeamName(createReqVO.getTeamName());
        schoolTracksDO.setLeaderName(createReqVO.getLeaderName());
        schoolTracksDO.setLeaderCountry(createReqVO.getLeaderCountry());
        schoolTracksDO.setLeaderPhone(createReqVO.getLeaderPhone());
        schoolTracksDO.setLeaderEmail(createReqVO.getLeaderEmail());
        schoolTracksDO.setMemberName1(createReqVO.getMemberName1());
        schoolTracksDO.setMemberCountry1(createReqVO.getMemberCountry1());
        schoolTracksDO.setMemberSchool1(createReqVO.getMemberSchool1());
        schoolTracksDO.setMemberName2(createReqVO.getMemberName2());
        schoolTracksDO.setMemberCountry2(createReqVO.getMemberCountry2());
        schoolTracksDO.setMemberSchool2(createReqVO.getMemberSchool2());
        schoolTracksDO.setMemberName3(createReqVO.getMemberName3());
        schoolTracksDO.setMemberCountry3(createReqVO.getMemberCountry3());
        schoolTracksDO.setMemberSchool3(createReqVO.getMemberSchool3());
        schoolTracksDO.setMemberName4(createReqVO.getMemberName4());
        schoolTracksDO.setMemberCountry4(createReqVO.getMemberCountry4());
        schoolTracksDO.setMemberSchool4(createReqVO.getMemberSchool4());
        schoolTracksDO.setTeacherName1(createReqVO.getTeacherName1());
        schoolTracksDO.setTeacherPhone1(createReqVO.getTeacherPhone1());
        schoolTracksDO.setTeacherCollege1(createReqVO.getTeacherCollege1());
        schoolTracksDO.setTeacherOffice1(createReqVO.getTeacherOffice1());
        schoolTracksDO.setTeacherName2(createReqVO.getTeacherName2());
        schoolTracksDO.setTeacherPhone2(createReqVO.getTeacherPhone2());
        schoolTracksDO.setTeacherCollege2(createReqVO.getTeacherCollege2());
        schoolTracksDO.setTeacherOffice2(createReqVO.getTeacherOffice2());
        schoolTracksDO.setCertificateUrl(createReqVO.getCertificateUrl());
        schoolTracksDO.setStatus(0);
        schoolTracksDO.setCreateTime(LocalDateTime.now());
        schoolTracksDO.setUpdateTime(LocalDateTime.now());
        return tracksMapper.insertSchoolTrack(schoolTracksDO);
    }

    @Override
    public Boolean updateSchoolTrack(SchoolTrackSaveReqVO updateReqVO) {
        SchoolTracksDO schoolTracksDO = tracksMapper.selectSchoolTrackById(updateReqVO.getId());
        if (schoolTracksDO == null) {
            throw exception(TEAMS_NOT_EXISTS);
        }
        if (!isValidPhoneNumber(updateReqVO.getLeaderPhone())) {
            throw exception(PHONE_CAN_NOT); // 手机号无效
        }

        if (!isValidEmail(updateReqVO.getLeaderEmail())) {
            throw exception(EMAIL_CAN_NOT); // 邮箱无效
        }
        schoolTracksDO.setSchoolName(updateReqVO.getSchoolName());
        schoolTracksDO.setTeamName(updateReqVO.getTeamName());
        schoolTracksDO.setLeaderName(updateReqVO.getLeaderName());
        schoolTracksDO.setLeaderCountry(updateReqVO.getLeaderCountry());
        schoolTracksDO.setLeaderPhone(updateReqVO.getLeaderPhone());
        schoolTracksDO.setLeaderEmail(updateReqVO.getLeaderEmail());
        schoolTracksDO.setMemberName1(updateReqVO.getMemberName1());
        schoolTracksDO.setMemberCountry1(updateReqVO.getMemberCountry1());
        schoolTracksDO.setMemberSchool1(updateReqVO.getMemberSchool1());
        schoolTracksDO.setMemberName2(updateReqVO.getMemberName2());
        schoolTracksDO.setMemberCountry2(updateReqVO.getMemberCountry2());
        schoolTracksDO.setMemberSchool2(updateReqVO.getMemberSchool2());
        schoolTracksDO.setMemberName3(updateReqVO.getMemberName3());
        schoolTracksDO.setMemberCountry3(updateReqVO.getMemberCountry3());
        schoolTracksDO.setMemberSchool3(updateReqVO.getMemberSchool3());
        schoolTracksDO.setMemberName4(updateReqVO.getMemberName4());
        schoolTracksDO.setMemberCountry4(updateReqVO.getMemberCountry4());
        schoolTracksDO.setMemberSchool4(updateReqVO.getMemberSchool4());
        schoolTracksDO.setTeacherName1(updateReqVO.getTeacherName1());
        schoolTracksDO.setTeacherPhone1(updateReqVO.getTeacherPhone1());
        schoolTracksDO.setTeacherCollege1(updateReqVO.getTeacherCollege1());
        schoolTracksDO.setTeacherOffice1(updateReqVO.getTeacherOffice1());
        schoolTracksDO.setTeacherName2(updateReqVO.getTeacherName2());
        schoolTracksDO.setTeacherPhone2(updateReqVO.getTeacherPhone2());
        schoolTracksDO.setTeacherCollege2(updateReqVO.getTeacherCollege2());
        schoolTracksDO.setTeacherOffice2(updateReqVO.getTeacherOffice2());
        schoolTracksDO.setCertificateUrl(updateReqVO.getCertificateUrl());
        schoolTracksDO.setStatus(updateReqVO.getStatus());
        schoolTracksDO.setUpdateTime(LocalDateTime.now());
        tracksMapper.updateSchoolTrack(schoolTracksDO);
        return true;
    }

    @Override
    public Boolean deleteSchoolTrack(Long id) {
        tracksMapper.deleteSchoolTrackById(id);
        return true;
    }

    @Override
    public SchoolTrackRespVO getSchoolTrackById(Long id) {
        SchoolTracksDO schoolTracksDO = tracksMapper.selectSchoolTrackById(id);
        if (schoolTracksDO == null) {
            return null;
        }
        return convertToSchoolTrackRespVO(schoolTracksDO);
    }

    @Override
    public PageResult<SchoolTrackRespVO> getSchoolTrackPage(SchoolTrackPageReqVO pageReqVO) {
        int total = tracksMapper.countSchoolTracks(pageReqVO);
        List<SchoolTracksDO> dataList = tracksMapper.selectSchoolTracks(pageReqVO);
        
        List<SchoolTrackRespVO> voList = dataList.stream()
                .map(this::convertToSchoolTrackRespVO)
                .collect(Collectors.toList());
        
        return new PageResult<>(voList, (long) total);
    }

    @Override
    public Boolean reviewSchoolTrack(SchoolTrackReviewReqVO reviewReqVO) {
        SchoolTracksDO schoolTracksDO = tracksMapper.selectSchoolTrackById(reviewReqVO.getId());
        if (schoolTracksDO == null) {
            throw exception(TEAMS_NOT_EXISTS);
        }
        schoolTracksDO.setStatus(reviewReqVO.getStatus());
        tracksMapper.updateSchoolTrack(schoolTracksDO);
        if (reviewReqVO.getStatus() == 1) {
            String leaderName = schoolTracksDO.getLeaderName();
            String leaderEmail = schoolTracksDO.getLeaderEmail();
            String teamName = schoolTracksDO.getTeamName();
            String content = "尊敬的" + leaderName + "：\n" +
                    "\n" +
                    "恭喜您的团队" + teamName + "已成功报名2025面向东盟“AI+跨境电商”创新应用大赛，感谢您对本次大赛的支持，祝您在本次大赛中取得优异成绩！ \n" +
                    "\n" +
                    "请登录大赛官方网站https://aicbec.cn/ 查看更多信息，加入竞赛官方QQ群：\n" +
                    "院校赛道：1036717366\n" +
                    "\n" +
                    "竞赛过程中有任何疑问，可直接回复本邮件进行询问，感谢您的理解与支持！\n" +
                    "\n" +
                    "\n" +
                    "\n" +
                    "2025面向东盟“AI+跨境电商”创新应用大赛组委会";
            try {
                mailService.sendTextMailMessage(leaderEmail, "校园赛道审核结果", content);
            } catch (Exception e) {
                log.warn("[reviewSchoolTrack] 邮件发送失败，不影响审核通过。to={}, id={}", leaderEmail, reviewReqVO.getId(), e);
            }
        }
        // else {
        //     mailService.sendTextMailMessage(schoolTracksDO.getLeaderEmail(), "校园赛道审核结果", "很抱歉！您的报名审核未通过！");
        // }
        return true;
    }

    @Override
    public Boolean updateSchoolAttachment(SchoolTrackAttachmentReqVO reqVO) {
        SchoolTracksDO schoolTracksDO = tracksMapper.selectSchoolByPhone(reqVO.getLeaderPhone());
        if (schoolTracksDO == null) {
            throw exception(TEAMS_NOT_EXISTS);
        }
        if (!StringUtils.hasText(reqVO.getTeamPhotoUrl()) && !StringUtils.hasText(reqVO.getTeamCommitmentUrl())) {
            return true;
        }
        tracksMapper.updateSchoolAttachmentByPhone(reqVO.getLeaderPhone(), reqVO.getTeamPhotoUrl(), reqVO.getTeamCommitmentUrl());
        return true;
    }

    @Override
    public SchoolTrackAttachmentStatusRespVO getSchoolAttachmentStatus(String leaderPhone) {
        SchoolTracksDO schoolTracksDO = tracksMapper.selectSchoolByPhone(leaderPhone);
        SchoolTrackAttachmentStatusRespVO respVO = new SchoolTrackAttachmentStatusRespVO();
        if (schoolTracksDO == null) {
            return respVO;
        }
        respVO.setTeamPhotoUrl(schoolTracksDO.getTeamPhotoUrl());
        respVO.setTeamCommitmentUrl(schoolTracksDO.getTeamCommitmentUrl());
        return respVO;
    }

    // 辅助方法
    private SocialTrackRespVO convertToSocialTrackRespVO(SocialTracksDO socialTracksDO) {
        if (socialTracksDO == null) {
            return null;
        }
        SocialTrackRespVO respVO = new SocialTrackRespVO();
        respVO.setId(socialTracksDO.getId());
        respVO.setCompanyName(socialTracksDO.getCompanyName());
        respVO.setProjectName(socialTracksDO.getProjectName());
        respVO.setCountry(socialTracksDO.getCountry());
        respVO.setProjectLeader(socialTracksDO.getProjectLeader());
        respVO.setPhone(socialTracksDO.getPhone());
        respVO.setEmail(socialTracksDO.getEmail());
        respVO.setCertificateUrl(socialTracksDO.getCertificateUrl());
        respVO.setUpdateTime(socialTracksDO.getUpdateTime());
        respVO.setStatus(socialTracksDO.getStatus());
        return respVO;
    }

    private SchoolTrackRespVO convertToSchoolTrackRespVO(SchoolTracksDO schoolTracksDO) {
        if (schoolTracksDO == null) {
            return null;
        }
        SchoolTrackRespVO respVO = new SchoolTrackRespVO();
        respVO.setId(schoolTracksDO.getId());
        respVO.setSchoolName(schoolTracksDO.getSchoolName());
        respVO.setTeamName(schoolTracksDO.getTeamName());
        respVO.setLeaderName(schoolTracksDO.getLeaderName());
        respVO.setLeaderCountry(schoolTracksDO.getLeaderCountry());
        respVO.setLeaderPhone(schoolTracksDO.getLeaderPhone());
        respVO.setLeaderEmail(schoolTracksDO.getLeaderEmail());
        respVO.setMemberName1(schoolTracksDO.getMemberName1());
        respVO.setMemberCountry1(schoolTracksDO.getMemberCountry1());
        respVO.setMemberSchool1(schoolTracksDO.getMemberSchool1());
        respVO.setMemberName2(schoolTracksDO.getMemberName2());
        respVO.setMemberCountry2(schoolTracksDO.getMemberCountry2());
        respVO.setMemberSchool2(schoolTracksDO.getMemberSchool2());
        respVO.setMemberName3(schoolTracksDO.getMemberName3());
        respVO.setMemberCountry3(schoolTracksDO.getMemberCountry3());
        respVO.setMemberSchool3(schoolTracksDO.getMemberSchool3());
        respVO.setMemberName4(schoolTracksDO.getMemberName4());
        respVO.setMemberCountry4(schoolTracksDO.getMemberCountry4());
        respVO.setMemberSchool4(schoolTracksDO.getMemberSchool4());
        respVO.setTeacherName1(schoolTracksDO.getTeacherName1());
        respVO.setTeacherPhone1(schoolTracksDO.getTeacherPhone1());
        respVO.setTeacherCollege1(schoolTracksDO.getTeacherCollege1());
        respVO.setTeacherOffice1(schoolTracksDO.getTeacherOffice1());
        respVO.setTeacherName2(schoolTracksDO.getTeacherName2());
        respVO.setTeacherPhone2(schoolTracksDO.getTeacherPhone2());
        respVO.setTeacherCollege2(schoolTracksDO.getTeacherCollege2());
        respVO.setTeacherOffice2(schoolTracksDO.getTeacherOffice2());
        respVO.setCertificateUrl(schoolTracksDO.getCertificateUrl());
        respVO.setUpdateTime(schoolTracksDO.getUpdateTime());
        respVO.setStatus(schoolTracksDO.getStatus());
        return respVO;
    }

    public boolean isValidPhoneNumber(String phone) {
        System.out.println(phone);
        // 正则表达式匹配11位数字
        String regex = "\\d{11}";
        // 正则表达式匹配真实有效的地区运营号码格式（这里只是简单示例，实际应根据需要进行调整）
        String regex1 = "^1[3456789]\\d{9}$";

        return phone.matches(regex) && phone.matches(regex1);
    }

    public boolean isValidEmail(String email) {
        // 正则表达式匹配邮箱格式
        String regex = "^[a-zA-Z0-9_-]+@[a-zA-Z0-9_-]+(\\.[a-zA-Z0-9_-]+)+$";
        return email.matches(regex);
    }
}
