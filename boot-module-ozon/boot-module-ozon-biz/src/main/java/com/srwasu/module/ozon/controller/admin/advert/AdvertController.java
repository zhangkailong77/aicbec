package com.srwasu.module.ozon.controller.admin.advert;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.excel.core.util.ExcelUtils;
import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import com.srwasu.framework.operatelog.core.enums.OperateTypeEnum;
import com.srwasu.module.ozon.dal.dataobject.advert.AdvertDO;
import com.srwasu.module.ozon.service.advert.IAdvertService;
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
import java.util.Date;
import java.util.List;

import static com.srwasu.framework.common.pojo.CommonResult.success;

/**
 * <p>
 * ozon广告表 前端控制器
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@RestController
@RequestMapping("/ozon/advert")
@Tag(name = "ozon - 广告接口")
@Validated
public class AdvertController {

    @Resource
    private IAdvertService advertService;

    /**
     * 获取广告活动列表，支持分页和筛选
     *
     * @param pageParam 分页参数
     * @param search    搜索条件，广告名称或ID
     * @param status    广告状态
     * @param paymentMethod 付款方式
     * @param startDate 起始日期
     * @param endDate   结束日期
     * @return 返回广告活动列表
     */
    @Operation(summary = "获取广告活动列表")
    @GetMapping("/list")
    public CommonResult<PageResult<AdvertDO>> getAdvertList(
            @Valid PageParam pageParam,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) List<Integer> status, // 修改为 List<Integer>
            @RequestParam(required = false) String paymentMethod,
            @RequestParam(required = false) Date startDate,
            @RequestParam(required = false) Date endDate) {

        // 调用服务层处理查询
        PageResult<AdvertDO> pageResult = advertService.getAdvertList(pageParam, search, status, paymentMethod, startDate, endDate);

        return success(pageResult);
    }

    /**
     * 创建广告活动
     *
     * @param advertDO 广告活动信息
     * @return 返回创建的广告活动
     */
    @Operation(summary = "创建广告活动")
    @PostMapping("/create")
    public CommonResult<AdvertDO> createAdvert(@Valid @RequestBody AdvertDO advertDO) {
        // 调用服务层处理创建
        AdvertDO createdAdvert = advertService.createAdvert(advertDO);
        return success(createdAdvert);
    }

    /**
     * 更新广告活动
     *
     * @param id 广告活动ID
     * @param advertDO 广告活动信息
     * @return 返回更新后的广告活动
     */
    @Operation(summary = "更新广告活动")
    @PutMapping("/{id}")
    public CommonResult<AdvertDO> updateAdvert(
            @PathVariable("id") Integer id,
            @Valid @RequestBody AdvertDO advertDO) {
        // 调用服务层处理更新
        AdvertDO updatedAdvert = advertService.updateAdvert(id, advertDO);
        return success(updatedAdvert);
    }

    /**
     * 分页查询广告活动列表
     *
     * @param pageParam 分页参数
     * @param search    搜索条件，广告名称或ID
     * @param status    广告状态
     * @param paymentMethod 付款方式
     * @param startDate 起始日期
     * @param endDate   结束日期
     * @return 返回广告活动列表
     */
    @Operation(summary = "分页查询广告活动列表")
    @GetMapping("/page")
    public CommonResult<PageResult<AdvertDO>> getAdvertPage(
            @Valid PageParam pageParam,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) List<Integer> status,
            @RequestParam(required = false) String paymentMethod,
            @RequestParam(required = false) Date startDate,
            @RequestParam(required = false) Date endDate) {

        // 调用服务层处理查询
        PageResult<AdvertDO> pageResult = advertService.getAdvertPage(pageParam, search, status, paymentMethod, startDate, endDate);

        return success(pageResult);
    }

    /**
     * 假删除广告活动
     *
     * @param id 广告活动ID
     * @return 返回操作结果
     */
    @Operation(summary = "假删除广告活动")
    @DeleteMapping("/delete/{id}")
    public CommonResult<Void> deleteAdvert(
            @PathVariable("id") Integer id) {
        advertService.deleteAdvert(id);
        return success(null);
    }


    /**
     * 归档广告活动
     *
     * @param id 广告活动ID
     * @return 返回操作结果
     */
    @Operation(summary = "归档广告活动")
    @PutMapping("/archive/{id}")
    public CommonResult<Void> archiveAdvert(
            @PathVariable("id") Integer id) {
        // 调用服务层处理归档
        advertService.archiveAdvert(id);

        return success(null);
    }

}
