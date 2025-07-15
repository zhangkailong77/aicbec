package com.srwasu.module.race.service.tracks;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.race.controller.admin.tracks.vo.*;
import com.srwasu.module.race.dal.dataobject.tracks.SchoolTracksDO;
import com.srwasu.module.race.dal.dataobject.tracks.SocialTracksDO;
import com.srwasu.module.race.dal.mysql.tracks.TracksMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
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
public class TrackServiceImpl implements TrackService {

    @Resource
    private TracksMapper tracksMapper;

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
        socialTracksDO.setRegistrationFormUrl(createReqVO.getRegistrationFormUrl());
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
            throw new RuntimeException("社会赛道队伍不存在");
        }
        socialTracksDO.setCompanyName(updateReqVO.getCompanyName());
        socialTracksDO.setProjectName(updateReqVO.getProjectName());
        socialTracksDO.setCountry(updateReqVO.getCountry());
        socialTracksDO.setProjectLeader(updateReqVO.getProjectLeader());
        socialTracksDO.setPhone(updateReqVO.getPhone());
        socialTracksDO.setEmail(updateReqVO.getEmail());
        socialTracksDO.setRegistrationFormUrl(updateReqVO.getRegistrationFormUrl());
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
        return true;
    }

    // 校园赛道实现
    @Override
    public Integer createSchoolTrack(SchoolTrackSaveReqVO createReqVO) {
        if (!isValidPhoneNumber(createReqVO.getPhone())) {
            throw exception(PHONE_CAN_NOT); // 手机号无效
        }

        if (!isValidEmail(createReqVO.getEmail())) {
            throw exception(EMAIL_CAN_NOT); // 邮箱无效
        }

        SchoolTracksDO existing = tracksMapper.selectSchoolByPhone(createReqVO.getPhone());
        if (existing != null) {
            throw exception(PHONE_IS_EXISTS);
        }
        SchoolTracksDO schoolTracksDO = new SchoolTracksDO();
        schoolTracksDO.setSchoolName(createReqVO.getSchoolName());
        schoolTracksDO.setSchoolLeaderName(createReqVO.getSchoolLeaderName());
        schoolTracksDO.setSchoolLeaderOffice(createReqVO.getSchoolLeaderOffice());
        schoolTracksDO.setCountry(createReqVO.getCountry());
        schoolTracksDO.setPhone(createReqVO.getPhone());
        schoolTracksDO.setEmail(createReqVO.getEmail());
        schoolTracksDO.setRegistrationFormUrl(createReqVO.getRegistrationFormUrl());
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
        schoolTracksDO.setSchoolName(updateReqVO.getSchoolName());
        schoolTracksDO.setSchoolLeaderName(updateReqVO.getSchoolLeaderName());
        schoolTracksDO.setSchoolLeaderOffice(updateReqVO.getSchoolLeaderOffice());
        schoolTracksDO.setCountry(updateReqVO.getCountry());
        schoolTracksDO.setPhone(updateReqVO.getPhone());
        schoolTracksDO.setEmail(updateReqVO.getEmail());
        schoolTracksDO.setRegistrationFormUrl(updateReqVO.getRegistrationFormUrl());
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
        return true;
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
        respVO.setRegistrationFormUrl(socialTracksDO.getRegistrationFormUrl());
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
        respVO.setSchoolLeaderName(schoolTracksDO.getSchoolLeaderName());
        respVO.setSchoolLeaderOffice(schoolTracksDO.getSchoolLeaderOffice());
        respVO.setCountry(schoolTracksDO.getCountry());
        respVO.setPhone(schoolTracksDO.getPhone());
        respVO.setEmail(schoolTracksDO.getEmail());
        respVO.setRegistrationFormUrl(schoolTracksDO.getRegistrationFormUrl());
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
