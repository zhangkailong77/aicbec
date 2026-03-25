package com.srwasu.module.aliexpress.service.goodscategory.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.lang.tree.Tree;
import cn.hutool.core.lang.tree.TreeNodeConfig;
import cn.hutool.core.lang.tree.TreeUtil;
import com.baomidou.mybatisplus.core.toolkit.StringPool;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.srwasu.module.aliexpress.enums.DictTypeConstants;
import com.srwasu.module.aliexpress.service.goodscategory.AliExpGoodsCategoryService;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.poifs.property.Child;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import com.srwasu.module.aliexpress.controller.admin.goodscategory.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.goodscategory.AliExpGoodsCategoryDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.aliexpress.dal.mysql.goodscategory.AliExpGoodsCategoryMapper;

import javax.annotation.Resource;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.aliexpress.enums.ErrorCodeConstants.*;

/**
 * 速卖通-商品类别 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class AliExpGoodsCategoryServiceImpl implements AliExpGoodsCategoryService {

    @Resource
    private AliExpGoodsCategoryMapper aliExpGoodsCategoryMapper;

    @Resource
    private RedisTemplate redisTemplate;

    @Override
    public Long createGoodsCategory(AliExpGoodsCategorySaveReqVO createReqVO) {
        // 插入
        AliExpGoodsCategoryDO goodsCategory = BeanUtils.toBean(createReqVO, AliExpGoodsCategoryDO.class);
        aliExpGoodsCategoryMapper.insert(goodsCategory);
        // 返回
        return goodsCategory.getId();
    }

    @Override
    public void updateGoodsCategory(AliExpGoodsCategorySaveReqVO updateReqVO) {
        // 校验存在
        validateGoodsCategoryExists(updateReqVO.getId());
        // 更新
        AliExpGoodsCategoryDO updateObj = BeanUtils.toBean(updateReqVO, AliExpGoodsCategoryDO.class);
        aliExpGoodsCategoryMapper.updateById(updateObj);
    }

    @Override
    public void deleteGoodsCategory(Long id) {
        // 校验存在
        validateGoodsCategoryExists(id);
        // 删除
        aliExpGoodsCategoryMapper.deleteById(id);
    }

    private void validateGoodsCategoryExists(Long id) {
        if (aliExpGoodsCategoryMapper.selectById(id) == null) {
            throw exception(GOODS_CATEGORY_NOT_EXISTS);
        }
    }

    @Override
    public AliExpGoodsCategoryDO getGoodsCategory(Long id) {
        return aliExpGoodsCategoryMapper.selectById(id);
    }

    @Override
    public PageResult<AliExpGoodsCategoryDO> getGoodsCategoryPage(AliExpGoodsCategoryPageReqVO pageReqVO) {
        return aliExpGoodsCategoryMapper.selectPage(pageReqVO);
    }

    @Override
    public List<?> buildTree(String param) {
        if (StringUtils.isNotEmpty(param)) {
            List<Tree<Long>> trees = (List<Tree<Long>>) redisTemplate.opsForValue().get(DictTypeConstants.CARGO_TYPE);
            List<Tree<Long>> filterTree = trees.stream().map(tree -> {
                if (tree.getName().toString().toLowerCase().contains(param.toLowerCase())) {
                    return tree;
                }
                List<Tree<Long>> childs = tree.getChildren().stream().filter(child -> {
                    return child.getName().toString().toLowerCase().contains(param.toLowerCase());
                }).collect(Collectors.toList());
                if (CollectionUtils.isNotEmpty(childs)) {
                    tree.setChildren(childs);
                    return tree;
                } else {
                    List<Tree<Long>> childrenTrees = tree.getChildren().stream().map(child -> {
                        List<Tree<Long>> children = Optional.ofNullable(child.getChildren()).orElse(new ArrayList());
                        List<Tree<Long>> collect = children.stream().filter(item -> {
                            return item.getName().toString().toLowerCase().contains(param.toLowerCase());
                        }).collect(Collectors.toList());
                        child.setChildren(collect);
                        return child;
                    }).filter(item -> CollectionUtils.isNotEmpty(item.getChildren())).collect(Collectors.toList());
                    tree.setChildren(childrenTrees);
                    return tree;
                }
            }).filter(item -> CollectionUtils.isNotEmpty(item.getChildren())).collect(Collectors.toList());
            return filterTree;
        }
        if (redisTemplate.hasKey(DictTypeConstants.CARGO_TYPE)) {
            return (List<Tree<Long>>) redisTemplate.opsForValue().get(DictTypeConstants.CARGO_TYPE);
        } else {
            List<AliExpGoodsCategoryDO> list = aliExpGoodsCategoryMapper.selectList(Wrappers.<AliExpGoodsCategoryDO>lambdaQuery()
                    .eq(AliExpGoodsCategoryDO::getStatus, StringPool.ZERO));
            TreeNodeConfig config = new TreeNodeConfig();
            config.setIdKey("id");
            config.setParentIdKey("parentId");
            List<Tree<Long>> trees = TreeUtil.build(list, 0L, config, ((object, treeNode) -> {
                treeNode.putExtra("id", object.getId());
                treeNode.putExtra("parentId", object.getParentId());
                treeNode.putExtra("name", object.getName());
                treeNode.putExtra("url", object.getUrl());
            }));
            redisTemplate.opsForValue().set(DictTypeConstants.CARGO_TYPE, trees);
            return trees;
        }
    }

    @Override
    public Boolean fillChild(Long id) {
        if (!Objects.isNull(id)) {
            AliExpGoodsCategoryDO caseCategoryDataDO = aliExpGoodsCategoryMapper.selectById(id);
            if (Objects.isNull(caseCategoryDataDO)) {
                return false;
            }
            List<Long> childNodes = this.getChildList(id, true).stream().map(AliExpGoodsCategoryDO::getId).collect(Collectors.toList());
            aliExpGoodsCategoryMapper.update(null, Wrappers.<AliExpGoodsCategoryDO>lambdaUpdate().eq(AliExpGoodsCategoryDO::getId, id).set(AliExpGoodsCategoryDO::getChildNodes, StringUtils.join(childNodes, StringPool.COMMA)));
        } else {
            List<Long> parentIds = aliExpGoodsCategoryMapper.selectList().stream().map(AliExpGoodsCategoryDO::getId).collect(Collectors.toList());
            parentIds.stream().forEach(parentId -> {
                List<Long> childNodes = this.getChildList(parentId, true).stream().map(AliExpGoodsCategoryDO::getId).collect(Collectors.toList());
                aliExpGoodsCategoryMapper.update(null, Wrappers.<AliExpGoodsCategoryDO>lambdaUpdate().eq(AliExpGoodsCategoryDO::getId, parentId).set(AliExpGoodsCategoryDO::getChildNodes, StringUtils.join(childNodes, StringPool.COMMA)));

            });
        }
        return true;
    }

    @Override
    public List<AliExpGoodsCategoryDO> getChildList(Long parentId, Boolean isContainSelf) {
        List<AliExpGoodsCategoryDO> childList = new ArrayList<>();
        List<AliExpGoodsCategoryDO> allList = aliExpGoodsCategoryMapper.selectList(Wrappers.<AliExpGoodsCategoryDO>lambdaQuery().eq(AliExpGoodsCategoryDO::getStatus, StringPool.ZERO));
        AliExpGoodsCategoryDO parentCategory = allList.stream().filter(e -> e.getId().equals(parentId)).findFirst().get();
        if (isContainSelf) {
            childList.add(parentCategory);
        }
        this.recursion(false, allList, parentCategory, childList);
        return childList;
    }

    /**
     * 是否只取叶节点
     *
     * @param leaf
     * @param list
     * @param parentCategory
     * @param childList
     */
    private void recursion(Boolean leaf, List<AliExpGoodsCategoryDO> list, AliExpGoodsCategoryDO parentCategory, List<AliExpGoodsCategoryDO> childList) {
        List<AliExpGoodsCategoryDO> children = list.stream().filter(e -> e.getParentId().equals(parentCategory.getId())).collect(Collectors.toList());
        if (CollectionUtil.isEmpty(children)) {
            if (leaf) {
                childList.add(parentCategory);
            }
            return;
        }
        if (!leaf) {
            childList.addAll(children);
        }
        for (AliExpGoodsCategoryDO category : children) {
            this.recursion(leaf, list, category, childList);
        }
    }

}