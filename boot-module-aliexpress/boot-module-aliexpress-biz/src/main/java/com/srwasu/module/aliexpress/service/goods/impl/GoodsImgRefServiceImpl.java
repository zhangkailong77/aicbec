package com.srwasu.module.aliexpress.service.goods.impl;

import com.srwasu.module.aliexpress.service.goods.GoodsImgRefService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import com.srwasu.module.aliexpress.controller.admin.goods.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.goods.GoodsImgRefDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.aliexpress.dal.mysql.goods.GoodsImgRefMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.aliexpress.enums.ErrorCodeConstants.*;

/**
 * 速卖通-商品图片关联 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class GoodsImgRefServiceImpl implements GoodsImgRefService {

    @Resource
    private GoodsImgRefMapper goodsImgRefMapper;

    @Override
    public Long createGoodsImgRef(GoodsImgRefSaveReqVO createReqVO) {
        // 插入
        GoodsImgRefDO goodsImgRef = BeanUtils.toBean(createReqVO, GoodsImgRefDO.class);
        goodsImgRefMapper.insert(goodsImgRef);
        // 返回
        return goodsImgRef.getId();
    }

    @Override
    public void updateGoodsImgRef(GoodsImgRefSaveReqVO updateReqVO) {
        // 校验存在
        validateGoodsImgRefExists(updateReqVO.getId());
        // 更新
        GoodsImgRefDO updateObj = BeanUtils.toBean(updateReqVO, GoodsImgRefDO.class);
        goodsImgRefMapper.updateById(updateObj);
    }

    @Override
    public void deleteGoodsImgRef(Long id) {
        // 校验存在
        validateGoodsImgRefExists(id);
        // 删除
        goodsImgRefMapper.deleteById(id);
    }

    private void validateGoodsImgRefExists(Long id) {
        if (goodsImgRefMapper.selectById(id) == null) {
            throw exception(GOODS_IMG_REF_NOT_EXISTS);
        }
    }

    @Override
    public GoodsImgRefDO getGoodsImgRef(Long id) {
        return goodsImgRefMapper.selectById(id);
    }

    @Override
    public PageResult<GoodsImgRefDO> getGoodsImgRefPage(GoodsImgRefPageReqVO pageReqVO) {
        return goodsImgRefMapper.selectPage(pageReqVO);
    }

}