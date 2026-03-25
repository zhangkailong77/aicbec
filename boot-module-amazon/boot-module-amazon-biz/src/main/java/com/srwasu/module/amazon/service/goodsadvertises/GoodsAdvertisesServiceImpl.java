package com.srwasu.module.amazon.service.goodsadvertises;

import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

import com.srwasu.module.amazon.controller.admin.goodsadvertises.vo.*;
import com.srwasu.module.amazon.dal.dataobject.goodsadvertises.GoodsAdvertisesDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.amazon.dal.mysql.goodsadvertises.GoodsAdvertisesMapper;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.amazon.enums.ErrorCodeConstants.*;

/**
 * 广告_商品关联 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class GoodsAdvertisesServiceImpl implements GoodsAdvertisesService {

    @Resource
    private GoodsAdvertisesMapper goodsAdvertisesMapper;

    @Override
    public Integer createGoodsAdvertises(GoodsAdvertisesSaveReqVO createReqVO) {
        // 插入
        GoodsAdvertisesDO goodsAdvertises = BeanUtils.toBean(createReqVO, GoodsAdvertisesDO.class);
        goodsAdvertisesMapper.insert(goodsAdvertises);
        // 返回
        return goodsAdvertises.getId();
    }

    @Override
    public void updateGoodsAdvertises(GoodsAdvertisesSaveReqVO updateReqVO) {
        // 校验存在
        validateGoodsAdvertisesExists(updateReqVO.getId());
        // 更新
        GoodsAdvertisesDO updateObj = BeanUtils.toBean(updateReqVO, GoodsAdvertisesDO.class);
        goodsAdvertisesMapper.updateById(updateObj);
    }

    @Override
    public void deleteGoodsAdvertises(Integer id) {
        // 校验存在
        validateGoodsAdvertisesExists(id);
        // 删除
        goodsAdvertisesMapper.deleteById(id);
    }

    private void validateGoodsAdvertisesExists(Integer id) {
        if (goodsAdvertisesMapper.selectById(id) == null) {
            throw exception(GOODS_ADVERTISES_NOT_EXISTS);
        }
    }

    @Override
    public GoodsAdvertisesDO getGoodsAdvertises(Integer id) {
        // 校验存在
        validateGoodsAdvertisesExists(id);
        return goodsAdvertisesMapper.selectById(id);
    }

    @Override
    public PageResult<GoodsAdvertisesDO> getGoodsAdvertisesPage(GoodsAdvertisesPageReqVO pageReqVO) {
        return goodsAdvertisesMapper.selectPage(pageReqVO);
    }

}
