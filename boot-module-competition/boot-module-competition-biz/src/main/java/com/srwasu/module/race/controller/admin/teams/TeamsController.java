package com.srwasu.module.race.controller.admin.teams;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.race.controller.admin.teams.vo.TeamsIndexVO;
import com.srwasu.module.race.controller.admin.teams.vo.TeamsPageReqVO;
import com.srwasu.module.race.controller.admin.teams.vo.TeamsRespVO;
import com.srwasu.module.race.controller.admin.teams.vo.TeamsSaveReqVO;
import com.srwasu.module.race.service.teams.TeamsService;
import com.srwasu.module.race.service.teams.TeamsServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

import static com.srwasu.framework.common.pojo.CommonResult.success;
import static com.srwasu.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = " 竞赛管理后台 - 竞赛单元团队")
@RestController
@RequestMapping("/race/teams")
@Validated
public class TeamsController {

    @Resource
    private TeamsService teamsService;
    @Resource
    private TeamsServiceImpl teamsServiceImpl;

    @PostMapping("/create")
    @Operation(summary = "创建竞赛单元团队")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<Integer> createTeams(@Valid @RequestBody TeamsSaveReqVO createReqVO) {
        return success(teamsService.createTeams(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新竞赛单元团队")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<Boolean> updateTeams(@Valid @RequestBody TeamsSaveReqVO updateReqVO) {
        teamsService.updateTeams(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除竞赛单元团队")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<Boolean> deleteTeams(@RequestParam("id") Integer id) {
        teamsService.deleteTeams(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得竞赛单元团队")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<TeamsRespVO> getTeams(@RequestParam("id") Integer id) {
        TeamsRespVO teams = teamsService.getTeams(id);
        return success(teams);
    }

    @GetMapping("/getIndex")
    @Operation(summary = "获得地图团队分布")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<List<TeamsIndexVO>> getIndex() {
        List<TeamsIndexVO> teamsIndexVOList = teamsService.getIndex();
        return success(teamsIndexVOList);
    }

    @GetMapping("/page")
    @Operation(summary = "获得竞赛单元团队分页")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<PageResult<TeamsRespVO>> getTeamsPage(@Valid TeamsPageReqVO pageReqVO) {
        PageResult<TeamsRespVO> pageResult = teamsService.getTeamsPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出团队例子Excel")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportTeamsExcel(HttpServletResponse response) throws IOException {
        teamsServiceImpl.writeDataToExcel(response);
    }

    @PostMapping("/import")
    @Operation(summary = "批量导入团队")
    @Parameters({
            @Parameter(name = "file", description = "Excel 文件", required = true),
    })
//    @PreAuthorize("@ss.hasPermission('system:user:import')")
    @PermitAll
    public CommonResult<Object> importExcel(@RequestParam("file") MultipartFile file) throws Exception {
        List<TeamsRespVO> list = teamsServiceImpl.readTeamsFromExcel(file);
        return success(teamsService.importTeams(list));
    }

}