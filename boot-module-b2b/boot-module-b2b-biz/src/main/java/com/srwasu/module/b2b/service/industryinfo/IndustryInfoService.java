package com.srwasu.module.b2b.service.industryinfo;

import java.util.*;

import com.srwasu.module.b2b.controller.admin.industryinfo.vo.*;
import com.srwasu.module.b2b.dal.dataobject.industryinfo.IndustryInfoDO;
import com.srwasu.framework.common.pojo.PageResult;

import javax.validation.Valid;

/**
 * b2b-类目数据 Service 接口
 *
 * @author BOOT源码
 */
public interface IndustryInfoService {

    /**
     * 创建b2b-类目数据
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createIndustryInfo(@Valid IndustryInfoSaveReqVO createReqVO);

    /**
     * 更新b2b-类目数据
     *
     * @param updateReqVO 更新信息
     */
    void updateIndustryInfo(@Valid IndustryInfoSaveReqVO updateReqVO);

    /**
     * 删除b2b-类目数据
     *
     * @param id 编号
     */
    void deleteIndustryInfo(Integer id);

    /**
     * 获得b2b-类目数据
     *
     * @param id 编号
     * @return b2b-类目数据
     */
    List<IndustryInfoDO> getIndustryInfo(String keywords,Integer level,Integer id);

    /**
     * 获得b2b-类目数据分页
     *
     * @param pageReqVO 分页查询
     * @return b2b-类目数据分页
     */
    PageResult<IndustryInfoDO> getIndustryInfoPage(IndustryInfoPageReqVO pageReqVO);


    List<IndustryInfoDO> selectBatch();

    void batchUp(List<IndustryInfoDO> temps);

    List<IndustryInfoDO> getRecommendCategory(String userId);

    List<IndustryInfoDO> getIndustry(String id,Long userId);
}