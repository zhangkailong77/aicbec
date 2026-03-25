package com.srwasu.module.amazon.service.goodscategory;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.lang.tree.Tree;
import cn.hutool.core.lang.tree.TreeNodeConfig;
import cn.hutool.core.lang.tree.TreeUtil;
import com.baomidou.mybatisplus.core.toolkit.StringPool;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.srwasu.module.amazon.enums.DictTypeConstants;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;
import javax.annotation.Resource;

import org.springframework.validation.annotation.Validated;

import java.util.*;
import java.util.stream.Collectors;

import com.srwasu.module.amazon.controller.admin.goodscategory.vo.*;
import com.srwasu.module.amazon.dal.dataobject.goodscategory.GoodsCategoryDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.amazon.dal.mysql.goodscategory.GoodsCategoryMapper;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.amazon.enums.ErrorCodeConstants.*;

/**
 * 商品分类 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class GoodsCategoryServiceImpl implements GoodsCategoryService {

    @Resource
    private GoodsCategoryMapper goodsCategoryMapper;
    @Resource
    private RedisTemplate redisTemplate;

    @Override
    public Long createGoodsCategory(GoodsCategorySaveReqVO createReqVO) {
        // 插入
        GoodsCategoryDO goodsCategory = BeanUtils.toBean(createReqVO, GoodsCategoryDO.class);
        goodsCategoryMapper.insert(goodsCategory);
        // 返回
        return goodsCategory.getId();
    }

    @Override
    public void updateGoodsCategory(GoodsCategorySaveReqVO updateReqVO) {
        // 校验存在
        validateGoodsCategoryExists(updateReqVO.getId());
        // 更新
        GoodsCategoryDO updateObj = BeanUtils.toBean(updateReqVO, GoodsCategoryDO.class);
        goodsCategoryMapper.updateById(updateObj);
    }

    @Override
    public void deleteGoodsCategory(Long id) {
        // 校验存在
        validateGoodsCategoryExists(id);
        // 删除
        goodsCategoryMapper.deleteById(id);
    }

    private void validateGoodsCategoryExists(Long id) {
        if (goodsCategoryMapper.selectById(id) == null) {
            throw exception(GOODS_CATEGORY_NOT_EXISTS);
        }
    }

    @Override
    public GoodsCategoryDO getGoodsCategory(Integer id) {
        return goodsCategoryMapper.selectById(id);
    }

    @Override
    public PageResult<GoodsCategoryDO> getGoodsCategoryPage(GoodsCategoryPageReqVO pageReqVO) {
        return goodsCategoryMapper.selectPage(pageReqVO);
    }
    @Override
    public List<?> buildTree() {
        // 获取缓存
        if (redisTemplate.hasKey(DictTypeConstants.CARGO_TYPE)) {
            // 如果缓存中存在树形结构数据，则直接返回缓存中的数据
            return (List<Tree<Long>>) redisTemplate.opsForValue().get(DictTypeConstants.CARGO_TYPE);
        } else {
            // 如果缓存中不存在树形结构数据，则从数据库中查询数据并构建树形结构
            List<GoodsCategoryDO> list = goodsCategoryMapper.selectList(Wrappers.<GoodsCategoryDO>lambdaQuery()
                    .eq(GoodsCategoryDO::getStatus, StringPool.ZERO));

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
            redisTemplate.opsForValue().set(DictTypeConstants.CARGO_TYPE, trees);
            return trees;
        }
    }

    @Override
    public Boolean fillChild(Long id) {
        // 检查传入的 id 是否为 null
        if (!Objects.isNull(id)) {
            // 通过 id 查询对应的商品分类数据
            GoodsCategoryDO caseCategoryDataDO = goodsCategoryMapper.selectById(id);
            // 如果查询结果为空，返回 false
            if (Objects.isNull(caseCategoryDataDO)) {
                return false;
            }
            // 获取当前分类及其所有子分类的 id 列表
            List<Long> childNodes = this.getChildList(id, true).stream().map(GoodsCategoryDO::getId).collect(Collectors.toList());
            // 更新当前分类的 childNodes 字段为子分类的 id 列表（以逗号分隔）
            goodsCategoryMapper.update(null, Wrappers.<GoodsCategoryDO>lambdaUpdate().eq(GoodsCategoryDO::getId, id).set(GoodsCategoryDO::getChildNodes, StringUtils.join(childNodes, StringPool.COMMA)));
        } else {
            // 如果传入的 id 为 null，则处理所有商品分类
            // 查询所有商品分类的 id 列表
            List<Long> parentIds = goodsCategoryMapper.selectList().stream().map(GoodsCategoryDO::getId).collect(Collectors.toList());
            // 遍历所有商品分类，更新每个分类的 childNodes 字段为其子分类的 id 列表（以逗号分隔）
            parentIds.forEach(parentId -> {
                List<Long> childNodes = this.getChildList(parentId, true).stream().map(GoodsCategoryDO::getId).collect(Collectors.toList());
                goodsCategoryMapper.update(null, Wrappers.<GoodsCategoryDO>lambdaUpdate().eq(GoodsCategoryDO::getId, parentId).set(GoodsCategoryDO::getChildNodes, StringUtils.join(childNodes, StringPool.COMMA)));
            });
        }
        // 操作成功，返回 true
        return true;
    }

    //获取当前分类及其所有子分类的 id 列表
    @Override
    public List<GoodsCategoryDO> getChildList(Long parentId, Boolean isContainSelf) {
        // 创建一个空的子分类列表
        List<GoodsCategoryDO> childList = new ArrayList<>();
        // 查询所有状态为 0 的商品分类数据
        List<GoodsCategoryDO> allList = goodsCategoryMapper.selectList(Wrappers.<GoodsCategoryDO>lambdaQuery().eq(GoodsCategoryDO::getStatus, StringPool.ZERO));
        // 根据 parentId 查找对应的商品分类
        GoodsCategoryDO parentCategory = allList.stream().filter(e -> e.getId().equals(parentId)).findFirst().get();
        // 如果 isContainSelf 为 true，将当前分类加入子分类列表
        if (isContainSelf) {
            childList.add(parentCategory);
        }
        // 递归查找子分类并将其加入子分类列表
        this.recursion(false, allList, parentCategory, childList);
        // 返回子分类列表
        return childList;
    }

    /**
     * 是否只取叶节点
     * @param leaf
     * @param list
     * @param parentCategory
     * @param childList
     */
    private void recursion(Boolean leaf, List<GoodsCategoryDO> list, GoodsCategoryDO parentCategory, List<GoodsCategoryDO> childList) {
        // 从列表中筛选出当前分类的子分类
        List<GoodsCategoryDO> children = list.stream().filter(e -> e.getParentId().equals(parentCategory.getId())).collect(Collectors.toList());
        // 如果子分类为空，且 leaf 为 true，则将当前分类加入子分类列表
        if (CollectionUtil.isEmpty(children)) {
            if (leaf) {
                childList.add(parentCategory);
            }
            return;
        }
        // 如果 leaf 为 false，则将所有子分类加入子分类列表
        if (!leaf) {
            childList.addAll(children);
        }
        // 递归查找每个子分类的子分类并将其加入子分类列表
        for (GoodsCategoryDO category : children) {
            this.recursion(leaf, list, category, childList);
        }
    }



}

