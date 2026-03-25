package com.srwasu.module.lazada.service.addtocart;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.module.lazada.controller.admin.addtocart.vo.AddToCartDiscountPageReqVO;
import com.srwasu.module.lazada.controller.admin.addtocart.vo.AddToCartDiscountSaveReqVO;
import com.srwasu.module.lazada.dal.dataobject.addtocart.LazadaAddToCartDiscountDO;
import com.srwasu.module.lazada.dal.mysql.addtocart.LazadaAddToCartDiscountMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.List;

/**
 * lazada加购优惠 Service 实现类
 */
@Service
@Validated
public class LazadaAddToCartDiscountServiceImpl implements LazadaAddToCartDiscountService {

    @Resource
    private LazadaAddToCartDiscountMapper addToCartDiscountMapper;
    @Resource
    private ObjectMapper objectMapper;
    @Override
    public Long createAddToCartDiscount(AddToCartDiscountSaveReqVO createReqVO) {
        // 插入
        LazadaAddToCartDiscountDO addToCartDiscount = BeanUtils.toBean(createReqVO, LazadaAddToCartDiscountDO.class);
        addToCartDiscount.setName(createReqVO.getName());
        addToCartDiscount.setUseBeginTime(createReqVO.getUseBeginTime());
        addToCartDiscount.setUseEndTime(createReqVO.getUseEndTime());
        addToCartDiscount.setSelectedProductId(createReqVO.getSelectedProductId());
        addToCartDiscount.setAddOnProductIds(toJson(createReqVO.getAddOnProductIds()));
        addToCartDiscount.setMaxAddOnQuantity(createReqVO.getMaxAddOnQuantity());
        addToCartDiscountMapper.insert(addToCartDiscount);
        // 返回
        return addToCartDiscount.getId();
    }

    @Override
    public void updateAddToCartDiscount(AddToCartDiscountSaveReqVO updateReqVO) {
        // 校验存在
        LazadaAddToCartDiscountDO addToCartDiscount = addToCartDiscountMapper.selectById(updateReqVO.getId());
        if (addToCartDiscount == null) {
            throw new RuntimeException("加购优惠不存在");
        }

        // 更新
        LazadaAddToCartDiscountDO updateObj = BeanUtils.toBean(updateReqVO, LazadaAddToCartDiscountDO.class);
        addToCartDiscountMapper.updateById(updateObj);
    }

    @Override
    public void deleteAddToCartDiscount(Long id) {
        // 校验存在
        if (addToCartDiscountMapper.selectById(id) == null) {
            throw new RuntimeException("加购优惠不存在");
        }

        // 删除
        addToCartDiscountMapper.deleteById(id);
    }

    @Override
    public LazadaAddToCartDiscountDO getAddToCartDiscount(Long id) {
        return addToCartDiscountMapper.selectById(id);
    }

    @Override
    public PageResult<LazadaAddToCartDiscountDO> getAddToCartDiscountPage(AddToCartDiscountPageReqVO reqVO) {
        return addToCartDiscountMapper.selectPage(reqVO);
    }
    private String toJson(List<Long> list) {
        try {
            return objectMapper.writeValueAsString(list);
        } catch (Exception e) {
            throw new RuntimeException("JSON转换错误", e);
        }
    }
}
