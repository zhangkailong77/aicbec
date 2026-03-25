package com.srwasu.module.ozon.service.category;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.srwasu.module.ozon.controller.admin.category.vo.CategoryVO;
import com.srwasu.module.ozon.dal.dataobject.category.ProductCategoryDO;
import com.srwasu.module.ozon.dal.mysql.category.OzonProductCategoryMapper;
import com.srwasu.module.ozon.utils.SystemConstans;
import jodd.util.StringUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * ozon商品分类表 服务实现类
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@Service("OzonProductCategoryService")
public class ProductCategoryServiceImpl extends ServiceImpl<OzonProductCategoryMapper, ProductCategoryDO> implements IProductCategoryService {

    @Resource
    private OzonProductCategoryMapper ozonProductCategoryMapper;

    @Override
    public List<CategoryVO> getAllList() {
        List<CategoryVO> categoryVOList = new ArrayList<>();
        List<ProductCategoryDO> categoryDOS = ozonProductCategoryMapper.selectList(new LambdaQueryWrapper<ProductCategoryDO>().eq(ProductCategoryDO::getStatus, SystemConstans.OZON_NOMAL));

        if (CollectionUtil.isNotEmpty(categoryDOS)) {
            Map<Long, List<ProductCategoryDO>> categoryDOMap = categoryDOS.stream().collect(Collectors.groupingBy(ProductCategoryDO::getParentId));
            List<ProductCategoryDO> rootCategoryList = categoryDOMap.get(SystemConstans.OZON_ROOT_CATEGORY);

            categoryVOList = rootCategoryList.stream().map(productCategoryDO -> {
                CategoryVO categoryVO = BeanUtil.copyProperties(productCategoryDO, CategoryVO.class);
                if (StringUtil.isNotEmpty(productCategoryDO.getProperty())) {
                    String[] propertys = productCategoryDO.getProperty().split(",");
                    categoryVO.setProperty(Arrays.asList(propertys));
                }
                if (StringUtil.isNotEmpty(productCategoryDO.getVariantProperty())) {
                    String[] variantPropertys = productCategoryDO.getVariantProperty().split(",");
                    categoryVO.setProperty(Arrays.asList(variantPropertys));
                }
                return categoryVO;
            }).collect(Collectors.toList());

            for (CategoryVO categoryVO : categoryVOList) {
                List<ProductCategoryDO> secondCategorys = categoryDOMap.get(categoryVO.getId());
                if (CollectionUtil.isNotEmpty(secondCategorys)) {
                    List<CategoryVO> secondCategoryList = secondCategorys.stream().map(secondCategory -> {
                        CategoryVO secondCategoryVO = BeanUtil.copyProperties(secondCategory, CategoryVO.class);
                        return secondCategoryVO;
                    }).sorted(Comparator.comparingInt(CategoryVO::getSort)).collect(Collectors.toList());
                    for (CategoryVO secondCategoryVO : secondCategoryList) {
                        List<ProductCategoryDO> childCategorys = categoryDOMap.get(secondCategoryVO.getId());
                        if (CollectionUtil.isNotEmpty(childCategorys)) {
                            List<CategoryVO> childCategoryList = childCategorys.stream().map(childCategory -> {
                                CategoryVO childCategoryVO = BeanUtil.copyProperties(childCategory, CategoryVO.class);
                                return childCategoryVO;
                            }).sorted(Comparator.comparingInt(CategoryVO::getSort)).collect(Collectors.toList());
                            secondCategoryVO.setChildrenCategorys(childCategoryList);
                        }
                    }
                    categoryVO.setChildrenCategorys(secondCategoryList);
                }
            }
        }
        categoryVOList = categoryVOList.stream().sorted(Comparator.comparingInt(CategoryVO::getSort)).collect(Collectors.toList());
        return categoryVOList;
    }
}
