package com.srwasu.module.tiktok.service.sellerapplication;

import java.util.*;
import javax.validation.Valid;
import com.srwasu.module.tiktok.controller.admin.sellerapplication.vo.*;
import com.srwasu.module.tiktok.dal.dataobject.sellerapplication.SellerApplicationDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

/**
 * tiktok卖家资质 Service 接口
 *
 * @author 管理员账号
 */
public interface SellerApplicationService {

    /**
     * 创建tiktok卖家资质
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createSellerApplication(@Valid SellerApplicationSaveReqVO createReqVO);

    /**
     * 更新tiktok卖家资质
     *
     * @param updateReqVO 更新信息
     */
    void updateSellerApplication(@Valid SellerApplicationSaveReqVO updateReqVO);

    /**
     * 删除tiktok卖家资质
     *
     * @param id 编号
     */
    void deleteSellerApplication(Integer id);

    /**
     * 获得tiktok卖家资质
     *
     * @param id 编号
     * @return tiktok卖家资质
     */
    SellerApplicationDO getSellerApplication(Integer id);

    /**
     * 获得tiktok卖家资质分页
     *
     * @param pageReqVO 分页查询
     * @return tiktok卖家资质分页
     */
    PageResult<SellerApplicationDO> getSellerApplicationPage(SellerApplicationPageReqVO pageReqVO);

}