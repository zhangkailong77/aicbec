package com.srwasu.module.race.controller.admin.counts;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.race.controller.admin.counts.vo.CountsPageReqVO;
import com.srwasu.module.race.controller.admin.counts.vo.CountsRespVO;
import com.srwasu.module.race.controller.admin.counts.vo.CountsSaveReqVO;
import com.srwasu.module.race.dal.dataobject.counts.CountsDO;
import com.srwasu.module.race.service.counts.CountsService;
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

@Tag(name = "管理后台 - 参赛选手练习时间")
@RestController
@RequestMapping("/race/counts")
@Validated
public class CountsController {

    @Resource
    private CountsService countsService;

    @PostMapping("/create")
    @Operation(summary = "创建参赛选手练习时间")
//    @PreAuthorize("@ss.hasPermission('race:counts:query')")
    @PermitAll
    public CommonResult<Integer> createCounts(@Valid @RequestBody CountsSaveReqVO createReqVO) {
        return success(countsService.createCounts(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新参赛选手练习时间")
//    @PreAuthorize("@ss.hasPermission('race:counts:query')")
    @PermitAll
    public CommonResult<Boolean> updateCounts(@Valid @RequestBody CountsSaveReqVO updateReqVO) {
        countsService.updateCounts(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除参赛选手练习时间")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('race:counts:query')")
    @PermitAll
    public CommonResult<Boolean> deleteCounts(@RequestParam("id") Integer id) {
        countsService.deleteCounts(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得参赛选手练习时间")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('race:counts:query')")
    @PermitAll
    public CommonResult<CountsRespVO> getCounts(@RequestParam("id") Integer id) {
        CountsDO counts = countsService.getCounts(id);
        return success(BeanUtils.toBean(counts, CountsRespVO.class));
    }

    @GetMapping("/get1")
    @Operation(summary = "获得每月练习选手数量")
//    @PreAuthorize("@ss.hasPermission('race:counts:query')")
    @PermitAll
    public CommonResult<List<Map<String, Long>>> get1() {
        List<Map<String, Long>> counts = countsService.get1();
        return success(counts);
    }
    @GetMapping("/get2")
    @Operation(summary = "获得每日练习选手数量")
//    @PreAuthorize("@ss.hasPermission('race:counts:query')")
    @PermitAll
    public CommonResult<List<Map<String, Long>>> get2() {
        List<Map<String, Long>> counts = countsService.get2();
        return success(counts);
    }

    @GetMapping("/page")
    @Operation(summary = "获得参赛选手练习时间分页")
//    @PreAuthorize("@ss.hasPermission('race:counts:query')")
    @PermitAll
    public CommonResult<PageResult<CountsRespVO>> getCountsPage(@Valid CountsPageReqVO pageReqVO) {
        System.out.println("pageReqVO:"+pageReqVO);
        PageResult<CountsDO> pageResult = countsService.getCountsPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CountsRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出参赛选手练习时间 Excel")
//    @PreAuthorize("@ss.hasPermission('race:counts:query')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportCountsExcel(@Valid CountsPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CountsDO> list = countsService.getCountsPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "参赛选手练习时间.xls", "数据", CountsRespVO.class,
                        BeanUtils.toBean(list, CountsRespVO.class));
    }

}