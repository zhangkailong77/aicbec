package com.srwasu.module.b2b.service.productcategory;

import cn.hutool.core.lang.tree.Tree;
import cn.hutool.core.lang.tree.TreeNodeConfig;
import cn.hutool.json.JSONUtil;
import com.srwasu.module.b2b.enums.DictTypeConstants;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import java.util.*;
import com.srwasu.module.b2b.controller.admin.productcategory.vo.*;
import com.srwasu.module.b2b.dal.dataobject.productcategory.ProductCategoryDO;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.b2b.dal.mysql.productcategory.ProductCategoryMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.b2b.enums.ErrorCodeConstants.*;
import cn.hutool.core.lang.tree.TreeUtil;
/**
 * b2b-产品类目 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class ProductCategoryServiceImpl implements ProductCategoryService {

    @Resource
    private ProductCategoryMapper productCategoryMapper;

    @Resource
    private RedisTemplate redisTemplate;
    @Override
    public Long createProductCategory(ProductCategorySaveReqVO createReqVO) {
        // 插入
        ProductCategoryDO productCategory = BeanUtils.toBean(createReqVO, ProductCategoryDO.class);
        productCategoryMapper.insert(productCategory);
        // 返回
        return productCategory.getId();
    }

    @Override
    public void updateProductCategory(ProductCategorySaveReqVO updateReqVO) {
        // 校验存在
        validateProductCategoryExists(updateReqVO.getId());
        // 更新
        ProductCategoryDO updateObj = BeanUtils.toBean(updateReqVO, ProductCategoryDO.class);
        productCategoryMapper.updateById(updateObj);
    }

    @Override
    public void deleteProductCategory(Long id) {
        // 校验存在
        validateProductCategoryExists(id);
        // 删除
        productCategoryMapper.deleteById(id);
    }

    private void validateProductCategoryExists(Long id) {
        if (productCategoryMapper.selectById(id) == null) {
            throw exception(B2B_PRODUCT_CATEGORY_NOT_EXISTS);
        }
    }

    @Override
    public ProductCategoryDO getProductCategory(Long id) {
        return productCategoryMapper.selectById(id);
    }

    @Override
    public String getProductCategoryPage(ProductCategoryPageReqVO pageReqVO) {
        // 获取缓存
        if (redisTemplate.hasKey(DictTypeConstants.PRODUCT_CATEGORY_TYPE)) {
            // 如果缓存中存在树形结构数据，则直接返回缓存中的数据

            return JSONUtil.toJsonStr(redisTemplate.opsForValue().get(DictTypeConstants.PRODUCT_CATEGORY_TYPE));
        } else {
            // 如果缓存中不存在树形结构数据，则从数据库中查询数据并构建树形结构

            List<ProductCategoryDO> list = productCategoryMapper.selectList();

            // 配置树节点的属性名称
            TreeNodeConfig config = new TreeNodeConfig();
            // 设置树节点的 id 属性名称
            config.setIdKey("id");
            // 设置树节点的 parentId 属性名称
            config.setParentIdKey("parentId");

            // 构建树形结构--hutool工具类
            List<Tree<Long>> trees = TreeUtil.build(list, 0L, config, ((object, treeNode) -> {
                // 为树节点添加额外的属性
                treeNode.putExtra("id", object.getId()); // 添加 id 属性
                treeNode.putExtra("parentId", object.getParentId()); // 添加 parentId 属性
                treeNode.putExtra("name", object.getName()); // 添加 name 属性
                treeNode.putExtra("url", object.getUrl()); // 添加 url 属性
            }));

            // 将构建好的树形结构数据存入缓存
            redisTemplate.opsForValue().set(DictTypeConstants.PRODUCT_CATEGORY_TYPE, JSONUtil.toJsonStr(trees));
            return JSONUtil.toJsonStr(trees);
        }

    }

}