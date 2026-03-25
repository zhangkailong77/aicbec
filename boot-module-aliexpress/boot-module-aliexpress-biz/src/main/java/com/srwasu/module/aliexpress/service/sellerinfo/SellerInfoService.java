package com.srwasu.module.aliexpress.service.sellerinfo;

import java.util.*;
import com.srwasu.module.aliexpress.controller.admin.sellerinfo.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.sellerinfo.SellerInfoDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

import javax.validation.Valid;

/**
 * 速卖通-卖家信息 Service 接口
 *
 * @author BOOT源码
 */
public interface SellerInfoService {

    /**
     * 创建速卖通-卖家信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createSellerInfo(@Valid SellerInfoSaveReqVO createReqVO);

    /**
     * 更新速卖通-卖家信息
     *
     * @param updateReqVO 更新信息
     */
    void updateSellerInfo(@Valid SellerInfoSaveReqVO updateReqVO);

    /**
     * 删除速卖通-卖家信息
     *
     * @param id 编号
     */
    void deleteSellerInfo(Long id);

    /**
     * 获得速卖通-卖家信息
     *
     * @param id 编号
     * @return 速卖通-卖家信息
     */
    SellerInfoDO getSellerInfo(Long id);

    /**
     * 获得速卖通-卖家信息分页
     *
     * @param pageReqVO 分页查询
     * @return 速卖通-卖家信息分页
     */
    PageResult<SellerInfoDO> getSellerInfoPage(SellerInfoPageReqVO pageReqVO);

    SellerInfoRespVO storeInfo();

}