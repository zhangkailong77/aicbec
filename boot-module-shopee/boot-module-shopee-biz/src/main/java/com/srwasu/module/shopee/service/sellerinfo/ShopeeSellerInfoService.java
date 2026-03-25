package com.srwasu.module.shopee.service.sellerinfo;

import javax.validation.Valid;
import com.srwasu.module.shopee.controller.admin.sellerinfo.vo.*;
import com.srwasu.module.shopee.dal.dataobject.sellerinfo.ShopeeSellerInfoDO;
import com.srwasu.framework.common.pojo.PageResult;

/**
 * shopee注册信息 Service 接口
 *
 * @author 管理员账号
 */
public interface ShopeeSellerInfoService {

    /**
     * 创建shopee注册信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createSellerInfo(@Valid SellerInfoSaveReqVO createReqVO);

    /**
     * 更新shopee注册信息
     *
     * @param updateReqVO 更新信息
     */
    void updateSellerInfo(@Valid SellerInfoSaveReqVO updateReqVO);

    /**
     * 删除shopee注册信息
     *
     * @param id 编号
     */
    void deleteSellerInfo(Long id);

    /**
     * 获得shopee注册信息
     *
     * @param id 编号
     * @return shopee注册信息
     */
    ShopeeSellerInfoDO getSellerInfo(Long id);

    /**
     * 获得shopee注册信息分页
     *
     * @param pageReqVO 分页查询
     * @return shopee注册信息分页
     */
    PageResult<ShopeeSellerInfoDO> getSellerInfoPage(SellerInfoPageReqVO pageReqVO);

    ShopeeSellerInfoDO selectOne(Long sid);

    ShopeeSellerInfoDO getSellerData();
}