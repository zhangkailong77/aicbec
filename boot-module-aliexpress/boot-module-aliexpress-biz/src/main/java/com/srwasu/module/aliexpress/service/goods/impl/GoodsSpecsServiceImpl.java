package com.srwasu.module.aliexpress.service.goods.impl;

import com.srwasu.module.aliexpress.service.goods.GoodsSpecsService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import com.srwasu.module.aliexpress.controller.admin.goods.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.goods.GoodsSpecsDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.aliexpress.dal.mysql.goods.GoodsSpecsMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.aliexpress.enums.ErrorCodeConstants.*;

/**
 * 速卖通-商品规格 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class GoodsSpecsServiceImpl implements GoodsSpecsService {

    @Resource
    private GoodsSpecsMapper goodsSpecsMapper;

    @Override
    public Long createGoodsSpecs(GoodsSpecsSaveReqVO createReqVO) {
        // 插入
        GoodsSpecsDO goodsSpecs = BeanUtils.toBean(createReqVO, GoodsSpecsDO.class);
        goodsSpecsMapper.insert(goodsSpecs);
        // 返回
        return goodsSpecs.getId();
    }

    @Override
    public void updateGoodsSpecs(GoodsSpecsSaveReqVO updateReqVO) {
        // 校验存在
        validateGoodsSpecsExists(updateReqVO.getId());
        // 更新
        GoodsSpecsDO updateObj = BeanUtils.toBean(updateReqVO, GoodsSpecsDO.class);
        goodsSpecsMapper.updateById(updateObj);
    }

    @Override
    public void deleteGoodsSpecs(Long id) {
        // 校验存在
        validateGoodsSpecsExists(id);
        // 删除
        goodsSpecsMapper.deleteById(id);
    }

    private void validateGoodsSpecsExists(Long id) {
        if (goodsSpecsMapper.selectById(id) == null) {
            throw exception(GOODS_SPECS_NOT_EXISTS);
        }
    }

    @Override
    public GoodsSpecsDO getGoodsSpecs(Long id) {
        return goodsSpecsMapper.selectById(id);
    }

    @Override
    public PageResult<GoodsSpecsDO> getGoodsSpecsPage(GoodsSpecsPageReqVO pageReqVO) {
        return goodsSpecsMapper.selectPage(pageReqVO);
    }

}