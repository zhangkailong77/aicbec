package com.srwasu.module.race.controller.admin.worksgrade;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.framework.security.core.LoginUser;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.race.controller.admin.worksgrade.vo.WorksGradePageReqVO;
import com.srwasu.module.race.controller.admin.worksgrade.vo.WorksGradeRespVO;
import com.srwasu.module.race.controller.admin.worksgrade.vo.WorksGradeSaveReqVO;
import com.srwasu.module.race.dal.dataobject.worksgrade.WorksGradeDO;
import com.srwasu.module.race.service.worksgrade.WorksGradeService;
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

@Tag(name = " 竞赛管理后台 - 作品评分表	")
@RestController
@RequestMapping("/race/works-grade")
@Validated
public class WorksGradeController {

    @Resource
    private WorksGradeService worksGradeService;

    @PostMapping("/create")
    @Operation(summary = "创建作品评分表	")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<Integer> createWorksGrade(@Valid @RequestBody WorksGradeSaveReqVO createReqVO) {
        return success(worksGradeService.createWorksGrade(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新作品评分表	")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<Object> updateWorksGrade(@Valid @RequestBody WorksGradeSaveReqVO updateReqVO) {
        Boolean aBoolean = worksGradeService.updateWorksGrade(updateReqVO);
        CommonResult result=new CommonResult();
        if (!aBoolean){
            result.setCode(1000);
            result.setMsg("评委评审时间未开始或已结束");
        }
        return result;
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除作品评分表	")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<Boolean> deleteWorksGrade(@RequestParam("id") Integer id) {
        worksGradeService.deleteWorksGrade(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得作品评分表	")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<WorksGradeRespVO> getWorksGrade(@RequestParam("id") Integer id) {
        WorksGradeDO worksGrade = worksGradeService.getWorksGrade(id);
        return success(BeanUtils.toBean(worksGrade, WorksGradeRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得作品评分表	分页")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<PageResult<WorksGradeRespVO>> getWorksGradePage(@Valid WorksGradePageReqVO pageReqVO) {

        PageResult<WorksGradeDO> pageResult = worksGradeService.getWorksGradePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, WorksGradeRespVO.class));
    }
    @GetMapping("/teamPage")
    @Operation(summary = "获得团队作品评分表	分页")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<PageResult<WorksGradeRespVO>> getTeamsWorksGradePage(@Valid WorksGradePageReqVO pageReqVO) {

        PageResult<WorksGradeDO> pageResult = worksGradeService.getTeamsWorksGradePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, WorksGradeRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出作品评分表	 Excel")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportWorksGradeExcel(@Valid WorksGradePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<WorksGradeDO> list = worksGradeService.getWorksGradePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "作品评分表	.xls", "数据", WorksGradeRespVO.class,
                        BeanUtils.toBean(list, WorksGradeRespVO.class));
    }

}