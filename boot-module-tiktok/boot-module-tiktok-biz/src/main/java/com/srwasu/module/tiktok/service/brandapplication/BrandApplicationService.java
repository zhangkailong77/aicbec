package com.srwasu.module.tiktok.service.brandapplication;

import java.util.*;
import javax.validation.Valid;
import com.srwasu.module.tiktok.controller.admin.brandapplication.vo.*;
import com.srwasu.module.tiktok.dal.dataobject.brandapplication.BrandApplicationDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

/**
 * tiktok品牌授权申请 Service 接口
 *
 * @author 管理员账号
 */
public interface BrandApplicationService {

    /**
     * 创建tiktok品牌授权申请
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createBrandApplication(@Valid BrandApplicationSaveReqVO createReqVO);

    /**
     * 更新tiktok品牌授权申请
     *
     * @param updateReqVO 更新信息
     */
    void updateBrandApplication(@Valid BrandApplicationSaveReqVO updateReqVO);

    /**
     * 删除tiktok品牌授权申请
     *
     * @param id 编号
     */
    void deleteBrandApplication(Integer id);

    /**
     * 获得tiktok品牌授权申请
     *
     * @param id 编号
     * @return tiktok品牌授权申请
     */
    BrandApplicationDO getBrandApplication(Integer id);

    /**
     * 获得tiktok品牌授权申请分页
     *
     * @param pageReqVO 分页查询
     * @return tiktok品牌授权申请分页
     */
    PageResult<BrandApplicationDO> getBrandApplicationPage(BrandApplicationPageReqVO pageReqVO);

}