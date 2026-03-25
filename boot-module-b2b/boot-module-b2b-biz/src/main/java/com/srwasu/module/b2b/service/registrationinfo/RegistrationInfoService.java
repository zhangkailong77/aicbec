package com.srwasu.module.b2b.service.registrationinfo;

import java.util.*;

import com.srwasu.module.b2b.controller.admin.registrationinfo.vo.*;
import com.srwasu.module.b2b.dal.dataobject.registrationinfo.RegistrationInfoDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

import javax.validation.Valid;

/**
 * b2b-AV认证 Service 接口
 *
 * @author BOOT源码
 */
public interface RegistrationInfoService {

    /**
     * 创建b2b-AV认证
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createRegistrationInfo(@Valid RegistrationInfoSaveReqVO createReqVO);

    /**
     * 更新b2b-AV认证
     *
     * @param updateReqVO 更新信息
     */
    void updateRegistrationInfo(@Valid RegistrationInfoSaveReqVO updateReqVO);

    /**
     * 删除b2b-AV认证
     *
     * @param id 编号
     */
    void deleteRegistrationInfo(Integer id);

    /**
     * 获得b2b-AV认证
     *

     * @return b2b-AV认证
     */
    RegistrationInfoDO getRegistrationInfo(Integer userId);

    /**
     * 获得b2b-AV认证分页
     *
     * @param pageReqVO 分页查询
     * @return b2b-AV认证分页
     */
    PageResult<RegistrationInfoDO> getRegistrationInfoPage(RegistrationInfoPageReqVO pageReqVO);

}