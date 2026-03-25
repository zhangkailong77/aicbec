package com.srwasu.module.race.controller.admin.group;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.race.controller.admin.group.vo.GroupPageReqVO;
import com.srwasu.module.race.controller.admin.group.vo.GroupRespVO;
import com.srwasu.module.race.controller.admin.group.vo.GroupSaveReqVO;
import com.srwasu.module.race.dal.dataobject.group.GroupDO;
import com.srwasu.module.race.service.group.GroupService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

import static com.srwasu.framework.common.pojo.CommonResult.success;
import static com.srwasu.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 赛程分组")
@RestController
@RequestMapping("/race/group")
@Validated
public class GroupController {

    @Resource
    private GroupService groupService;

    @PostMapping("/create")
    @Operation(summary = "创建赛程分组")
//    @PreAuthorize("@ss.hasPermission('race:group:create')")
    @PermitAll
    public CommonResult<Integer> createGroup(@Valid @RequestBody GroupSaveReqVO createReqVO) {
        return success(groupService.createGroup(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新赛程分组")
//    @PreAuthorize("@ss.hasPermission('race:group:create')")
    @PermitAll
    public CommonResult<Boolean> updateGroup(@Valid @RequestBody GroupSaveReqVO updateReqVO) {
        groupService.updateGroup(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除赛程分组")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('race:group:create')")
    @PermitAll
    public CommonResult<Boolean> deleteGroup(@RequestParam("id") Integer id) {
        groupService.deleteGroup(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得赛程分组")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('race:group:create')")
    @PermitAll
    public CommonResult<GroupRespVO> getGroup(@RequestParam("id") Integer id) {
        GroupDO group = groupService.getGroup(id);
        return success(BeanUtils.toBean(group, GroupRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得赛程分组分页")
//    @PreAuthorize("@ss.hasPermission('race:group:create')")
    @PermitAll
    public CommonResult<PageResult<GroupRespVO>> getGroupPage(@Valid GroupPageReqVO pageReqVO) {
        PageResult<GroupDO> pageResult = groupService.getGroupPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, GroupRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出赛程分组 Excel")
//    @PreAuthorize("@ss.hasPermission('race:group:create')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportGroupExcel(@Valid GroupPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<GroupDO> list = groupService.getGroupPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "赛程分组.xls", "数据", GroupRespVO.class,
                        BeanUtils.toBean(list, GroupRespVO.class));
    }

}