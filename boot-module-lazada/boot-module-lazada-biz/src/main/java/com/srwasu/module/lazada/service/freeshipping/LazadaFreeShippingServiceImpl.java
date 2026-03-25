package com.srwasu.module.lazada.service.freeshipping;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.module.lazada.controller.admin.freeshipping.vo.FreeShippingPageReqVO;
import com.srwasu.module.lazada.controller.admin.freeshipping.vo.FreeShippingSaveReqVO;
import com.srwasu.module.lazada.dal.dataobject.LazadaFreeShipping.LazadaFreeShippingDO;
import com.srwasu.module.lazada.dal.dataobject.newcustomer.LazadaNewCustomerCouponDO;
import com.srwasu.module.lazada.dal.mysql.freeshipping.LazadaFreeShippingMapper;
import com.srwasu.module.lazada.service.freeshipping.LazadaFreeShippingService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

/**
 * lazada包邮活动 Service 实现类
 */
@Service
@Validated
public class LazadaFreeShippingServiceImpl implements LazadaFreeShippingService {

    @Resource
    private LazadaFreeShippingMapper freeShippingMapper;

    @Override
    public Long createFreeShipping(FreeShippingSaveReqVO createReqVO) {
        // 插入
        LazadaFreeShippingDO freeShipping = BeanUtils.toBean(createReqVO, LazadaFreeShippingDO.class);
        freeShippingMapper.insert(freeShipping);
        // 返回
        return freeShipping.getId();
    }

    @Override
    public void updateFreeShipping(FreeShippingSaveReqVO updateReqVO) {
        // 校验存在
        LazadaFreeShippingDO freeShipping = freeShippingMapper.selectById(updateReqVO.getId());
        if (freeShipping == null) {
            throw new RuntimeException("包邮活动不存在");
        }

        // 更新
        LazadaFreeShippingDO updateObj = BeanUtils.toBean(updateReqVO, LazadaFreeShippingDO.class);
        freeShippingMapper.updateById(updateObj);
    }

    @Override
    public void deleteFreeShipping(Long id) {
        // 校验存在
        if (freeShippingMapper.selectById(id) == null) {
            throw new RuntimeException("包邮活动不存在");
        }

        // 删除
        freeShippingMapper.deleteById(id);
    }

    @Override
    public LazadaFreeShippingDO getFreeShipping(Long id) {
        return freeShippingMapper.selectById(id);
    }

    @Override
    public PageResult<LazadaFreeShippingDO> getFreeShippingPage(FreeShippingPageReqVO reqVO) {
        return freeShippingMapper.selectPage(reqVO);
    }

    @Override
    public void toggleFanCouponStatus(Long id) {
        LazadaFreeShippingDO coupon = freeShippingMapper.selectById(id);
        if (coupon != null) {
            coupon.setStatus(coupon.getStatus() == 1 ? 0 : 1); // 切换状态，0表示进行中，1表示暂停
            freeShippingMapper.updateById(coupon);
        }
    }
}
