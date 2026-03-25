package com.srwasu.module.race.controller.admin.teammenbers;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.framework.security.core.LoginUser;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.race.controller.admin.teammenbers.vo.TeamAndTeacherMenbersResVO;
import com.srwasu.module.race.controller.admin.teammenbers.vo.TeamMenbersPageReqVO;
import com.srwasu.module.race.controller.admin.teammenbers.vo.TeamMenbersRespVO;
import com.srwasu.module.race.controller.admin.teammenbers.vo.TeamMenbersSaveReqVO;
import com.srwasu.module.race.dal.dataobject.teammenbers.TeamMenbersDO;
import com.srwasu.module.race.service.teammenbers.TeamMenbersService;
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

@Tag(name = " 竞赛管理后台 - 参赛队员团队关联表	")
@RestController
@RequestMapping("/race/team-menbers")
@Validated
public class TeamMenbersController {

    @Resource
    private TeamMenbersService teamMenbersService;

    @PostMapping("/create")
    @Operation(summary = "创建参赛队员团队关联表	")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<Integer> createTeamMenbers(@Valid @RequestBody TeamMenbersSaveReqVO createReqVO) {
        return success(teamMenbersService.createTeamMenbers(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新参赛队员团队关联表	")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<Boolean> updateTeamMenbers(@Valid @RequestBody TeamMenbersSaveReqVO updateReqVO) {
        teamMenbersService.updateTeamMenbers(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除参赛队员团队关联表	")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<Boolean> deleteTeamMenbers(@RequestParam("id") Integer id) {
        teamMenbersService.deleteTeamMenbers(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得参赛队员团队关联表	")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<TeamMenbersRespVO> getTeamMenbers(@RequestParam("id") Integer id) {
        TeamMenbersDO teamMenbers = teamMenbersService.getTeamMenbers(id);
        return success(BeanUtils.toBean(teamMenbers, TeamMenbersRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得参赛队员团队关联表	分页")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<PageResult<TeamMenbersRespVO>> getTeamMenbersPage(@Valid TeamMenbersPageReqVO pageReqVO) {
        PageResult<TeamMenbersDO> pageResult = teamMenbersService.getTeamMenbersPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, TeamMenbersRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出参赛队员团队关联表	 Excel")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportTeamMenbersExcel(@Valid TeamMenbersPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<TeamMenbersDO> list = teamMenbersService.getTeamMenbersPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "参赛队员团队关联表	.xls", "数据", TeamMenbersRespVO.class,
                        BeanUtils.toBean(list, TeamMenbersRespVO.class));
    }


    @GetMapping("/getTeamInfo")
    @Operation(summary = "获取当前登录人的团队信息")
    @PermitAll
    public CommonResult<TeamAndTeacherMenbersResVO> getTeamInfo()  {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        assert loginUser != null;
        TeamAndTeacherMenbersResVO result= teamMenbersService.getTeamInfo(loginUser.getId());
        CommonResult info=new CommonResult();
        info.setData(result);
        return info;
    }
}