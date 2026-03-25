package com.srwasu.module.tiktok.controller.admin.sellerapplication;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.tiktok.controller.admin.sellerapplication.vo.SellerApplicationPageReqVO;
import com.srwasu.module.tiktok.controller.admin.sellerapplication.vo.SellerApplicationRespVO;
import com.srwasu.module.tiktok.controller.admin.sellerapplication.vo.SellerApplicationSaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.sellerapplication.SellerApplicationDO;
import com.srwasu.module.tiktok.service.sellerapplication.SellerApplicationService;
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

@Tag(name = "管理后台 - tiktok卖家资质")
@RestController
@RequestMapping("/tiktok/seller-application")
@Validated
public class SellerApplicationController {

    @Resource
    private SellerApplicationService sellerApplicationService;

    @PostMapping("/create")
    @Operation(summary = "创建tiktok卖家资质")
    //@PreAuthorize("@ss.hasPermission('tiktok:seller-application:create')")
    @PermitAll
    public CommonResult<Integer> createSellerApplication(@Valid @RequestBody SellerApplicationSaveReqVO createReqVO) {
        return success(sellerApplicationService.createSellerApplication(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新tiktok卖家资质")
    //@PreAuthorize("@ss.hasPermission('tiktok:seller-application:update')")
    @PermitAll
    public CommonResult<Boolean> updateSellerApplication(@Valid @RequestBody SellerApplicationSaveReqVO updateReqVO) {
        sellerApplicationService.updateSellerApplication(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除tiktok卖家资质")
    @Parameter(name = "id", description = "编号", required = true)
    //@PreAuthorize("@ss.hasPermission('tiktok:seller-application:delete')")
    @PermitAll
    public CommonResult<Boolean> deleteSellerApplication(@RequestParam("id") Integer id) {
        sellerApplicationService.deleteSellerApplication(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得tiktok卖家资质")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    //@PreAuthorize("@ss.hasPermission('tiktok:seller-application:query')")
    @PermitAll
    public CommonResult<SellerApplicationRespVO> getSellerApplication(@RequestParam("id") Integer id) {
        SellerApplicationDO sellerApplication = sellerApplicationService.getSellerApplication(id);
        return success(BeanUtils.toBean(sellerApplication, SellerApplicationRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得tiktok卖家资质分页")
    //@PreAuthorize("@ss.hasPermission('tiktok:seller-application:query')")
    @PermitAll
    public CommonResult<PageResult<SellerApplicationRespVO>> getSellerApplicationPage(@Valid SellerApplicationPageReqVO pageReqVO) {
        PageResult<SellerApplicationDO> pageResult = sellerApplicationService.getSellerApplicationPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SellerApplicationRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出tiktok卖家资质 Excel")
    //@PreAuthorize("@ss.hasPermission('tiktok:seller-application:export')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportSellerApplicationExcel(@Valid SellerApplicationPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SellerApplicationDO> list = sellerApplicationService.getSellerApplicationPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "tiktok卖家资质.xls", "数据", SellerApplicationRespVO.class,
                        BeanUtils.toBean(list, SellerApplicationRespVO.class));
    }

}