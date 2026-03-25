package com.srwasu.module.aliexpress.service.goods.impl;

import com.srwasu.module.aliexpress.service.goods.GoodsSpecsSkuService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import com.srwasu.module.aliexpress.controller.admin.goods.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.goods.GoodsSpecsSkuDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.aliexpress.dal.mysql.goods.GoodsSpecsSkuMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.aliexpress.enums.ErrorCodeConstants.*;

/**
 * 速卖通-商品规格-最小存货单位 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class GoodsSpecsSkuServiceImpl implements GoodsSpecsSkuService {

    @Resource
    private GoodsSpecsSkuMapper goodsSpecsSkuMapper;

    @Override
    public Long createGoodsSpecsSku(GoodsSpecsSkuSaveReqVO createReqVO) {
        // 插入
        GoodsSpecsSkuDO goodsSpecsSku = BeanUtils.toBean(createReqVO, GoodsSpecsSkuDO.class);
        goodsSpecsSkuMapper.insert(goodsSpecsSku);
        // 返回
        return goodsSpecsSku.getId();
    }

    @Override
    public void updateGoodsSpecsSku(GoodsSpecsSkuSaveReqVO updateReqVO) {
        // 校验存在
        validateGoodsSpecsSkuExists(updateReqVO.getId());
        // 更新
        GoodsSpecsSkuDO updateObj = BeanUtils.toBean(updateReqVO, GoodsSpecsSkuDO.class);
        goodsSpecsSkuMapper.updateById(updateObj);
    }

    @Override
    public void deleteGoodsSpecsSku(Long id) {
        // 校验存在
        validateGoodsSpecsSkuExists(id);
        // 删除
        goodsSpecsSkuMapper.deleteById(id);
    }

    private void validateGoodsSpecsSkuExists(Long id) {
        if (goodsSpecsSkuMapper.selectById(id) == null) {
            throw exception(GOODS_SPECS_SKU_NOT_EXISTS);
        }
    }

    @Override
    public GoodsSpecsSkuDO getGoodsSpecsSku(Long id) {
        return goodsSpecsSkuMapper.selectById(id);
    }

    @Override
    public PageResult<GoodsSpecsSkuDO> getGoodsSpecsSkuPage(GoodsSpecsSkuPageReqVO pageReqVO) {
        return goodsSpecsSkuMapper.selectPage(pageReqVO);
    }

}