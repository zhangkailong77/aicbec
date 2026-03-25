package com.srwasu.module.b2b.service.dictinfo;

import java.util.*;

import com.srwasu.module.b2b.controller.admin.dictinfo.vo.*;
import com.srwasu.module.b2b.dal.dataobject.dictinfo.DictInfoDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

import javax.validation.Valid;

/**
 * b2b -字典值 Service 接口
 *
 * @author BOOT源码
 */
public interface DictInfoService {

    /**
     * 创建b2b -字典值
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createDictInfo(@Valid DictInfoSaveReqVO createReqVO);

    /**
     * 更新b2b -字典值
     *
     * @param updateReqVO 更新信息
     */
    void updateDictInfo(@Valid DictInfoSaveReqVO updateReqVO);

    /**
     * 删除b2b -字典值
     *
     * @param id 编号
     */
    void deleteDictInfo(Integer id);

    /**
     * 获得b2b -字典值
     *
     * @param id 编号
     * @return b2b -字典值
     */
    DictInfoDO getDictInfo(Integer id);

    /**
     * 获得b2b -字典值分页
     *
     * @param pageReqVO 分页查询
     * @return b2b -字典值分页
     */
    PageResult<DictInfoDO> getDictInfoPage(DictInfoPageReqVO pageReqVO);

}