package com.srwasu.module.ozon.service.advert;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.ozon.dal.dataobject.advert.AdvertDO;
import com.srwasu.module.ozon.dal.mysql.advert.AdvertMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.validation.Valid;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * ozon广告表 服务实现类
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@Service
@Validated
public class AdvertServiceImpl extends ServiceImpl<AdvertMapper, AdvertDO> implements IAdvertService {


    @Override
    public PageResult<AdvertDO> getAdvertList(@Valid PageParam pageParam, String search, List<Integer> status, String paymentMethod, Date startDate, Date endDate) {
        QueryWrapper<AdvertDO> queryWrapper = new QueryWrapper<>();

        // 添加软删除过滤条件
        queryWrapper.eq("deleted", 0);

        // 搜索条件：活动名称或 ID
        if (search != null) {
            queryWrapper.like("name", search).or().eq("id", search);
        }
        // 创建时间范围过滤
        if (startDate != null) {
            queryWrapper.ge("create_time", startDate);
        }
        if (endDate != null) {
            queryWrapper.le("create_time", endDate);
        }

        // 按创建时间降序排列
        queryWrapper.orderByDesc("create_time");

        // 分页参数
        Page<AdvertDO> page = new Page<>(pageParam.getPageNo(), pageParam.getPageSize());
        Page<AdvertDO> resultPage = this.page(page, queryWrapper);

        return new PageResult<>(resultPage.getRecords(), resultPage.getTotal());
    }

    @Override
    public PageResult<AdvertDO> getAdvertPage(@Valid PageParam pageParam, String search, List<Integer> status, String paymentMethod, Date startDate, Date endDate) {
        return getAdvertList(pageParam, search, status, paymentMethod, startDate, endDate);
    }

    @Override
    public void deleteAdvert(Integer id) {
        AdvertDO advertDO = new AdvertDO();
        advertDO.setId(Long.valueOf(id));
        advertDO.setDeleted(1);
        this.updateById(advertDO);
    }

    @Override
    public AdvertDO createAdvert(@Valid AdvertDO advertDO) {
        this.save(advertDO);
        return advertDO;
    }

    @Override
    public AdvertDO updateAdvert(Integer id, @Valid AdvertDO advertDO) {
        advertDO.setId(Long.valueOf(id));
        this.updateById(advertDO);
        return advertDO;
    }

    @Override
    public void archiveAdvert(Integer id) {
        AdvertDO advertDO = new AdvertDO();
        advertDO.setId(Long.valueOf(id));
        advertDO.setStatus(false);
        this.updateById(advertDO);
    }

}
