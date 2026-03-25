package com.srwasu.module.b2b.service.productinfo;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.srwasu.framework.security.core.LoginUser;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.b2b.dal.dataobject.industryinfo.IndustryInfoDO;
import com.srwasu.module.b2b.dal.mysql.industryinfo.IndustryInfoMapper;
import com.srwasu.module.system.dal.dataobject.permission.RoleDO;
import com.srwasu.module.system.dal.dataobject.permission.UserRoleDO;
import com.srwasu.module.system.dal.mysql.permission.RoleMapper;
import com.srwasu.module.system.dal.mysql.permission.UserRoleMapper;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Service;
import java.util.*;
import org.springframework.validation.annotation.Validated;

import com.srwasu.module.b2b.controller.admin.productinfo.vo.*;
import com.srwasu.module.b2b.dal.dataobject.productinfo.ProductInfoDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.b2b.dal.mysql.productinfo.ProductInfoMapper;

import javax.annotation.Resource;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.b2b.enums.ErrorCodeConstants.*;

/**
 * b2b 产品基本信息 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class ProductInfoServiceImpl implements ProductInfoService {

    @Resource
    private UserRoleMapper userRoleMapper;

    @Resource
    private RoleMapper roleMapper;
    @Resource
    private ProductInfoMapper productInfoMapper;



    @Override
    public Long createProductInfo(ProductInfoSaveReqVO createReqVO) {
        // 插入
        ProductInfoDO productInfo = BeanUtils.toBean(createReqVO, ProductInfoDO.class);
        productInfo.setDeleted(0);
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        productInfo.setCreator(  loginUser.getId()+"");
        productInfoMapper.insert(productInfo);

        // 返回
        return productInfo.getId();
    }

    @Override
    public void updateProductInfo(ProductInfoSaveReqVO updateReqVO) {
        // 校验存在
        validateProductInfoExists(updateReqVO.getId());
        // 更新
        ProductInfoDO updateObj = BeanUtils.toBean(updateReqVO, ProductInfoDO.class);

        productInfoMapper.updateById(updateObj);
    }

    @Override
    public void deleteProductInfo(Long id) {
        // 校验存在
        validateProductInfoExists(id);
        // 删除
        productInfoMapper.deleteById(id);
    }

    private void validateProductInfoExists(Long id) {
        if (productInfoMapper.selectById(id) == null) {
            throw exception(B2B_PRODUCT_INFO_NOT_EXISTS);
        }
    }

    @Override
    public ProductInfoDO getProductInfo(Long userId,Long id) {
        QueryWrapper queryWrapper=new QueryWrapper();
        queryWrapper.eq("creator",userId);
        if (!ObjectUtils.isEmpty(id)){
            queryWrapper.eq("id",id);
        }

        return productInfoMapper.selectOne(queryWrapper);
    }



    @Override
    public PageResult<ProductInfoDO> getProductInfoPage(ProductInfoPageReqVO pageReqVO) {
        if (!Objects.isNull(pageReqVO.getStatus())){
            if (pageReqVO.getStatus().equals(5)){
                pageReqVO.setStatus(null);
            }
        }
        if (!Objects.isNull(pageReqVO.getMarketingStatus())){
            if (pageReqVO.getMarketingStatus().equals(4)){
                pageReqVO.setMarketingStatus(null);
            }
        }


        return productInfoMapper.selectPage(pageReqVO);
    }

    @Override
    public Boolean batchUpdate(List<ProductInfoSaveReqVO> updateReqVO) {
        if (!Objects.isNull(updateReqVO)){
            List<ProductInfoDO> list=new ArrayList<>();
            updateReqVO.forEach(f->{
                list.add(BeanUtils.toBean(f,ProductInfoDO.class));
            });
            productInfoMapper.updateBatch(list);
            return true;
        }
        return false;
    }

    @Override
    public List<Map<String, Object>> culProductStatusCount(Long userId) {
        return productInfoMapper.culProductStatusCount(userId);
    }

}