package com.srwasu.module.b2b.controller.admin.groupcategory;

import cn.hutool.core.lang.tree.Tree;
import org.springframework.web.bind.annotation.*;

import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import java.util.*;
import java.io.IOException;

import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import static com.srwasu.framework.common.pojo.CommonResult.success;

import com.srwasu.framework.excel.core.util.ExcelUtils;

import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import static com.srwasu.framework.operatelog.core.enums.OperateTypeEnum.*;

import com.srwasu.module.b2b.controller.admin.groupcategory.vo.*;
import com.srwasu.module.b2b.dal.dataobject.groupcategory.GroupCategoryDO;
import com.srwasu.module.b2b.service.groupcategory.GroupCategoryService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - b2b-分组类别")
@RestController
@RequestMapping("/b2b/group-category")
@Validated
public class GroupCategoryController {

    @Resource
    private GroupCategoryService groupCategoryService;

    @PostMapping("/create")
    @Operation(summary = "创建b2b-分组类别")
    @PermitAll
    public CommonResult<Long> createGroupCategory(@Valid @RequestBody GroupCategorySaveReqVO createReqVO) {
        return success(groupCategoryService.createGroupCategory(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新b2b-分组类别")
    @PermitAll
    public CommonResult<Boolean> updateGroupCategory(@Valid @RequestBody GroupCategorySaveReqVO updateReqVO) {
        groupCategoryService.updateGroupCategory(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除b2b-分组类别")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteGroupCategory(@RequestParam("id") Long id) {
        groupCategoryService.deleteGroupCategory(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得b2b-分组类别")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<GroupCategoryRespVO> getGroupCategory(@RequestParam("id") Long id) {
        GroupCategoryDO groupCategory = groupCategoryService.getGroupCategory(id);
        return success(BeanUtils.toBean(groupCategory, GroupCategoryRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得b2b-分组类别分页")
    @PermitAll
    public CommonResult<List<GroupCategoryDO>> getGroupCategoryPage(@Valid GroupCategoryPageReqVO pageReqVO) {
        return success( groupCategoryService.getGroupCategoryPage(pageReqVO));
    }


    @PutMapping("/batchUpdate")
    @Operation(summary = "分组类别排序保存")
    @PermitAll
    public CommonResult<Boolean> batchUpdateGroup(@RequestBody List<GroupCategorySaveReqVO> pageReqVO) {

         return success(groupCategoryService.batchUpdateGroup(pageReqVO));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出b2b-分组类别 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportGroupCategoryExcel(@Valid GroupCategoryPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<GroupCategoryDO> list =  null;
        // 导出 Excel
        ExcelUtils.write(response, "b2b-分组类别.xls", "数据", GroupCategoryRespVO.class,
                        BeanUtils.toBean(list, GroupCategoryRespVO.class));
    }

}