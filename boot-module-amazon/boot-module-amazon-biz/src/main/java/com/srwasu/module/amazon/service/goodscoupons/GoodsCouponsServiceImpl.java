package com.srwasu.module.amazon.service.goodscoupons;

import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

import com.srwasu.module.amazon.controller.admin.goodscoupons.vo.*;
import com.srwasu.module.amazon.dal.dataobject.goodscoupons.GoodsCouponsDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.amazon.dal.mysql.goodscoupons.GoodsCouponsMapper;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.amazon.enums.ErrorCodeConstants.*;

/**
 * 优惠券_商品关联 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class GoodsCouponsServiceImpl implements GoodsCouponsService {

    @Resource
    private GoodsCouponsMapper goodsCouponsMapper;

    @Override
    public Integer createGoodsCoupons(GoodsCouponsSaveReqVO createReqVO) {
        // 插入
        GoodsCouponsDO goodsCoupons = BeanUtils.toBean(createReqVO, GoodsCouponsDO.class);
        goodsCouponsMapper.insert(goodsCoupons);
        // 返回
        return goodsCoupons.getId();
    }

    @Override
    public void updateGoodsCoupons(GoodsCouponsSaveReqVO updateReqVO) {
        // 校验存在
        validateGoodsCouponsExists(updateReqVO.getId());
        // 更新
        GoodsCouponsDO updateObj = BeanUtils.toBean(updateReqVO, GoodsCouponsDO.class);
        goodsCouponsMapper.updateById(updateObj);
    }

    @Override
    public void deleteGoodsCoupons(Integer id) {
        // 校验存在
        validateGoodsCouponsExists(id);
        // 删除
        goodsCouponsMapper.deleteById(id);
    }

    private void validateGoodsCouponsExists(Integer id) {
        if (goodsCouponsMapper.selectById(id) == null) {
            throw exception(GOODS_COUPONS_NOT_EXISTS);
        }
    }

    @Override
    public GoodsCouponsDO getGoodsCoupons(Integer id) {
        // 校验存在
        validateGoodsCouponsExists(id);
        return goodsCouponsMapper.selectById(id);
    }

    @Override
    public PageResult<GoodsCouponsDO> getGoodsCouponsPage(GoodsCouponsPageReqVO pageReqVO) {
        return goodsCouponsMapper.selectPage(pageReqVO);
    }

}
