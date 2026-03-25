package com.srwasu.module.lazada.service.sellerinfo;

import javax.validation.Valid;
import com.srwasu.module.lazada.controller.admin.sellerinfo.vo.*;
import com.srwasu.module.lazada.dal.dataobject.sellerinfo.LazadaSellerInfoDO;
import com.srwasu.framework.common.pojo.PageResult;

/**
 * lazada注册信息 Service 接口
 *
 * @author 管理员账号
 */
public interface LazadaSellerInfoService {

    /**
     * 创建lazada注册信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createSellerInfo(@Valid SellerInfoSaveReqVO createReqVO);

    /**
     * 更新lazada注册信息
     *
     * @param updateReqVO 更新信息
     */
    void updateSellerInfo(@Valid SellerInfoSaveReqVO updateReqVO);

    /**
     * 删除lazada注册信息
     *
     * @param id 编号
     */
    void deleteSellerInfo(Long id);

    /**
     * 获得lazada注册信息
     *
     * @param id 编号
     * @return lazada注册信息
     */
    LazadaSellerInfoDO getSellerInfo(Long id);

    /**
     * 获得lazada注册信息分页
     *
     * @param pageReqVO 分页查询
     * @return lazada注册信息分页
     */
    PageResult<LazadaSellerInfoDO> getSellerInfoPage(SellerInfoPageReqVO pageReqVO);

}