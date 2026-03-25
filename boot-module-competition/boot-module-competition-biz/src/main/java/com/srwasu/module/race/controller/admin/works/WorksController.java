package com.srwasu.module.race.controller.admin.works;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.race.controller.admin.works.vo.WorksPageReqVO;
import com.srwasu.module.race.controller.admin.works.vo.WorksRespVO;
import com.srwasu.module.race.controller.admin.works.vo.WorksSaveReqVO;
import com.srwasu.module.race.dal.dataobject.works.WorksDO;
import com.srwasu.module.race.service.works.WorksService;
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

@Tag(name = " 竞赛管理后台 - 作品")
@RestController
@RequestMapping("/race/works")
@Validated
public class WorksController {

    @Resource
    private WorksService worksService;

    @PostMapping("/create")
    @Operation(summary = "创建作品")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<Integer> createWorks(@Valid @RequestBody WorksSaveReqVO createReqVO) {
        return success(worksService.createWorks(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新作品")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<Boolean> updateWorks(@Valid @RequestBody WorksSaveReqVO updateReqVO) {
        worksService.updateWorks(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除作品")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<Boolean> deleteWorks(@RequestParam("id") Integer id) {
        worksService.deleteWorks(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得作品")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<WorksRespVO> getWorks(@RequestParam("id") Integer id) {
        WorksDO works = worksService.getWorks(id);
        return success(BeanUtils.toBean(works, WorksRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得作品分页")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<PageResult<WorksRespVO>> getWorksPage(@Valid WorksPageReqVO pageReqVO) {
        PageResult<WorksDO> pageResult = worksService.getWorksPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, WorksRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出作品 Excel")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportWorksExcel(@Valid WorksPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<WorksDO> list = worksService.getWorksPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "作品.xls", "数据", WorksRespVO.class,
                        BeanUtils.toBean(list, WorksRespVO.class));
    }

}