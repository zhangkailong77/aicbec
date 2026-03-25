package com.srwasu.module.b2b.service.promotionproduct;

import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import com.srwasu.module.b2b.controller.admin.promotionproduct.vo.*;
import com.srwasu.module.b2b.dal.dataobject.promotionproduct.PromotionProductDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.b2b.dal.mysql.promotionproduct.PromotionProductMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.b2b.enums.ErrorCodeConstants.*;

/**
 * b2b-外贸直通车-产品 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class PromotionProductServiceImpl implements PromotionProductService {

    @Resource
    private PromotionProductMapper promotionProductMapper;

    @Override
    public Long createPromotionProduct(List<PromotionProductSaveReqVO> createReqVO) {
        // 插入
        if (!Objects.isNull(createReqVO)){
            List<PromotionProductDO>  list=new ArrayList<>();
            createReqVO.forEach(f->{
                list.add(BeanUtils.toBean(f, PromotionProductDO.class));
            });
            promotionProductMapper.insertBatch(list);
        }

        // 返回
        return Long.valueOf(1);
    }

    @Override
    public void updatePromotionProduct(List<PromotionProductSaveReqVO> updateReqVO) {
        // 校验存在
       if (!ObjectUtils.isEmpty(updateReqVO)){
           List<PromotionProductDO> list=new ArrayList();
           updateReqVO.stream().forEach(f->{
               list.add(BeanUtils.toBean(f, PromotionProductDO.class));
           });
           promotionProductMapper.updateBatch(list);
       }

    }

    @Override
    public void deletePromotionProduct(String id) {
        // 校验存在
        //validatePromotionProductExists(id);
        // 删除
        promotionProductMapper.deleteBatchIds(Arrays.asList(id.split(",")));
    }

    private void validatePromotionProductExists(Long id) {
//        if (promotionProductMapper.selectById(id) == null) {
//            throw exception(PROMOTION_PRODUCT_NOT_EXISTS);
//        }
    }

    @Override
    public PromotionProductDO getPromotionProduct(Long id) {
        return promotionProductMapper.selectById(id);
    }

    @Override
    public PageResult<PromotionProductDO> getPromotionProductPage(PromotionProductPageReqVO pageReqVO) {
        return promotionProductMapper.selectPage(pageReqVO);
    }

}