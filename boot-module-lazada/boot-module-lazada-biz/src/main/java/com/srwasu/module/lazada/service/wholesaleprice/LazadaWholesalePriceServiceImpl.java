package com.srwasu.module.lazada.service.wholesaleprice;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.module.lazada.controller.admin.wholesaleprice.vo.WholesalePricePageReqVO;
import com.srwasu.module.lazada.controller.admin.wholesaleprice.vo.WholesalePriceSaveReqVO;
import com.srwasu.module.lazada.dal.dataobject.wholesaleprice.LazadaWholesalePriceDO;
import com.srwasu.module.lazada.dal.mysql.wholesaleprice.LazadaWholesalePriceMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;


/**
 * lazada批发价格 Service 实现类
 */
@Service
@Validated
public class LazadaWholesalePriceServiceImpl implements LazadaWholesalePriceService {

    @Resource
    private LazadaWholesalePriceMapper wholesalePriceMapper;

    @Resource
    private ObjectMapper objectMapper;
    @Override
    public Long createWholesalePrice(WholesalePriceSaveReqVO createReqVO) {
        // 插入
        LazadaWholesalePriceDO wholesalePrice = BeanUtils.toBean(createReqVO, LazadaWholesalePriceDO.class);
        try {

            String priceTiersJson = objectMapper.writeValueAsString(createReqVO.getPriceTiers());
            wholesalePrice.setProductId(createReqVO.getProductId());
            wholesalePrice.setPriceTiers(priceTiersJson);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("JSON processing error", e);
        }
        wholesalePriceMapper.insert(wholesalePrice);
        // 返回
        return wholesalePrice.getId();
    }

    @Override
    public void updateWholesalePrice(WholesalePriceSaveReqVO updateReqVO) {
        // 校验存在
        LazadaWholesalePriceDO wholesalePrice = wholesalePriceMapper.selectById(updateReqVO.getId());
        if (wholesalePrice == null) {
            throw new RuntimeException("批发价格不存在");
        }

        // 更新
        LazadaWholesalePriceDO updateObj = BeanUtils.toBean(updateReqVO, LazadaWholesalePriceDO.class);
        wholesalePriceMapper.updateById(updateObj);
    }

    @Override
    public void deleteWholesalePrice(Long id) {
        // 校验存在
        if (wholesalePriceMapper.selectById(id) == null) {
            throw new RuntimeException("批发价格不存在");
        }

        // 删除
        wholesalePriceMapper.deleteById(id);
    }

    @Override
    public LazadaWholesalePriceDO getWholesalePrice(Long id) {
        return wholesalePriceMapper.selectById(id);
    }

    @Override
    public PageResult<LazadaWholesalePriceDO> getWholesalePricePage(WholesalePricePageReqVO reqVO) {
        return wholesalePriceMapper.selectPage(reqVO);
    }
}
