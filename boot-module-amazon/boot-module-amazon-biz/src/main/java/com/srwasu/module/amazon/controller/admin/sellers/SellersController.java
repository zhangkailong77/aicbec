package com.srwasu.module.amazon.controller.admin.sellers;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.amazon.controller.admin.sellers.vo.SellersPageReqVO;
import com.srwasu.module.amazon.controller.admin.sellers.vo.SellersRespVO;
import com.srwasu.module.amazon.controller.admin.sellers.vo.SellersSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.sellers.SellersDO;
import com.srwasu.module.amazon.service.sellers.SellersService;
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

@Tag(name = "亚马逊管理后台 - 卖家信息")
@RestController
@RequestMapping("/amazon/sellers")
@Validated
public class SellersController {

    @Resource
    private SellersService sellersService;

    @PostMapping("/create")
    @Operation(summary = "创建卖家信息")
//    @PreAuthorize("@ss.hasPermission('amazon:sellers:create')")
    @PermitAll
    public CommonResult<Object> createSellers(@Valid @RequestBody SellersSaveReqVO createReqVO) {
        return success(sellersService.createSellers(createReqVO));
    }

//    @PostMapping("/updateVacation")
//    @Operation(summary = "修改假期状态--在售/未在售")
//    @PreAuthorize("@ss.hasPermission('amazon:sellers:create')")
//    public CommonResult<Integer> updateVacation(@Valid @RequestBody SellersSaveReqVO createReqVO) {
//        return success(sellersService.createSellers(createReqVO));
//    }

    @PutMapping("/update")
    @Operation(summary = "更新卖家信息")
//    @PreAuthorize("@ss.hasPermission('amazon:sellers:update')")
    @PermitAll
    public CommonResult<Boolean> updateSellers(@Valid @RequestBody SellersSaveReqVO updateReqVO) {
        sellersService.updateSellers(updateReqVO);
        return success(true);
    }


    @GetMapping("/getSellerInfo")
    @Operation(summary = "获取亚马逊卖家信息")
        @Parameter(name = "uid", description = "当前登录用户id", required = true, example = "1024")
    @PermitAll
    public CommonResult<SellersRespVO> getSellerInfo(@RequestParam("uid") Integer uid) {
        SellersRespVO sellerInfo = sellersService.getSellerInfo(uid);
        return success(sellerInfo);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除卖家信息")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('amazon:sellers:delete')")
    @PermitAll
    public CommonResult<Boolean> deleteSellers(@RequestParam("id") Integer id) {
        sellersService.deleteSellers(id);
        return success(true);
    }

//    @GetMapping("/get")
//    @Operation(summary = "获得卖家信息")
//    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('amazon:sellers:query')")
//    public CommonResult<SellersRespVO> getSellers(@RequestParam("id") Integer id) {
//        SellersDO sellers = sellersService.getSellers(id);
//        return success(BeanUtils.toBean(sellers, SellersRespVO.class));
//    }

    @GetMapping("/page")
    @Operation(summary = "获得卖家信息分页")
//    @PreAuthorize("@ss.hasPermission('amazon:sellers:query')")
    @PermitAll
    public CommonResult<PageResult<SellersRespVO>> getSellersPage(@Valid SellersPageReqVO pageReqVO) {
        PageResult<SellersDO> pageResult = sellersService.getSellersPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SellersRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出卖家信息 Excel")
    @PreAuthorize("@ss.hasPermission('amazon:sellers:export')")
    @OperateLog(type = EXPORT)
    public void exportSellersExcel(@Valid SellersPageReqVO pageReqVO,
                                   HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SellersDO> list = sellersService.getSellersPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "卖家信息.xls", "数据", SellersRespVO.class,
                BeanUtils.toBean(list, SellersRespVO.class));
    }

}
