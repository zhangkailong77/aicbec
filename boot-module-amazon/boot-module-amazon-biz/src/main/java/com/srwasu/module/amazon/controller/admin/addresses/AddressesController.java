package com.srwasu.module.amazon.controller.admin.addresses;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.amazon.controller.admin.addresses.vo.AddressesPageReqVO;
import com.srwasu.module.amazon.controller.admin.addresses.vo.AddressesRespVO;
import com.srwasu.module.amazon.controller.admin.addresses.vo.AddressesSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.addresses.AddressesDO;
import com.srwasu.module.amazon.service.addresses.AddressesService;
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

@Tag(name = "亚马逊管理后台 - 地址")
@RestController
@RequestMapping("/amazon/addresses")
@Validated
public class AddressesController {

    @Resource
    private AddressesService addressesService;

    @PostMapping("/create")
    @Operation(summary = "创建地址")
//    @PreAuthorize("@ss.hasPermission('amazon:addresses:create')")
    @PermitAll
    public CommonResult<Integer> createAddresses(@Valid @RequestBody AddressesSaveReqVO createReqVO) {
        return success(addressesService.createAddresses(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新地址")
//    @PreAuthorize("@ss.hasPermission('amazon:addresses:update')")
    @PermitAll
    public CommonResult<Boolean> updateAddresses(@Valid @RequestBody AddressesSaveReqVO updateReqVO) {
        addressesService.updateAddresses(updateReqVO);
        return success(true);
    }
    @PutMapping("/returnUpdate")
    @Operation(summary = "更新退货地址type=3")
//    @PreAuthorize("@ss.hasPermission('amazon:addresses:update')")
    @PermitAll
    public CommonResult<Boolean> returnUpdate(@RequestParam("id") Integer id) {
        addressesService.updateAddresses(id,3);
        return success(true);
    }
    @PutMapping("/sendUpdate")
    @Operation(summary = "更新退货地址type=4")
//    @PreAuthorize("@ss.hasPermission('amazon:addresses:update')")
    @PermitAll
    public CommonResult<Boolean> sendUpdate(@RequestParam("id") Integer id) {
        addressesService.updateAddresses(id,4);
        return success(true);
    }
    @PutMapping("/registUpdate")
    @Operation(summary = "更新注册公司地址type=2")
//    @PreAuthorize("@ss.hasPermission('amazon:addresses:update')")
    @PermitAll
    public CommonResult<Boolean> registUpdate(@RequestParam("id") Integer id) {
        addressesService.updateAddresses(id,2);
        return success(true);
    }
    @PutMapping("/companyUpdate")
    @Operation(summary = "更新办公地址type=0")
//    @PreAuthorize("@ss.hasPermission('amazon:addresses:update')")
    @PermitAll
    public CommonResult<Boolean> companyUpdate(@RequestParam("id") Integer id) {
        addressesService.updateAddresses(id,5);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除地址")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('amazon:addresses:delete')")
    @PermitAll
    public CommonResult<Boolean> deleteAddresses(@RequestParam("id") Integer id) {
        addressesService.deleteAddresses(id);
        return success(true);
    }

    @GetMapping("/getAddress")
    @Operation(summary = "根据卖家id和类型获得地址")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @Parameter(name = "type", description = "0亚马逊/办公地址，1亚马逊账单地址，2正式注册公司地址，3退货地址，4发货地址", required = true, example = "0")
//    @PreAuthorize("@ss.hasPermission('amazon:addresses:query')")
    @PermitAll
    public CommonResult<AddressesRespVO> getAddress(@RequestParam("id") Integer id, @RequestParam("type") Integer type) {
        AddressesDO addresses = addressesService.getAddresses(id, type);
        return success(BeanUtils.toBean(addresses, AddressesRespVO.class));
    }
    @GetMapping("/get")
    @Operation(summary = "根据id获取地址")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('amazon:addresses:query')")
    @PermitAll
    public CommonResult<AddressesRespVO> get(@RequestParam("id") Integer id) {
        AddressesDO addresses = addressesService.getOne(id);
        return success(BeanUtils.toBean(addresses, AddressesRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得地址分页")
//    @PreAuthorize("@ss.hasPermission('amazon:addresses:query')")
    @PermitAll
    public CommonResult<PageResult<AddressesRespVO>> getAddressesPage(@Valid AddressesPageReqVO pageReqVO) {
        PageResult<AddressesDO> pageResult = addressesService.getAddressesPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AddressesRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出地址 Excel")
//    @PreAuthorize("@ss.hasPermission('amazon:addresses:export')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportAddressesExcel(@Valid AddressesPageReqVO pageReqVO,
                                     HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<AddressesDO> list = addressesService.getAddressesPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "地址.xls", "数据", AddressesRespVO.class,
                BeanUtils.toBean(list, AddressesRespVO.class));
    }

}
