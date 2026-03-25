package com.srwasu.module.b2b.service.groupcategory;

import cn.hutool.core.lang.tree.Tree;
import com.srwasu.module.b2b.controller.admin.groupcategory.vo.*;
import com.srwasu.module.b2b.dal.dataobject.groupcategory.GroupCategoryDO;

import javax.validation.Valid;
import java.util.List;

/**
 * b2b-分组类别 Service 接口
 *
 * @author BOOT源码
 */
public interface GroupCategoryService {

    /**
     * 创建b2b-分组类别
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createGroupCategory(@Valid GroupCategorySaveReqVO createReqVO);

    /**
     * 更新b2b-分组类别
     *
     * @param updateReqVO 更新信息
     */
    void updateGroupCategory(@Valid GroupCategorySaveReqVO updateReqVO);

    /**
     * 删除b2b-分组类别
     *
     * @param id 编号
     */
    void deleteGroupCategory(Long id);

    /**
     * 获得b2b-分组类别
     *
     * @param id 编号
     * @return b2b-分组类别
     */
    GroupCategoryDO getGroupCategory(Long id);

    /**
     * 获得b2b-分组类别分页
     *
     * @param pageReqVO 分页查询
     * @return b2b-分组类别分页
     */
    List<GroupCategoryDO>  getGroupCategoryPage(GroupCategoryPageReqVO pageReqVO);

    Boolean batchUpdateGroup(List<GroupCategorySaveReqVO> pageReqVO);
}