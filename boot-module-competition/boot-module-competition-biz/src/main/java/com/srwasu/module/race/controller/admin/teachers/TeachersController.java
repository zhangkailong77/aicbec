package com.srwasu.module.race.controller.admin.teachers;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.race.controller.admin.teachers.vo.TeachersPageReqVO;
import com.srwasu.module.race.controller.admin.teachers.vo.TeachersRespVO;
import com.srwasu.module.race.controller.admin.teachers.vo.TeachersSaveReqVO;
import com.srwasu.module.race.dal.dataobject.teachers.TeachersDO;
import com.srwasu.module.race.service.teachers.TeachersService;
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

@Tag(name = " 竞赛管理后台 - 指导老师表	")
@RestController
@RequestMapping("/race/teachers")
@Validated
public class TeachersController {

    @Resource
    private TeachersService teachersService;

    @PostMapping("/create")
    @Operation(summary = "创建指导老师表	")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<Integer> createTeachers(@Valid @RequestBody TeachersSaveReqVO createReqVO) {
        return success(teachersService.createTeachers(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新指导老师表	")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<Boolean> updateTeachers(@Valid @RequestBody TeachersSaveReqVO updateReqVO) {
        teachersService.updateTeachers(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除指导老师表	")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<Boolean> deleteTeachers(@RequestParam("id") Integer id) {
        teachersService.deleteTeachers(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得指导老师表	")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<TeachersRespVO> getTeachers(@RequestParam("id") Integer id) {
        TeachersDO teachers = teachersService.getTeachers(id);
        return success(BeanUtils.toBean(teachers, TeachersRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得指导老师表	分页")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<PageResult<TeachersRespVO>> getTeachersPage(@Valid TeachersPageReqVO pageReqVO) {
        PageResult<TeachersDO> pageResult = teachersService.getTeachersPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, TeachersRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出指导老师表	 Excel")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportTeachersExcel(@Valid TeachersPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<TeachersDO> list = teachersService.getTeachersPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "指导老师表	.xls", "数据", TeachersRespVO.class,
                        BeanUtils.toBean(list, TeachersRespVO.class));
    }

}