package com.srwasu.module.lazada.service.newcustomer;

import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.module.lazada.controller.admin.newcustomer.vo.NewCustomerCouponSaveReqVO;
import com.srwasu.module.lazada.controller.admin.newcustomer.vo.NewCustomerCouponPageReqVO;
import com.srwasu.module.lazada.dal.dataobject.newcustomer.LazadaNewCustomerCouponDO;
import com.srwasu.module.lazada.dal.mysql.newcustomer.LazadaNewCustomerCouponMapper;
import com.srwasu.module.lazada.service.newcustomer.LazadaNewCustomerCouponService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

/**
 * lazada新客优惠券 Service 实现类
 */
@Service
@Validated
public class LazadaNewCustomerCouponServiceImpl implements LazadaNewCustomerCouponService {

    @Resource
    private LazadaNewCustomerCouponMapper newCustomerCouponMapper;

    @Override
    public Long createNewCustomerCoupon(NewCustomerCouponSaveReqVO createReqVO) {
        // 插入
        LazadaNewCustomerCouponDO coupon = BeanUtils.toBean(createReqVO, LazadaNewCustomerCouponDO.class);
        newCustomerCouponMapper.insert(coupon);
        // 返回
        return coupon.getId();
    }

    @Override
    public void updateNewCustomerCoupon(NewCustomerCouponSaveReqVO updateReqVO) {
        // 校验存在
        LazadaNewCustomerCouponDO coupon = newCustomerCouponMapper.selectById(updateReqVO.getId());
        if (coupon == null) {
            throw new RuntimeException("优惠券不存在");
        }

        // 更新
        LazadaNewCustomerCouponDO updateObj = BeanUtils.toBean(updateReqVO, LazadaNewCustomerCouponDO.class);
        newCustomerCouponMapper.updateById(updateObj);
    }

    @Override
    public void deleteNewCustomerCoupon(Long id) {
        // 校验存在
        if (newCustomerCouponMapper.selectById(id) == null) {
            throw new RuntimeException("优惠券不存在");
        }

        // 删除
        newCustomerCouponMapper.deleteById(id);
    }

    @Override
    public LazadaNewCustomerCouponDO getNewCustomerCoupon(Long id) {
        return newCustomerCouponMapper.selectById(id);
    }

    @Override
    public PageResult<LazadaNewCustomerCouponDO> getNewCustomerCouponPage(NewCustomerCouponPageReqVO reqVO) {
        System.out.println("接收到的参数: " + reqVO);
        LambdaQueryWrapperX<LazadaNewCustomerCouponDO> queryWrapperX = new LambdaQueryWrapperX<LazadaNewCustomerCouponDO>()
                .eqIfPresent(LazadaNewCustomerCouponDO::getSId, reqVO.getSId())
                .likeIfPresent(LazadaNewCustomerCouponDO::getName, reqVO.getName())
                .betweenIfPresent(LazadaNewCustomerCouponDO::getUseBeginTime, reqVO.getUseBeginTime())
                .betweenIfPresent(LazadaNewCustomerCouponDO::getUseEndTime, reqVO.getUseEndTime())
                .eqIfPresent(LazadaNewCustomerCouponDO::getApply, reqVO.getApply())
                .eqIfPresent(LazadaNewCustomerCouponDO::getLimitMin, reqVO.getLimitMin())
                .eqIfPresent(LazadaNewCustomerCouponDO::getLimitMax, reqVO.getLimitMax())
                .eqIfPresent(LazadaNewCustomerCouponDO::getMaxDiscount, reqVO.getMaxDiscount())
                .eqIfPresent(LazadaNewCustomerCouponDO::getCount, reqVO.getCount())
                .eqIfPresent(LazadaNewCustomerCouponDO::getQuota, reqVO.getQuota())
                .eqIfPresent(LazadaNewCustomerCouponDO::getStatus, reqVO.getStatus())
                .eqIfPresent(LazadaNewCustomerCouponDO::getEarlyFlag, reqVO.getEarlyFlag())
                .betweenIfPresent(LazadaNewCustomerCouponDO::getEarlyTime, reqVO.getEarlyTime())
                .orderByDesc(LazadaNewCustomerCouponDO::getCreateTime);

        PageParam param = new PageParam();
        param.setPageSize(reqVO.getPageSize());
        param.setPageNo(reqVO.getPageNo());

        return newCustomerCouponMapper.selectPage(param, queryWrapperX);
    }

    @Override
    public void toggleNewCustomerCouponStatus(Long id) {
        LazadaNewCustomerCouponDO coupon = newCustomerCouponMapper.selectById(id);
        if (coupon != null) {
            coupon.setStatus(coupon.getStatus() == 1 ? 0 : 1); // 切换状态，0表示进行中，1表示暂停
            newCustomerCouponMapper.updateById(coupon);
        }
    }

}
