package com.srwasu.module.race.controller.admin.platformscore;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.race.controller.admin.platformscore.vo.PlatformScorePageReqVO;
import com.srwasu.module.race.controller.admin.platformscore.vo.PlatformScoreRespVO;
import com.srwasu.module.race.controller.admin.platformscore.vo.PlatformScoreSaveReqVO;
import com.srwasu.module.race.dal.dataobject.platformscore.PlatformScoreDO;
import com.srwasu.module.race.service.platformscore.PlatformScoreService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.scheduling.annotation.Async;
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

@Tag(name = "管理后台 - 平台操作得分")
@RestController
@RequestMapping("/race/platform-score")
@Validated
public class PlatformScoreController {

    @Resource
    private PlatformScoreService platformScoreService;

    @PostMapping("/create")
    @Operation(summary = "创建平台操作得分")
//    @PreAuthorize("@ss.hasPermission('race:platform-score:create')")
    @PermitAll
    public CommonResult<Integer> createPlatformScore(@Valid @RequestBody PlatformScoreSaveReqVO createReqVO) {
        return success(platformScoreService.createPlatformScore(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新平台操作得分")
//    @PreAuthorize("@ss.hasPermission('race:platform-score:create')")
    @PermitAll
    public CommonResult<Boolean> updatePlatformScore(@Valid @RequestBody PlatformScoreSaveReqVO updateReqVO) {
        platformScoreService.updatePlatformScore(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除平台操作得分")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('race:platform-score:create')")
    @PermitAll
    public CommonResult<Boolean> deletePlatformScore(@RequestParam("id") Integer id) {
        platformScoreService.deletePlatformScore(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得平台操作得分")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('race:platform-score:create')")
    @PermitAll
    public CommonResult<PlatformScoreRespVO> getPlatformScore(@RequestParam("id") Integer id) {
        PlatformScoreDO platformScore = platformScoreService.getPlatformScore(id);
        return success(BeanUtils.toBean(platformScore, PlatformScoreRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得平台操作得分分页")
//    @PreAuthorize("@ss.hasPermission('race:platform-score:create')")
    @PermitAll
    public CommonResult<PageResult<PlatformScoreRespVO>> getPlatformScorePage(@Valid PlatformScorePageReqVO pageReqVO) {
        PageResult<PlatformScoreDO> pageResult = platformScoreService.getPlatformScorePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, PlatformScoreRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出平台操作得分 Excel")
//    @PreAuthorize("@ss.hasPermission('race:platform-score:create')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportPlatformScoreExcel(@Valid PlatformScorePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<PlatformScoreDO> list = platformScoreService.getPlatformScorePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "平台操作得分.xls", "数据", PlatformScoreRespVO.class,
                        BeanUtils.toBean(list, PlatformScoreRespVO.class));
    }

    @PostMapping("/updateStatus")
    @Operation(summary = "更新作品状态")
    @PermitAll
    public CommonResult<Boolean> updateStatus(@Valid @RequestBody PlatformScoreSaveReqVO createReqVO) {
        return success(platformScoreService.updateStatus(createReqVO));
    }
    @PostMapping("/evaluate-ai")
    @Operation(summary = "更新作品状态")
    @PermitAll
    public CommonResult<Boolean> evaluateAi(@RequestBody PlatformScoreSaveReqVO createReqVO) {
        evaluateAiAsync(createReqVO); // 不等待打分结果
        return success(true);
    }
    @Async
    public void evaluateAiAsync(PlatformScoreSaveReqVO vo) {
        platformScoreService.updateEvaluateAi(vo); // 耗时操作
    }
}