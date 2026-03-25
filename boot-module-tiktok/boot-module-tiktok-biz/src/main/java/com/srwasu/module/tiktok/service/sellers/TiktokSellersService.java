package com.srwasu.module.tiktok.service.sellers;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.tiktok.controller.admin.sellers.vo.SellersLoginReqVO;
import com.srwasu.module.tiktok.controller.admin.sellers.vo.SellersPageReqVO;
import com.srwasu.module.tiktok.controller.admin.sellers.vo.SellersSaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.sellers.TiktokSellersDO;

import javax.validation.Valid;

/**
 * tiktok卖家信息 Service 接口
 *
 * @author 管理员账号
 */
public interface TiktokSellersService {

    /**
     * 创建tiktok卖家信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createSellers(@Valid SellersSaveReqVO createReqVO);
    /**
     * 获得当前竞赛用户登录的tiktok关联用户sellerid
     *
     *
     * @return sellerId
     */
//    TiktokSellersDO getSellerId();

    /**
     * 登录逻辑
     * @param login
     * @return {@link Boolean}
     */
    TiktokSellersDO login(@Valid SellersLoginReqVO login);

    /**
     * 更新tiktok卖家信息
     *
     * @param updateReqVO 更新信息
     */
    void updateSellers(@Valid SellersSaveReqVO updateReqVO);

    /**
     * 删除tiktok卖家信息
     *
     * @param id 编号
     */
    void deleteSellers(Integer id);

    /**
     * 获得tiktok卖家信息
     *
     * @param id 编号
     * @return tiktok卖家信息
     */
    TiktokSellersDO getSellers(Integer id);

    /**
     * 获得tiktok卖家信息分页
     *
     * @param pageReqVO 分页查询
     * @return tiktok卖家信息分页
     */
    PageResult<TiktokSellersDO> getSellersPage(SellersPageReqVO pageReqVO);

}