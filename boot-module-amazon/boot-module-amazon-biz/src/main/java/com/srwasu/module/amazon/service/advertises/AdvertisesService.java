package com.srwasu.module.amazon.service.advertises;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.amazon.controller.admin.advertises.vo.AdvertisesPageReqVO;
import com.srwasu.module.amazon.controller.admin.advertises.vo.AdvertisesRespVO;
import com.srwasu.module.amazon.controller.admin.advertises.vo.AdvertisesSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.advertises.AdvertisesDO;

import javax.validation.Valid;
import java.time.LocalDateTime;

/**
 * 广告 Service 接口
 *
 * @author BOOT源码
 */
public interface AdvertisesService {


    /**
     * 获得广告得分
     *
     * @param sellerId
     * @param startTime
     * @param endTime
     * @return 分数
     */
    Integer getAS(Integer sellerId, LocalDateTime startTime, LocalDateTime endTime);
    /**
     * 创建广告
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    AdvertisesRespVO createAdvertises(@Valid AdvertisesSaveReqVO createReqVO);

    /**
     * 更新广告
     *
     * @param updateReqVO 更新信息
     */
    void updateAdvertises(@Valid AdvertisesSaveReqVO updateReqVO);

    /**
     * 删除广告
     *
     * @param id 编号
     */
    void deleteAdvertises(Integer id);
    void deleteAdvertisesIds(Integer[] ids);

    /**
     * 获得广告
     *
     * @param id 编号
     * @return 广告
     */
    AdvertisesRespVO getAdvertises(Integer id);

    /**
     * 获得广告分页
     *
     * @param pageReqVO 分页查询
     * @return 广告分页
     */
    PageResult<AdvertisesDO> getAdvertisesPage(AdvertisesPageReqVO pageReqVO);

}
