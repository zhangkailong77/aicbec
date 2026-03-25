package com.srwasu.module.race.controller.admin.schedules;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.framework.security.core.LoginUser;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.race.controller.admin.schedules.vo.*;
import com.srwasu.module.race.controller.admin.teammenbers.vo.TeamAndTeacherMenbersResVO;
import com.srwasu.module.race.dal.dataobject.group.GroupDO;
import com.srwasu.module.race.dal.dataobject.schedules.SchedulesDO;
import com.srwasu.module.race.dal.dataobject.teams.TeamsDO;
import com.srwasu.module.race.service.schedules.SchedulesService;
import com.srwasu.module.race.service.schedules.SchedulesServiceImpl;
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
import java.util.Map;

import static com.srwasu.framework.common.pojo.CommonResult.success;
import static com.srwasu.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = " 竞赛管理后台 - 赛程")
@RestController
@RequestMapping("/race/schedules")
@Validated
public class SchedulesController {

    @Resource
    private SchedulesService schedulesService;
    @Resource
    private SchedulesServiceImpl schedulesServiceImpl;
    @Resource
    private TeamMenbersService teamMenbersService;

    @PostMapping("/create")
    @Operation(summary = "创建赛程")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<Integer> createSchedules(@Valid @RequestBody SchedulesSaveReqVO createReqVO) {
        return success(schedulesService.createSchedules(createReqVO));
    }
    @GetMapping("/isExists")
    @Operation(summary = "获取评委是否已有关联作品评分表,false表示不能删除，有关联作品")
    @Parameter(name = "jId", description = "评委id", required = true, example = "1024")
    @Parameter(name = "sId", description = "竞赛id", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<Object> isExists(@RequestParam("jId") Integer jId,@RequestParam("sId") Integer sId) {
        boolean schedules = schedulesService.isExists(jId,sId);
        return success(schedules);
    }
    @GetMapping("/getSchedulesGroup")
    @Operation(summary = "获取分组数据")
    @Parameter(name = "sId", description = "竞赛id", required = true, example = "1024")
    @Parameter(name = "count", description = "分组数量", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<List<GroupDO>> getSchedulesGroup(@RequestParam("sId") Integer sId, @RequestParam("count") Integer count) {
        List<GroupDO> schedules = schedulesService.getSchedulesGroup(sId,count);
        return success(schedules);
    }

    @PutMapping("/update")
    @Operation(summary = "更新赛程")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<Boolean> updateSchedules(@Valid @RequestBody SchedulesSaveReqVO updateReqVO) {
        schedulesService.updateSchedules(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除赛程")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<Boolean> deleteSchedules(@RequestParam("id") Integer id) {
        schedulesService.deleteSchedules(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得赛程")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<SchedulesRespVO> getSchedules(@RequestParam("id") Integer id) {
        SchedulesRespVO schedules = schedulesService.getSchedules(id);
        return success(schedules);
    }

    @GetMapping("/getListPage")
    @Operation(summary = "获得分数列表")
    @Parameter(name = "id", description = "赛程编号", required = true, example = "1")
    @Parameter(name = "pageSize", description = "当前页个数", required = true, example = "10")
    @Parameter(name = "pageIndex", description = "当前页码", required = true, example = "1")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<PageResult<getListRespVO>> getListPage(@RequestParam("id") Integer id,@RequestParam("pageSize") Integer pageSize,@RequestParam("pageIndex") Integer pageIndex) {
        List<Integer> teams =schedulesService.getTeams(id);

        PageResult<getListRespVO> schedules = schedulesService.select(id,pageSize,pageIndex);
        return success(schedules);
    }
    @GetMapping("/getDetailListPage")
    @Operation(summary = "获得详细分数列表")
    @Parameter(name = "id", description = "赛程编号", required = true, example = "1")
    @Parameter(name = "pageSize", description = "当前页个数", required = true, example = "10")
    @Parameter(name = "pageIndex", description = "当前页码", required = true, example = "1")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<PageResult<getDetailRespVO>> getDetailListPage(@RequestParam("id") Integer id,@RequestParam("pageSize") Integer pageSize,@RequestParam("pageIndex") Integer pageIndex) {
        PageResult<getDetailRespVO> schedules = schedulesService.select11(id,pageSize,pageIndex);
        return success(schedules);
    }

    @PutMapping("/updateDetailList")
    @Operation(summary = "修改详细分数列表")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<Object> getDetailListPage(@Valid @RequestBody getDetailRespVO getDetailResp) {
        Boolean schedules = schedulesService.updateDetailList(getDetailResp);
        return success(schedules);
    }

    @GetMapping("/getGradingProgressList")
    @Operation(summary = "评分进度列表")
    @Parameter(name = "id", description = "赛程编号", required = true, example = "1")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<List<getGradingProgressListVO>> getListPage(@RequestParam("id") Integer id) {
        List<getGradingProgressListVO> getGradingProgressListVOS = schedulesService.getGradingProgressList(id);
        return success(getGradingProgressListVOS);
    }
    @GetMapping("/getIndexAll")
    @Operation(summary = "首页八大数据")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<List<Map<String,Long>>> getIndexAll() {
        List<Map<String,Long>> getGradingProgressListVOS = schedulesService.getIndexAll();
        return success(getGradingProgressListVOS);
    }
    @GetMapping("/getP")
    @Operation(summary = "省份筛选")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<List<TeamsDO>> getP() {
        List<TeamsDO> getGradingProgressListVOS = schedulesService.getP();
        return success(getGradingProgressListVOS);
    }

    @GetMapping("/page")
    @Operation(summary = "获得赛程分页")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<PageResult<SchedulesRespVO>> getSchedulesPage(@Valid SchedulesPageReqVO pageReqVO) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        assert loginUser != null;
        TeamAndTeacherMenbersResVO result= teamMenbersService.getTeamInfo(loginUser.getId());
        if (result.getTeamsDO()!=null) {
            pageReqVO.setTeamIds(result.getTeamsDO().getId().toString());
        }
        PageResult<SchedulesDO> pageResult = schedulesService.getSchedulesPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SchedulesRespVO.class));
    }


    @PostMapping("/export-excel")
    @Operation(summary = "导出团队详细分数 Excel")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportSchedulesExcel(@Valid @RequestBody ExportRequest getDetailResp,
                                     HttpServletResponse response) throws IOException {
        List<getDetailRespVO> getDetailResp1 = getDetailResp.getGetDetailResp();
        Integer scheduleId = getDetailResp1.get(0).getPlatformScoreDOList().get(0).getScheduleId();
        Integer type = schedulesService.getSchedules(scheduleId).getType();
        if (type==0){
            schedulesServiceImpl.writeDataToExcel(getDetailResp.getGetDetailResp(),response);
        }else {
            schedulesServiceImpl.writeDataToExcel1(getDetailResp.getGetDetailResp(),response);
        }

    }

}