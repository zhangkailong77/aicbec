package com.srwasu.module.race.controller.admin.banners;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.race.controller.admin.banners.vo.BannersPageReqVO;
import com.srwasu.module.race.controller.admin.banners.vo.BannersRespVO;
import com.srwasu.module.race.controller.admin.banners.vo.BannersSaveReqVO;
import com.srwasu.module.race.dal.dataobject.banners.BannersDO;
import com.srwasu.module.race.service.banners.BannersService;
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

@Tag(name = " 竞赛管理后台 - banner表	")
@RestController
@RequestMapping("/race/banners")
@Validated
public class BannersController {

    @Resource
    private BannersService bannersService;

    @PostMapping("/create")
    @Operation(summary = "创建banner表	")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<Integer> createBanners(@Valid @RequestBody BannersSaveReqVO createReqVO) {
        return success(bannersService.createBanners(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新banner表	")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<Boolean> updateBanners(@Valid @RequestBody BannersSaveReqVO updateReqVO) {
        bannersService.updateBanners(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除banner表	")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<Boolean> deleteBanners(@RequestParam("id") Integer id) {
        bannersService.deleteBanners(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得banner表	")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<BannersRespVO> getBanners(@RequestParam("id") Integer id) {
        BannersDO banners = bannersService.getBanners(id);
        return success(BeanUtils.toBean(banners, BannersRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得banner表	分页")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    public CommonResult<PageResult<BannersRespVO>> getBannersPage(@Valid BannersPageReqVO pageReqVO) {
        PageResult<BannersDO> pageResult = bannersService.getBannersPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, BannersRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出banner表	 Excel")
//    @PreAuthorize("@ss.hasPermission('race:banners:create')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportBannersExcel(@Valid BannersPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<BannersDO> list = bannersService.getBannersPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "banner表	.xls", "数据", BannersRespVO.class,
                        BeanUtils.toBean(list, BannersRespVO.class));
    }

}