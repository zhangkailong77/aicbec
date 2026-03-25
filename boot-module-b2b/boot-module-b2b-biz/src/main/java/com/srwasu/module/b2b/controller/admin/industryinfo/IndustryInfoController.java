package com.srwasu.module.b2b.controller.admin.industryinfo;

import cn.hutool.core.lang.tree.Tree;
import cn.hutool.core.lang.tree.TreeNodeConfig;
import cn.hutool.core.lang.tree.TreeUtil;
import cn.hutool.json.JSON;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.srwasu.framework.security.core.LoginUser;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import java.io.File;
import java.nio.charset.Charset;
import java.util.*;
import java.io.IOException;
import java.util.stream.Collectors;

import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import static com.srwasu.framework.common.pojo.CommonResult.success;

import com.srwasu.framework.excel.core.util.ExcelUtils;

import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import static com.srwasu.framework.operatelog.core.enums.OperateTypeEnum.*;

import com.srwasu.module.b2b.controller.admin.industryinfo.vo.*;
import com.srwasu.module.b2b.dal.dataobject.industryinfo.IndustryInfoDO;
import com.srwasu.module.b2b.service.industryinfo.IndustryInfoService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - b2b-类目数据")
@RestController
@RequestMapping("/b2b/industry-info")
@Validated
public class IndustryInfoController {
    @Resource
    private RedisTemplate redisTemplate;
    @Resource
    private IndustryInfoService industryInfoService;

    @PostMapping("/create")
    @Operation(summary = "创建b2b-类目数据")
    @PermitAll
    public CommonResult<Integer> createIndustryInfo(@Valid @RequestBody IndustryInfoSaveReqVO createReqVO) {
        return success(industryInfoService.createIndustryInfo(createReqVO));
    }



    @PutMapping("/update")
    @Operation(summary = "更新b2b-类目数据")
    @PermitAll
    public CommonResult<Boolean> updateIndustryInfo(@Valid @RequestBody IndustryInfoSaveReqVO updateReqVO) {
        industryInfoService.updateIndustryInfo(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除b2b-类目数据")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteIndustryInfo(@RequestParam("id") Integer id) {
        industryInfoService.deleteIndustryInfo(id);
        return success(true);
    }

    @GetMapping("/getRecommendCategory")
    @Operation(summary = "获得b2b-经常使用的类目")

    @PermitAll
    public CommonResult<List<IndustryInfoDO>> getRecommendCategory(@RequestParam(name = "creator",required = false) String creator) {
        List<IndustryInfoDO> industryInfo = industryInfoService.getRecommendCategory(creator);

        return success(industryInfo);
    }

    @GetMapping("/get")
    @Operation(summary = "获得b2b-类目数据")
    @Parameter(name = "keywords", description = "关键字", required = false, example = "1024")
    @Parameter(name = "level", description = "级别", required = false, example = "2")
    @Parameter(name = "id", description = "id", required = false, example = "2")
    @PermitAll
    public CommonResult<List<IndustryInfoDO>> getIndustryInfo(@RequestParam(name = "keywords",required = false) String keywords,@RequestParam(name = "level",required = false) Integer level,@RequestParam(name = "id",required = false) Integer id) {
        List<IndustryInfoDO> industryInfo = industryInfoService.getIndustryInfo(keywords,level,id);


        return success(industryInfo);
    }

    @GetMapping("/page")
    @Operation(summary = "获得b2b-类目数据分页")
    @PermitAll
    public CommonResult<PageResult<IndustryInfoRespVO>> getIndustryInfoPage(@Valid IndustryInfoPageReqVO pageReqVO) {
        PageResult<IndustryInfoDO> pageResult = industryInfoService.getIndustryInfoPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, IndustryInfoRespVO.class));
    }

    @GetMapping("/getIndustry")
    @Operation(summary = "获得b2b-类目数据")
    @PermitAll
    public CommonResult<List<IndustryInfoDO>> getIndustry(@RequestParam(name = "id") String id) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
       List<IndustryInfoDO> pageResult = industryInfoService.getIndustry(id,loginUser.getId());
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出b2b-类目数据 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportIndustryInfoExcel(@Valid IndustryInfoPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<IndustryInfoDO> list = industryInfoService.getIndustryInfoPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "b2b-类目数据.xls", "数据", IndustryInfoRespVO.class,
                        BeanUtils.toBean(list, IndustryInfoRespVO.class));
    }

}