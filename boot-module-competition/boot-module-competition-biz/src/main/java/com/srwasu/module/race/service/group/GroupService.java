package com.srwasu.module.race.service.group;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.race.controller.admin.group.vo.GroupPageReqVO;
import com.srwasu.module.race.controller.admin.group.vo.GroupSaveReqVO;
import com.srwasu.module.race.dal.dataobject.group.GroupDO;

import javax.validation.Valid;

/**
 * 赛程分组 Service 接口
 *
 * @author 管理员账号
 */
public interface GroupService {

    /**
     * 创建赛程分组
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createGroup(@Valid GroupSaveReqVO createReqVO);

    /**
     * 更新赛程分组
     *
     * @param updateReqVO 更新信息
     */
    void updateGroup(@Valid GroupSaveReqVO updateReqVO);

    /**
     * 删除赛程分组
     *
     * @param id 编号
     */
    void deleteGroup(Integer id);

    /**
     * 获得赛程分组
     *
     * @param id 编号
     * @return 赛程分组
     */
    GroupDO getGroup(Integer id);

    /**
     * 获得赛程分组分页
     *
     * @param pageReqVO 分页查询
     * @return 赛程分组分页
     */
    PageResult<GroupDO> getGroupPage(GroupPageReqVO pageReqVO);

}