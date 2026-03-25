package com.srwasu.module.lazada.service.earlybird;

import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.lazada.controller.admin.earlybird.vo.EarlyBirdPricePageReqVO;
import com.srwasu.module.lazada.controller.admin.earlybird.vo.EarlyBirdPriceSaveReqVO;
import com.srwasu.module.lazada.dal.dataobject.earlybird.LazadaEarlyBirdPriceDO;
import com.srwasu.module.lazada.dal.mysql.earlybird.LazadaEarlyBirdPriceMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * 早鸟价活动 Service 实现类
 */
@Service
@Validated
public class LazadaEarlyBirdPriceServiceImpl implements LazadaEarlyBirdPriceService {

    @Resource
    private LazadaEarlyBirdPriceMapper earlyBirdPriceMapper;

    @Override
    public List<Long> createEarlyBirdPrice(EarlyBirdPriceSaveReqVO createReqVO) {
        List<Long> list =new ArrayList<Long>();
        for (EarlyBirdPriceSaveReqVO.ProductInfo product : createReqVO.getProducts()) {
            LazadaEarlyBirdPriceDO earlyBirdPrice = new LazadaEarlyBirdPriceDO();
            earlyBirdPrice.setSId(createReqVO.getSId());
            earlyBirdPrice.setProductId(product.getId());
            earlyBirdPrice.setDiscountPrice(product.getDiscountPrice());
            earlyBirdPrice.setPromoProduct(product.getPromoProduct());
            earlyBirdPriceMapper.insert(earlyBirdPrice);
            list.add(earlyBirdPrice.getId());
        }
        return list;
    }

    @Override
    public void updateEarlyBirdPrice(EarlyBirdPriceSaveReqVO updateReqVO) {
        for (EarlyBirdPriceSaveReqVO.ProductInfo product : updateReqVO.getProducts()) {
            LazadaEarlyBirdPriceDO earlyBirdPrice = new LazadaEarlyBirdPriceDO();
            earlyBirdPrice.setSId(updateReqVO.getSId());
            earlyBirdPrice.setProductId(product.getId());
            earlyBirdPrice.setDiscountPrice(product.getDiscountPrice());
            earlyBirdPrice.setPromoProduct(product.getPromoProduct());
            earlyBirdPriceMapper.updateById(earlyBirdPrice);
        }
    }

    @Override
    public void deleteEarlyBirdPrice(Long id) {
        earlyBirdPriceMapper.deleteById(id);
    }

    @Override
    public LazadaEarlyBirdPriceDO getEarlyBirdPrice(Long id) {
        return earlyBirdPriceMapper.selectById(id);
    }

    @Override
    public PageResult<LazadaEarlyBirdPriceDO> getEarlyBirdPricePage(EarlyBirdPricePageReqVO reqVO) {
        LambdaQueryWrapperX<LazadaEarlyBirdPriceDO> queryWrapperX = new LambdaQueryWrapperX<LazadaEarlyBirdPriceDO>()
                .eqIfPresent(LazadaEarlyBirdPriceDO::getSId, reqVO.getSId())
                .eqIfPresent(LazadaEarlyBirdPriceDO::getProductId, reqVO.getProductId())
                .betweenIfPresent(LazadaEarlyBirdPriceDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(LazadaEarlyBirdPriceDO::getCreateTime);

        PageParam param = new PageParam();
        param.setPageSize(reqVO.getPageSize());
        param.setPageNo(reqVO.getPageNo());

        return earlyBirdPriceMapper.selectPage(param, queryWrapperX);
    }
}
