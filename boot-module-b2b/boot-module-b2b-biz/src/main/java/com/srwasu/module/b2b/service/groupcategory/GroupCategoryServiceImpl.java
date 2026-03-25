package com.srwasu.module.b2b.service.groupcategory;

import cn.hutool.core.lang.tree.Tree;
import cn.hutool.core.lang.tree.TreeNode;
import cn.hutool.core.lang.tree.TreeNodeConfig;
import cn.hutool.core.lang.tree.parser.DefaultNodeParser;
import cn.hutool.json.JSONUtil;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import java.util.*;
import java.util.stream.Collectors;

import com.srwasu.module.b2b.controller.admin.groupcategory.vo.*;
import com.srwasu.module.b2b.dal.dataobject.groupcategory.GroupCategoryDO;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.b2b.dal.mysql.groupcategory.GroupCategoryMapper;
import com.srwasu.module.b2b.enums.DictTypeConstants;
import cn.hutool.core.lang.tree.TreeUtil;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.b2b.enums.ErrorCodeConstants.*;

/**
 * b2b-分组类别 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class GroupCategoryServiceImpl implements GroupCategoryService {

    @Resource
    private GroupCategoryMapper groupCategoryMapper;

    @Resource
    private RedisTemplate redisTemplate;


    @Override
    public Long createGroupCategory(GroupCategorySaveReqVO createReqVO) {
        // 插入
        GroupCategoryDO groupCategory = BeanUtils.toBean(createReqVO, GroupCategoryDO.class);
        groupCategoryMapper.insert(groupCategory);
        // 返回
        return groupCategory.getId();
    }

    @Override
    public void updateGroupCategory(GroupCategorySaveReqVO updateReqVO) {
        // 校验存在
        validateGroupCategoryExists(updateReqVO.getId());
        // 更新
        GroupCategoryDO updateObj = BeanUtils.toBean(updateReqVO, GroupCategoryDO.class);
        groupCategoryMapper.updateById(updateObj);
    }

    @Override
    public void deleteGroupCategory(Long id) {
        // 校验存在
        validateGroupCategoryExists(id);
        // 删除
        groupCategoryMapper.deleteById(id);
    }

    private void validateGroupCategoryExists(Long id) {
        if (groupCategoryMapper.selectById(id) == null) {
            throw exception(B2B_GROUP_CATEGORY_NOT_EXISTS);
        }
    }

    @Override
    public GroupCategoryDO getGroupCategory(Long id) {
        return groupCategoryMapper.selectById(id);
    }

    @Override
    public List<GroupCategoryDO>  getGroupCategoryPage(GroupCategoryPageReqVO pageReqVO) {

            List<GroupCategoryDO> list = groupCategoryMapper.selectList();
            return list.stream()
                    .filter(item -> (item.getParentId() == 0))
                    .map(item -> item.setChildren(getChild(item.getId(), list)))
                    .sorted(Comparator.comparingInt(item -> (item.getSort() == null ? 0 : item.getSort())))
                    .collect(Collectors.toList());

    }

    @Override
    public Boolean batchUpdateGroup(List<GroupCategorySaveReqVO> pageReqVO) {
        List<GroupCategoryDO> list=new ArrayList<>();
        pageReqVO.forEach(l->{
            list.add(BeanUtils.toBean(l,GroupCategoryDO.class));
        });
        groupCategoryMapper.updateBatch(list);
        return true;
    }

    private List<GroupCategoryDO> getChild(Long id,List<GroupCategoryDO> list){
        return list.stream()
                .filter(item -> item.getParentId().equals(id))
                .map(item -> item.setChildren(getChild(item.getId(), list)))
                .sorted(Comparator.comparingInt(item -> (item.getSort() == null ? 0 : item.getSort())))
                .collect(Collectors.toList());
    }
}