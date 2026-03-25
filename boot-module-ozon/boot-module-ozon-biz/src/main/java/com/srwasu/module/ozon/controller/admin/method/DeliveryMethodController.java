package com.srwasu.module.ozon.controller.admin.method;

import com.srwasu.framework.common.pojo.CommonResult;

import com.srwasu.module.ozon.controller.admin.method.vo.DeliveryMethodSaveReqVO;
import com.srwasu.module.ozon.controller.admin.stock.dto.StockRespDTO;
import com.srwasu.module.ozon.service.method.DeliveryMethodServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

import javax.annotation.security.PermitAll;
import javax.validation.Valid;


import java.util.List;

import static com.srwasu.framework.common.pojo.CommonResult.success;


/**
 * @author 这货不是酷盖
 */
@Tag(name = "管理后台 - Ozon配送方式")
@RestController
@RequestMapping("/ozon/delivery-methods")
@Validated
public class DeliveryMethodController {

    @Resource
    private DeliveryMethodServiceImpl deliveryMethodService;

    @PostMapping
    @Operation(summary = "创建配送方式")
    public CommonResult<Long> createDeliveryMethod(@Valid @RequestBody DeliveryMethodSaveReqVO createReqVO) {
        return success(deliveryMethodService.createDeliveryMethod(createReqVO));
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新指定配送方式")
    @Parameter(name = "id", description = "配送方式ID", required = true)
    public CommonResult<Boolean> updateDeliveryMethod(@PathVariable("id") Long id,
                                                      @Valid @RequestBody DeliveryMethodSaveReqVO updateReqVO) {
        deliveryMethodService.updateDeliveryMethod(id, updateReqVO);
        return success(true);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除指定配送方式")
    @Parameter(name = "id", description = "配送方式ID", required = true)
    public CommonResult<Boolean> deleteDeliveryMethod(
            @PathVariable("id") Long id,
            @RequestParam Long storeId,
            @RequestParam Long matchId) {
        deliveryMethodService.deleteDeliveryMethod(id,storeId, matchId);
        return success(true);
    }

    @PostMapping("/check-unique")
    @Operation(summary = "检查配送方式名称是否唯一")
    public CommonResult<Boolean> checkMethodNameUnique(@RequestBody DeliveryMethodSaveReqVO checkReqVO) {
        boolean isUnique = deliveryMethodService.checkMethodNameUnique(
                checkReqVO.getName(),
                checkReqVO.getId(),
                checkReqVO.getStoreId(),
                checkReqVO.getMatchId()
        );
        return success(isUnique);
    }

    @PutMapping("/{id}/archive")
    @Operation(summary = "归档指定配送方式")
    @Parameter(name = "id", description = "配送方式ID", required = true)
    public CommonResult<Boolean> archiveDeliveryMethod(
            @PathVariable("id") Long id,
            @RequestParam Long storeId,
            @RequestParam Long matchId) {
        deliveryMethodService.archiveDeliveryMethod(id,storeId, matchId);
        return success(true);
    }

    @GetMapping("/warehouse/{warehouseId}")
    @Operation(summary = "根据仓库ID获取指定仓库的配送方式")
    @Parameter(name = "warehouseId", description = "仓库ID", required = true)
    @PermitAll
    public CommonResult<List<DeliveryMethodSaveReqVO>> getWarehouseDeliveryMethod(
            @PathVariable Long warehouseId,
            @RequestParam Long storeId,
            @RequestParam Long matchId){
        return success(deliveryMethodService.getWarehouseDeliveryMethod(warehouseId,storeId, matchId));
    }


}
