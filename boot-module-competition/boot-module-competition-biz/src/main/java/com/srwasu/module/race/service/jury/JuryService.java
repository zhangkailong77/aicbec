package com.srwasu.module.race.service.jury;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.race.controller.admin.jury.vo.JuryInfoRespVO;
import com.srwasu.module.race.controller.admin.jury.vo.JuryPageReqVO;
import com.srwasu.module.race.controller.admin.jury.vo.JuryRespVO;
import com.srwasu.module.race.controller.admin.jury.vo.JurySaveReqVO;

import javax.validation.Valid;

/**
 * 用户-评委关联信息表	 Service 接口
 *
 * @author 评委2
 */
public interface JuryService {

    /**
     * 创建用户-评委关联信息表	
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    JuryRespVO createJury(@Valid JurySaveReqVO createReqVO);

    /**
     * 更新用户-评委关联信息表	
     *
     * @param updateReqVO 更新信息
     */
    void updateJury(@Valid JurySaveReqVO updateReqVO);

    /**
     * 删除用户-评委关联信息表	
     *
     * @param id 编号
     */
    void deleteJury(Integer id);

    /**
     * 获得用户-评委关联信息表	
     *
     * @param id 编号
     * @return 用户-评委关联信息表	
     */
    JuryRespVO getJury(Integer id);

    /**
     * 获得用户-评委关联信息表	分页
     *
     * @param pageReqVO 分页查询
     * @return 用户-评委关联信息表	分页
     */
    PageResult<JuryRespVO> getJuryPage(JuryPageReqVO pageReqVO);

    JuryInfoRespVO getJuryInfo(Long userId);
}