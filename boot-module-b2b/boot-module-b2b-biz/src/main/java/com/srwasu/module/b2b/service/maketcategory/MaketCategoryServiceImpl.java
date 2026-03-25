package com.srwasu.module.b2b.service.maketcategory;

import cn.hutool.core.lang.tree.Tree;
import cn.hutool.core.lang.tree.TreeNodeConfig;
import cn.hutool.core.lang.tree.TreeUtil;
import cn.hutool.json.JSONUtil;
import com.srwasu.module.b2b.enums.DictTypeConstants;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import java.util.*;
import com.srwasu.module.b2b.controller.admin.maketcategory.vo.*;
import com.srwasu.module.b2b.dal.dataobject.maketcategory.MaketCategoryDO;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.b2b.dal.mysql.maketcategory.MaketCategoryMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.b2b.enums.ErrorCodeConstants.*;

/**
 * b2b-市场类目 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class MaketCategoryServiceImpl implements MaketCategoryService {

    @Resource
    private MaketCategoryMapper maketCategoryMapper;

    @Resource
    private RedisTemplate redisTemplate;

    @Override
    public Long createMaketCategory(MaketCategorySaveReqVO createReqVO) {
        // 插入
        MaketCategoryDO maketCategory = BeanUtils.toBean(createReqVO, MaketCategoryDO.class);
        maketCategoryMapper.insert(maketCategory);
        // 返回
        return maketCategory.getId();
    }

    @Override
    public void updateMaketCategory(MaketCategorySaveReqVO updateReqVO) {
        // 校验存在
        validateMaketCategoryExists(updateReqVO.getId());
        // 更新
        MaketCategoryDO updateObj = BeanUtils.toBean(updateReqVO, MaketCategoryDO.class);
        maketCategoryMapper.updateById(updateObj);
    }

    @Override
    public void deleteMaketCategory(Long id) {
        // 校验存在
        validateMaketCategoryExists(id);
        // 删除
        maketCategoryMapper.deleteById(id);
    }

    private void validateMaketCategoryExists(Long id) {
        if (maketCategoryMapper.selectById(id) == null) {
            throw exception(B2B_MAKET_CATEGORY_NOT_EXISTS);
        }
    }

    @Override
    public MaketCategoryDO getMaketCategory(Long id) {
        return maketCategoryMapper.selectById(id);
    }

    @Override
    public String getMaketCategoryPage(MaketCategoryPageReqVO pageReqVO) {
        // 获取缓存
        if (redisTemplate.hasKey(DictTypeConstants.MAKET_TYPE)) {
            // 如果缓存中存在树形结构数据，则直接返回缓存中的数据

            return JSONUtil.toJsonStr(redisTemplate.opsForValue().get(DictTypeConstants.MAKET_TYPE));
        } else {
            // 如果缓存中不存在树形结构数据，则从数据库中查询数据并构建树形结构

            List<MaketCategoryDO> list = maketCategoryMapper.selectList();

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
            redisTemplate.opsForValue().set(DictTypeConstants.MAKET_TYPE, JSONUtil.toJsonStr(trees));
            return JSONUtil.toJsonStr(trees);
        }

    }

}