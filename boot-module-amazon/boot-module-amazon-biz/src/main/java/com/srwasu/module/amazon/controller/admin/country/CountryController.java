package com.srwasu.module.amazon.controller.admin.country;

import com.srwasu.module.amazon.controller.admin.country.vo.CountryPageReqVO;
import com.srwasu.module.amazon.controller.admin.country.vo.CountryRespVO;
import com.srwasu.module.amazon.controller.admin.country.vo.CountrySaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.country.CountryDO;
import com.srwasu.module.amazon.service.country.CountryService;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import java.util.*;
import java.io.IOException;

import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import static com.srwasu.framework.common.pojo.CommonResult.success;

import com.srwasu.framework.excel.core.util.ExcelUtils;

import com.srwasu.framework.operatelog.core.annotations.OperateLog;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import static com.srwasu.framework.operatelog.core.enums.OperateTypeEnum.*;


@Tag(name = "亚马逊管理后台 - 国家列")
@RestController
@RequestMapping("/amazon/country")
@Validated
public class CountryController {

    @Resource
    private CountryService countryService;

    @PostMapping("/create")
    @Operation(summary = "创建国家列")
//    @PreAuthorize("@ss.hasPermission('amazo:country:create')")
    @PermitAll
    public CommonResult<Integer> createCountry(@Valid @RequestBody CountrySaveReqVO createReqVO) {
        return success(countryService.createCountry(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新国家列")
//    @PreAuthorize("@ss.hasPermission('amazo:country:create')")
    @PermitAll
    public CommonResult<Boolean> updateCountry(@Valid @RequestBody CountrySaveReqVO updateReqVO) {
        countryService.updateCountry(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除国家列")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('amazo:country:create')")
    @PermitAll
    public CommonResult<Boolean> deleteCountry(@RequestParam("id") Integer id) {
        countryService.deleteCountry(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得国家列")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('amazo:country:create')")
    @PermitAll
    public CommonResult<CountryRespVO> getCountry(@RequestParam("id") Integer id) {
        CountryDO country = countryService.getCountry(id);
        return success(BeanUtils.toBean(country, CountryRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得国家列分页")
//    @PreAuthorize("@ss.hasPermission('amazo:country:query')")
    @PermitAll
    public CommonResult<PageResult<CountryRespVO>> getCountryPage(@Valid CountryPageReqVO pageReqVO) {
        PageResult<CountryDO> pageResult = countryService.getCountryPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CountryRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出国家列 Excel")
//    @PreAuthorize("@ss.hasPermission('amazo:country:create')")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportCountryExcel(@Valid CountryPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CountryDO> list = countryService.getCountryPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "国家列.xls", "数据", CountryRespVO.class,
                        BeanUtils.toBean(list, CountryRespVO.class));
    }

}