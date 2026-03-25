package com.srwasu.module.b2b.service.promotion;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.srwasu.module.b2b.dal.dataobject.groupcategory.GroupCategoryDO;
import com.srwasu.module.b2b.dal.dataobject.productinfo.ProductInfoDO;
import com.srwasu.module.b2b.dal.dataobject.promotionproduct.PromotionProductDO;
import com.srwasu.module.b2b.dal.mysql.groupcategory.GroupCategoryMapper;
import com.srwasu.module.b2b.dal.mysql.productinfo.ProductInfoMapper;
import com.srwasu.module.b2b.dal.mysql.promotionproduct.PromotionProductMapper;
import com.srwasu.module.system.dal.dataobject.permission.RoleDO;
import com.srwasu.module.system.dal.dataobject.permission.UserRoleDO;
import com.srwasu.module.system.dal.mysql.permission.RoleMapper;
import com.srwasu.module.system.dal.mysql.permission.UserRoleMapper;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

import com.srwasu.module.b2b.controller.admin.promotion.vo.*;
import com.srwasu.module.b2b.dal.dataobject.promotion.PromotionDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.b2b.dal.mysql.promotion.PromotionMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.b2b.enums.ErrorCodeConstants.*;

/**
 * b2b-P4P外贸直通车 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class PromotionServiceImpl implements PromotionService {

    @Resource
    private PromotionMapper promotionMapper;

    @Resource
    private ProductInfoMapper infoMapper;

    @Resource
    private GroupCategoryMapper groupCategoryMapper;

    @Resource
    private PromotionProductMapper promotionProductMapper;

    @Resource
    private UserRoleMapper userRoleMapper;

    @Resource
    private RoleMapper roleMapper;

    @Override
    public Long createPromotion(PromotionSaveReqVO createReqVO) {
        // 插入
        PromotionDO promotion = BeanUtils.toBean(createReqVO, PromotionDO.class);
        promotionMapper.insert(promotion);
        // 返回
        return promotion.getId();
    }

    @Override
    public void updatePromotion(List<PromotionSaveReqVO> updateReqVO) {
        // 校验存在
        if (!Objects.isNull(updateReqVO)){
            List<PromotionDO> list=new ArrayList();
            updateReqVO.forEach(f->{
                list.add( BeanUtils.toBean(f, PromotionDO.class));
                    }
            );
            promotionMapper.updateBatch(list);
        }

    }

    @Override
    public void deletePromotion(Long id) {
        // 校验存在
        validatePromotionExists(id);
        // 删除
        promotionMapper.deleteById(id);
    }

    private void validatePromotionExists(Long id) {
        if (promotionMapper.selectById(id) == null) {
//            throw exception(PROMOTION_NOT_EXISTS);
        }
    }

    @Override
    public List<PromotionProductDO> getPromotion(Long id, String status, String productName) {
        QueryWrapper queryWrapper=new QueryWrapper();
        if (!ObjectUtils.isEmpty(productName)){
            queryWrapper.eq("product_name",productName);
        }

        List<ProductInfoDO> infoDO = infoMapper.selectList(queryWrapper);
        QueryWrapper promotionWrapper=new QueryWrapper();
        if (!ObjectUtils.isEmpty(infoDO)){
            List<Long> collect = infoDO.stream().map(ProductInfoDO::getId).collect(Collectors.toList());
            promotionWrapper.in("product_id",collect);
        }
        if (!ObjectUtils.isEmpty(status)){

            promotionWrapper.eq("status",status);
        }
        if (!ObjectUtils.isEmpty(id)){

            promotionWrapper.eq("promotion_id",id);
        }

        List<PromotionProductDO> list = promotionProductMapper.selectList(promotionWrapper);
        if (!ObjectUtils.isEmpty(infoDO)){
            List<String> groupCollect = infoDO.stream().filter(f->!ObjectUtils.isEmpty(f.getProductGroup())).map(ProductInfoDO::getProductGroup).collect(Collectors.toList());
            QueryWrapper groupWrapper=new QueryWrapper();
            groupWrapper.in("id",groupCollect);
            List<GroupCategoryDO> categoryDO = groupCategoryMapper.selectList(groupWrapper);
            Map<Long, Object> groupMap=new HashMap<>();
            Map<Long, Object> productMap=new HashMap<>();
            if (!ObjectUtils.isEmpty(categoryDO)){
                infoDO.stream().forEach(f->{
                    Optional<GroupCategoryDO> first = categoryDO.stream().filter(i -> !ObjectUtils.isEmpty(f.getProductGroup()) && i.getId().equals(Long.valueOf(f.getProductGroup()))).findFirst();
                    if(!first.equals(Optional.empty())){
                        groupMap.put(f.getId(),first.get().getName());
                    }
                    productMap.put(f.getId(),f.getProductName());
                });
            }
            if (!ObjectUtils.isEmpty(list)){
                list.stream().forEach(l->{
                    if (!ObjectUtils.isEmpty(groupMap.get(l.getProductId()))){
                        l.setGroupName(groupMap.get(l.getProductId()).toString());
                    }
                    if (!ObjectUtils.isEmpty(productMap.get(l.getProductId()))){
                        l.setProductName(productMap.get(l.getProductId()).toString());
                    }

                   l.setProductImg(infoDO.stream().filter(f->f.getId().equals(l.getProductId())).findFirst().get().getProductSpecificationsImg());
                });
            }
        }
        return  list;
    }

    @Override
    public PageResult<PromotionDO> getPromotionPage(PromotionPageReqVO pageReqVO) {


        return promotionMapper.selectPage(pageReqVO);
    }

}