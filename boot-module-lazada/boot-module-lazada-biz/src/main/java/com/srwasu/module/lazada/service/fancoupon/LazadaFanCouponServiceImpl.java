package com.srwasu.module.lazada.service.fancoupon;

import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.lazada.controller.admin.fancoupon.vo.FanCouponPageReqVO;
import com.srwasu.module.lazada.controller.admin.fancoupon.vo.FanCouponSaveReqVO;
import com.srwasu.module.lazada.dal.dataobject.fancoupon.LazadaFanCouponDO;
import com.srwasu.module.lazada.dal.dataobject.newcustomer.LazadaNewCustomerCouponDO;
import com.srwasu.module.lazada.dal.mysql.fancoupon.LazadaFanCouponMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

/**
 * lazada粉丝优惠券 Service 实现类
 */
@Service
@Validated
public class LazadaFanCouponServiceImpl implements LazadaFanCouponService {

    @Resource
    private LazadaFanCouponMapper fanCouponMapper;

    @Override
    public Long createFanCoupon(FanCouponSaveReqVO createReqVO) {
        // 插入
        LazadaFanCouponDO coupon = BeanUtils.toBean(createReqVO, LazadaFanCouponDO.class);
        fanCouponMapper.insert(coupon);
        // 返回
        return coupon.getId();
    }

    @Override
    public void updateFanCoupon(FanCouponSaveReqVO updateReqVO) {
        // 校验存在
        LazadaFanCouponDO coupon = fanCouponMapper.selectById(updateReqVO.getId());
        if (coupon == null) {
            throw new RuntimeException("优惠券不存在");
        }

        // 更新
        LazadaFanCouponDO updateObj = BeanUtils.toBean(updateReqVO, LazadaFanCouponDO.class);
        fanCouponMapper.updateById(updateObj);
    }

    @Override
    public void deleteFanCoupon(Long id) {
        // 校验存在
        if (fanCouponMapper.selectById(id) == null) {
            throw new RuntimeException("优惠券不存在");
        }

        // 删除
        fanCouponMapper.deleteById(id);
    }

    @Override
    public LazadaFanCouponDO getFanCoupon(Long id) {
        return fanCouponMapper.selectById(id);
    }

    @Override
    public PageResult<LazadaFanCouponDO> getFanCouponPage(FanCouponPageReqVO reqVO) {
        System.out.println("接收到的参数: " + reqVO);
        LambdaQueryWrapperX<LazadaFanCouponDO> queryWrapperX = new LambdaQueryWrapperX<LazadaFanCouponDO>()
                .eqIfPresent(LazadaFanCouponDO::getSId, reqVO.getSId())
                .likeIfPresent(LazadaFanCouponDO::getName, reqVO.getName())
                .betweenIfPresent(LazadaFanCouponDO::getUseBeginTime, reqVO.getUseBeginTime())
                .betweenIfPresent(LazadaFanCouponDO::getUseEndTime, reqVO.getUseEndTime())
                .eqIfPresent(LazadaFanCouponDO::getApply, reqVO.getApply())
                .eqIfPresent(LazadaFanCouponDO::getLimitMin, reqVO.getLimitMin())
                .eqIfPresent(LazadaFanCouponDO::getLimitMax, reqVO.getLimitMax())
                .eqIfPresent(LazadaFanCouponDO::getMaxDiscount, reqVO.getMaxDiscount())
                .eqIfPresent(LazadaFanCouponDO::getCount, reqVO.getCount())
                .eqIfPresent(LazadaFanCouponDO::getQuota, reqVO.getQuota())
                .eqIfPresent(LazadaFanCouponDO::getStatus, reqVO.getStatus())
                .eqIfPresent(LazadaFanCouponDO::getEarlyFlag, reqVO.getEarlyFlag())
                .betweenIfPresent(LazadaFanCouponDO::getEarlyTime, reqVO.getEarlyTime())
                .orderByDesc(LazadaFanCouponDO::getCreateTime);

        PageParam param = new PageParam();
        param.setPageSize(reqVO.getPageSize());
        param.setPageNo(reqVO.getPageNo());

        return fanCouponMapper.selectPage(param, queryWrapperX);
    }

    @Override
    public void toggleFanCouponStatus(Long id) {
        LazadaFanCouponDO coupon = fanCouponMapper.selectById(id);
        if (coupon != null) {
            coupon.setStatus(coupon.getStatus() == 1 ? 0 : 1); // 切换状态，0表示进行中，1表示暂停
            fanCouponMapper.updateById(coupon);
        }
    }



}
