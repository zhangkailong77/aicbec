package com.srwasu.module.amazon.service.sellers;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.amazon.controller.admin.sellers.vo.SellersPageReqVO;
import com.srwasu.module.amazon.controller.admin.sellers.vo.SellersRespVO;
import com.srwasu.module.amazon.controller.admin.sellers.vo.SellersSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.sellers.SellersDO;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import javax.validation.Valid;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * 卖家信息 Service 接口
 *
 * @author BOOT源码
 */
public interface SellersService {


    /**
     * @param sellersDO
     * @param startTime
     * @param endTime
     * @return {@link Integer}
     */
    Integer getScore(SellersDO sellersDO,LocalDateTime startTime, LocalDateTime endTime);
    /**
     * 获取返回卖家相关信息
     *
     * @return {@link SellersRespVO}
     */
    SellersRespVO getSellerInfo(Integer uid);
    SellersRespVO getSellerInfo1(Integer uid);

    /**
     * 创建卖家信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createSellers(@Valid SellersSaveReqVO createReqVO);

    /**
     * 更新卖家信息
     *
     * @param updateReqVO 更新信息
     */
    void updateSellers(@Valid SellersSaveReqVO updateReqVO);

    /**
     * 删除卖家信息
     *
     * @param id 编号
     */
    void deleteSellers(Integer id);

    /**
     * 获得卖家信息
     *
     * @param id 编号
     * @return 卖家信息
     */
    SellersDO getSellers(Integer id);

    /**
     * 获得卖家信息分页
     *
     * @param pageReqVO 分页查询
     * @return 卖家信息分页
     */
    PageResult<SellersDO> getSellersPage(SellersPageReqVO pageReqVO);


}
