package com.srwasu.module.race.service.banners;

import java.util.*;
import javax.validation.Valid;
import com.srwasu.module.race.controller.admin.banners.vo.*;
import com.srwasu.module.race.dal.dataobject.banners.BannersDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

/**
 * banner表	 Service 接口
 *
 * @author 评委2
 */
public interface BannersService {

    /**
     * 创建banner表	
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createBanners(@Valid BannersSaveReqVO createReqVO);

    /**
     * 更新banner表	
     *
     * @param updateReqVO 更新信息
     */
    void updateBanners(@Valid BannersSaveReqVO updateReqVO);

    /**
     * 删除banner表	
     *
     * @param id 编号
     */
    void deleteBanners(Integer id);

    /**
     * 获得banner表	
     *
     * @param id 编号
     * @return banner表	
     */
    BannersDO getBanners(Integer id);

    /**
     * 获得banner表	分页
     *
     * @param pageReqVO 分页查询
     * @return banner表	分页
     */
    PageResult<BannersDO> getBannersPage(BannersPageReqVO pageReqVO);

}