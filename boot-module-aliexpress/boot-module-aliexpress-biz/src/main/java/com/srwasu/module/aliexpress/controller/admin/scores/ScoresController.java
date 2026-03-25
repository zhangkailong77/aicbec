package com.srwasu.module.aliexpress.controller.admin.scores;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.aliexpress.controller.admin.scores.vo.ScoresPageReqVO;
import com.srwasu.module.aliexpress.controller.admin.scores.vo.ScoresRespVO;
import com.srwasu.module.aliexpress.controller.admin.scores.vo.ScoresSaveReqVO;
import com.srwasu.module.aliexpress.dal.dataobject.scores.ScoresDO;
import com.srwasu.module.aliexpress.service.scores.ScoresService;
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

@Tag(name = "管理后台 - 速卖通发货退货计分")
@RestController
@RequestMapping("/aliexpress/scores")
@Validated
public class ScoresController {

    @Resource
    private ScoresService scoresService;

    @PostMapping("/create")
    @Operation(summary = "创建速卖通发货退货计分")
//    @PreAuthorize("@ss.hasPermission('aliexpress:scores:create')")
    @PermitAll
    public CommonResult<Integer> createScores(@Valid @RequestBody ScoresSaveReqVO createReqVO) {
        return success(scoresService.createScores(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新速卖通发货退货计分")
//    @PreAuthorize("@ss.hasPermission('aliexpress:scores:update')")
    @PermitAll
    public CommonResult<Boolean> updateScores(@Valid @RequestBody ScoresSaveReqVO updateReqVO) {
        scoresService.updateScores(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除速卖通发货退货计分")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('aliexpress:scores:delete')")
    @PermitAll
    public CommonResult<Boolean> deleteScores(@RequestParam("id") Integer id) {
        scoresService.deleteScores(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得速卖通发货退货计分")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('aliexpress:scores:query')")
    @PermitAll
    public CommonResult<ScoresRespVO> getScores(@RequestParam("id") Integer id) {
        ScoresDO scores = scoresService.getScores(id);
        return success(BeanUtils.toBean(scores, ScoresRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得速卖通发货退货计分分页")
//    @PreAuthorize("@ss.hasPermission('aliexpress:scores:query')")
    @PermitAll
    public CommonResult<PageResult<ScoresRespVO>> getScoresPage(@Valid ScoresPageReqVO pageReqVO) {
        PageResult<ScoresDO> pageResult = scoresService.getScoresPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ScoresRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出速卖通发货退货计分 Excel")
//    @PreAuthorize("@ss.hasPermission('aliexpress:scores:export')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportScoresExcel(@Valid ScoresPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ScoresDO> list = scoresService.getScoresPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "速卖通发货退货计分.xls", "数据", ScoresRespVO.class,
                        BeanUtils.toBean(list, ScoresRespVO.class));
    }

}