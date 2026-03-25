package com.srwasu.module.shopee.controller.admin.message;

import com.srwasu.module.shopee.utils.ShopeeUserUtil;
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
import static com.srwasu.framework.operatelog.core.enums.OperateTypeEnum.*;

import com.srwasu.module.shopee.controller.admin.message.vo.*;
import com.srwasu.module.shopee.dal.dataobject.message.MessageDO;
import com.srwasu.module.shopee.service.message.MessageService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - shopee-自动回复内容")
@RestController
@RequestMapping("/shopee/message")
@Validated
public class MessageController {

    @Resource
    private MessageService messageService;

    @Resource
    private ShopeeUserUtil userUtil;

    @PostMapping("/create")
    @Operation(summary = "创建shopee-自动回复内容")
    @PermitAll
    public CommonResult<Long> createMessage(@Valid @RequestBody MessageSaveReqVO createReqVO) {
        createReqVO.setSId(userUtil.getSid());
        return success(messageService.createMessage(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新shopee-自动回复内容")
    @PermitAll
    public CommonResult<Boolean> updateMessage(@Valid @RequestBody MessageSaveReqVO updateReqVO) {
        messageService.updateMessage(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除shopee-自动回复内容")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteMessage(@RequestParam("id") Long id) {
        messageService.deleteMessage(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得shopee-自动回复内容")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<MessageRespVO> getMessage(@RequestParam("id") Long id) {
        MessageDO message = messageService.getMessage(id);
        return success(BeanUtils.toBean(message, MessageRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得shopee-自动回复内容分页")
    @PermitAll
    public CommonResult<PageResult<MessageRespVO>> getMessagePage(@Valid MessagePageReqVO pageReqVO) {
        pageReqVO.setSId(userUtil.getSid());
        PageResult<MessageDO> pageResult = messageService.getMessagePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, MessageRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出shopee-自动回复内容 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportMessageExcel(@Valid MessagePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<MessageDO> list = messageService.getMessagePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "shopee-自动回复内容.xls", "数据", MessageRespVO.class,
                        BeanUtils.toBean(list, MessageRespVO.class));
    }

}