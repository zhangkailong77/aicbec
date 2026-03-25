package com.srwasu.module.amazon.controller.admin.advertises;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.amazon.controller.admin.advertises.vo.AdvertisesPageReqVO;
import com.srwasu.module.amazon.controller.admin.advertises.vo.AdvertisesRespVO;
import com.srwasu.module.amazon.controller.admin.advertises.vo.AdvertisesSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.advertises.AdvertisesDO;
import com.srwasu.module.amazon.service.advertises.AdvertisesService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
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

@Tag(name = "亚马逊管理后台 - 广告")
@RestController
@RequestMapping("/amazon/advertises")
@Validated
public class AdvertisesController {

    @Resource
    private AdvertisesService advertisesService;

    @PostMapping("/create")
    @Operation(summary = "创建广告")
//    @PreAuthorize("@ss.hasPermission('amazon:advertises:create')")
    @PermitAll
    public CommonResult<AdvertisesRespVO> createAdvertises(@Valid @RequestBody AdvertisesSaveReqVO createReqVO) {
        return success(advertisesService.createAdvertises(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新广告")
//    @PreAuthorize("@ss.hasPermission('amazon:advertises:create')")
    @PermitAll
    public CommonResult<Boolean> updateAdvertises(@Valid @RequestBody AdvertisesSaveReqVO updateReqVO) {
        advertisesService.updateAdvertises(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除广告")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('amazon:advertises:create')")
    @PermitAll
    public CommonResult<Boolean> deleteAdvertises(@RequestParam("id") Integer id) {
        advertisesService.deleteAdvertises(id);
        return success(true);
    }
    @DeleteMapping("/deleteIds")
    @Operation(summary = "批量删除广告")
    @Parameter(name = "ids", description = "编号数组", required = true)
//    @PreAuthorize("@ss.hasPermission('amazon:advertises:create')")
    @PermitAll
    public CommonResult<Boolean> deleteIds(@RequestParam("ids") Integer[] ids) {
        advertisesService.deleteAdvertisesIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "根据id获得广告详情")
    @Parameter(name = "id", description = "广告id", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('amazon:advertises:create')")
    @PermitAll
    public CommonResult<AdvertisesRespVO> getAdvertises(@RequestParam("id") Integer id) {
        AdvertisesRespVO advertises = advertisesService.getAdvertises(id);
        return success(advertises);
    }

    @GetMapping("/page")
    @Operation(summary = "获得广告分页")
//    @PreAuthorize("@ss.hasPermission('amazon:advertises:create')")
    @PermitAll
    public CommonResult<PageResult<AdvertisesRespVO>> getAdvertisesPage(@Valid AdvertisesPageReqVO pageReqVO) {
        PageResult<AdvertisesDO> pageResult = advertisesService.getAdvertisesPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AdvertisesRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出广告 Excel")
//    @PreAuthorize("@ss.hasPermission('amazon:advertises:create')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportAdvertisesExcel(@Valid AdvertisesPageReqVO pageReqVO,
                                      HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<AdvertisesDO> list = advertisesService.getAdvertisesPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "广告.xls", "数据", AdvertisesRespVO.class,
                BeanUtils.toBean(list, AdvertisesRespVO.class));
    }
}
