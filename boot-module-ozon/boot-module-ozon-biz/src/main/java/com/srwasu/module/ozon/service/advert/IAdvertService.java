package com.srwasu.module.ozon.service.advert;

import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.ozon.dal.dataobject.advert.AdvertDO;
import com.baomidou.mybatisplus.extension.service.IService;

import javax.validation.Valid;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * ozon广告表 服务类
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
public interface IAdvertService extends IService<AdvertDO> {

    /**
     * 获取广告活动列表，支持分页和筛选
     *
     * @param pageParam 分页参数
     * @param search    搜索条件，广告名称或ID
     * @param status    广告状态
     * @param paymentMethod 付款方式
     * @param startDate 起始日期
     * @param endDate   结束日期
     * @return 广告活动列表及分页信息
     */
    PageResult<AdvertDO> getAdvertList(@Valid PageParam pageParam, String search, List<Integer> status, String paymentMethod, Date startDate, Date endDate);

    /**
     * 获取广告活动列表，支持分页和筛选
     *
     * @param pageParam 分页参数
     * @param search    搜索条件，广告名称或ID
     * @param status    广告状态
     * @param paymentMethod 付款方式
     * @param startDate 起始日期
     * @param endDate   结束日期
     * @return 广告活动列表及分页信息
     */
    PageResult<AdvertDO> getAdvertPage(@Valid PageParam pageParam, String search, List<Integer> status, String paymentMethod, Date startDate, Date endDate);

    /**
     * 创建广告活动
     *
     * @param advertDO 广告活动对象
     * @return 创建后的广告活动对象
     */
    AdvertDO createAdvert(@Valid AdvertDO advertDO);

    /**
     * 更新广告活动
     *
     * @param id       广告活动ID
     * @param advertDO 广告活动对象
     * @return 更新后的广告活动对象
     */
    AdvertDO updateAdvert(Integer id, @Valid AdvertDO advertDO);

    /**
     * 删除广告活动
     *
     * @param id 广告活动ID
     */
    // 新增方法
    void deleteAdvert(Integer id);

    void archiveAdvert(Integer id);
}

