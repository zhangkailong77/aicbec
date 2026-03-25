package com.srwasu.module.race.controller.admin.jury;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.framework.security.core.LoginUser;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.race.controller.admin.jury.vo.JuryInfoRespVO;
import com.srwasu.module.race.controller.admin.jury.vo.JuryPageReqVO;
import com.srwasu.module.race.controller.admin.jury.vo.JuryRespVO;
import com.srwasu.module.race.controller.admin.jury.vo.JurySaveReqVO;
import com.srwasu.module.race.service.jury.JuryService;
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

@Tag(name = " 竞赛管理后台 - 用户-评委关联信息表	")
@RestController
@RequestMapping("/race/jury")
@Validated
public class JuryController {

    @Resource
    private JuryService juryService;

    @PostMapping("/create")
    @Operation(summary = "创建用户-评委关联信息表	")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<JuryRespVO> createJury(@Valid @RequestBody JurySaveReqVO createReqVO) {
        return success(juryService.createJury(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新用户-评委关联信息表	")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<Boolean> updateJury(@Valid @RequestBody JurySaveReqVO updateReqVO) {
        juryService.updateJury(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除用户-评委关联信息表	")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<Boolean> deleteJury(@RequestParam("id") Integer id) {
        juryService.deleteJury(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得用户-评委关联信息表	")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<JuryRespVO> getJury(@RequestParam("id") Integer id) {
        JuryRespVO jury = juryService.getJury(id);
        return success(jury);
    }

    @GetMapping("/page")
    @Operation(summary = "获得用户-评委关联信息表	分页")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<PageResult<JuryRespVO>> getJuryPage(@Valid JuryPageReqVO pageReqVO) {
        PageResult<JuryRespVO> pageResult = juryService.getJuryPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出用户-评委关联信息表	 Excel")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportJuryExcel(@Valid JuryPageReqVO pageReqVO,
                                HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<JuryRespVO> list = juryService.getJuryPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "用户-评委关联信息表	.xls", "数据", JuryRespVO.class,
                BeanUtils.toBean(list, JuryRespVO.class));
    }


    @GetMapping("/getJuryInfo")
    @Operation(summary = "获得用户-评委关联信息表分页")
    @PermitAll
    public CommonResult<JuryInfoRespVO> getJuryInfo() {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        Long userId = loginUser.getId();
        JuryInfoRespVO pageResult = juryService.getJuryInfo(userId);
        return success(pageResult);
    }
}