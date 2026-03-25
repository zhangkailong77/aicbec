package com.srwasu.module.amazon.controller.admin.returnpolicy;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.module.amazon.controller.admin.returnpolicy.vo.ReturnPolicyPageReqVO;
import com.srwasu.module.amazon.controller.admin.returnpolicy.vo.ReturnPolicyRespVO;
import com.srwasu.module.amazon.controller.admin.returnpolicy.vo.ReturnPolicySaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.returnpolicy.ReturnPolicyDO;
import com.srwasu.module.amazon.service.returnpolicy.ReturnPolicyService;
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

@Tag(name = "亚马逊管理后台 - 退货信息设置")
@RestController
@RequestMapping("/amazon/return-policy")
@Validated
public class ReturnPolicyController {

    @Resource
    private ReturnPolicyService returnPolicyService;

    @PostMapping("/create")
    @Operation(summary = "创建退货信息设置")
//    @PreAuthorize("@ss.hasPermission('amazon:return-policy:create')")
    @PermitAll
    public CommonResult<Integer> createReturnPolicy(@Valid @RequestBody ReturnPolicySaveReqVO createReqVO) {
        return success(returnPolicyService.createReturnPolicy(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新退货信息设置")
//    @PreAuthorize("@ss.hasPermission('amazon:return-policy:update')")
    @PermitAll
    public CommonResult<Boolean> updateReturnPolicy(@Valid @RequestBody ReturnPolicySaveReqVO updateReqVO) {
        returnPolicyService.updateReturnPolicy(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除退货信息设置")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('amazon:return-policy:delete')")
    public CommonResult<Boolean> deleteReturnPolicy(@RequestParam("id") Integer id) {
        returnPolicyService.deleteReturnPolicy(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得退货信息设置")
    @Parameter(name = "id", description = "卖家id", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('amazon:return-policy:query')")
    @PermitAll
    public CommonResult<ReturnPolicyRespVO> getReturnPolicy(@RequestParam("id") Integer id) {
        ReturnPolicyDO returnPolicy = returnPolicyService.getReturnPolicy(id);
        return success(BeanUtils.toBean(returnPolicy, ReturnPolicyRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得退货信息设置分页")
    @PreAuthorize("@ss.hasPermission('amazon:return-policy:query')")
    public CommonResult<PageResult<ReturnPolicyRespVO>> getReturnPolicyPage(@Valid ReturnPolicyPageReqVO pageReqVO) {
        PageResult<ReturnPolicyDO> pageResult = returnPolicyService.getReturnPolicyPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ReturnPolicyRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出退货信息设置 Excel")
    @PreAuthorize("@ss.hasPermission('amazon:return-policy:export')")
    @OperateLog(type = EXPORT)
    public void exportReturnPolicyExcel(@Valid ReturnPolicyPageReqVO pageReqVO,
                                        HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ReturnPolicyDO> list = returnPolicyService.getReturnPolicyPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "退货信息设置.xls", "数据", ReturnPolicyRespVO.class,
                BeanUtils.toBean(list, ReturnPolicyRespVO.class));
    }

}
