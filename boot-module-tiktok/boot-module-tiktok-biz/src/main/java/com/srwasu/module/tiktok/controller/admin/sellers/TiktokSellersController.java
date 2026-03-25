package com.srwasu.module.tiktok.controller.admin.sellers;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.tiktok.controller.admin.sellers.vo.SellersLoginReqVO;
import com.srwasu.module.tiktok.controller.admin.sellers.vo.SellersPageReqVO;
import com.srwasu.module.tiktok.controller.admin.sellers.vo.SellersRespVO;
import com.srwasu.module.tiktok.controller.admin.sellers.vo.SellersSaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.sellers.TiktokSellersDO;
import com.srwasu.module.tiktok.service.sellers.TiktokSellersService;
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

@Tag(name = "管理后台 - tiktok卖家信息")
@RestController
@RequestMapping("/tiktok/sellers")
@Validated
public class TiktokSellersController {

    @Resource
    private TiktokSellersService sellersService;

    @PostMapping("/create")
    @Operation(summary = "创建tiktok卖家信息")
    //@PreAuthorize("@ss.hasPermission('tiktok:sellers:create')")
    @PermitAll
    public CommonResult<Integer> createSellers(@Valid @RequestBody SellersSaveReqVO createReqVO) {
        return success(sellersService.createSellers(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新tiktok卖家信息")
    //@PreAuthorize("@ss.hasPermission('tiktok:sellers:update')")
    @PermitAll
    public CommonResult<Boolean> updateSellers(@Valid @RequestBody SellersSaveReqVO updateReqVO) {
        sellersService.updateSellers(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除tiktok卖家信息")
    @Parameter(name = "id", description = "编号", required = true)
    //@PreAuthorize("@ss.hasPermission('tiktok:sellers:delete')")
    @PermitAll
    public CommonResult<Boolean> deleteSellers(@RequestParam("id") Integer id) {
        sellersService.deleteSellers(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得tiktok卖家信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    //@PreAuthorize("@ss.hasPermission('tiktok:sellers:query')")
    @PermitAll
    public CommonResult<SellersRespVO> getSellers(@RequestParam("id") Integer id) {
        TiktokSellersDO sellers = sellersService.getSellers(id);
        return success(BeanUtils.toBean(sellers, SellersRespVO.class));
    }
    @GetMapping("/login")
    @Operation(summary = "登录")
    //@PreAuthorize("@ss.hasPermission('tiktok:sellers:query')")
    @PermitAll
    public CommonResult<SellersRespVO> login(@Valid SellersLoginReqVO loginReqVO) {
        TiktokSellersDO sellers = sellersService.login(loginReqVO);
        return success(BeanUtils.toBean(sellers, SellersRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得tiktok卖家信息分页")
    //@PreAuthorize("@ss.hasPermission('tiktok:sellers:query')")
    @PermitAll
    public CommonResult<PageResult<SellersRespVO>> getSellersPage(@Valid SellersPageReqVO pageReqVO) {
        PageResult<TiktokSellersDO> pageResult = sellersService.getSellersPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SellersRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出tiktok卖家信息 Excel")
    //@PreAuthorize("@ss.hasPermission('tiktok:sellers:export')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportSellersExcel(@Valid SellersPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<TiktokSellersDO> list = sellersService.getSellersPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "tiktok卖家信息.xls", "数据", SellersRespVO.class,
                        BeanUtils.toBean(list, SellersRespVO.class));
    }

}