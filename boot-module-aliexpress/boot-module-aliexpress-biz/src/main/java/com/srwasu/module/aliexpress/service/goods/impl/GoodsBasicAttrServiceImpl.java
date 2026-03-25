package com.srwasu.module.aliexpress.service.goods.impl;

import com.srwasu.module.aliexpress.service.goods.GoodsBasicAttrService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import com.srwasu.module.aliexpress.controller.admin.goods.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.goods.GoodsBasicAttrDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.aliexpress.dal.mysql.goods.GoodsBasicAttrMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.aliexpress.enums.ErrorCodeConstants.*;

/**
 * 速卖通-商品基本属性 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class GoodsBasicAttrServiceImpl implements GoodsBasicAttrService {

    @Resource
    private GoodsBasicAttrMapper goodsBasicAttrMapper;

    @Override
    public Long createGoodsBasicAttr(GoodsBasicAttrSaveReqVO createReqVO) {
        // 插入
        GoodsBasicAttrDO goodsBasicAttr = BeanUtils.toBean(createReqVO, GoodsBasicAttrDO.class);
        goodsBasicAttrMapper.insert(goodsBasicAttr);
        // 返回
        return goodsBasicAttr.getId();
    }

    @Override
    public void updateGoodsBasicAttr(GoodsBasicAttrSaveReqVO updateReqVO) {
        // 校验存在
        validateGoodsBasicAttrExists(updateReqVO.getId());
        // 更新
        GoodsBasicAttrDO updateObj = BeanUtils.toBean(updateReqVO, GoodsBasicAttrDO.class);
        goodsBasicAttrMapper.updateById(updateObj);
    }

    @Override
    public void deleteGoodsBasicAttr(Long id) {
        // 校验存在
        validateGoodsBasicAttrExists(id);
        // 删除
        goodsBasicAttrMapper.deleteById(id);
    }

    private void validateGoodsBasicAttrExists(Long id) {
        if (goodsBasicAttrMapper.selectById(id) == null) {
            throw exception(GOODS_BASIC_ATTR_NOT_EXISTS);
        }
    }

    @Override
    public GoodsBasicAttrDO getGoodsBasicAttr(Long id) {
        return goodsBasicAttrMapper.selectById(id);
    }

    @Override
    public PageResult<GoodsBasicAttrDO> getGoodsBasicAttrPage(GoodsBasicAttrPageReqVO pageReqVO) {
        return goodsBasicAttrMapper.selectPage(pageReqVO);
    }

}