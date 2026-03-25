package com.srwasu.module.race.controller.admin.country;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.module.race.controller.admin.country.vo.RaceCountryRespVO;
import com.srwasu.module.race.dal.dataobject.country.RaceCountryDO;
import com.srwasu.module.race.service.country.RaceCountryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import java.util.List;

import static com.srwasu.framework.common.pojo.CommonResult.success;

/**
 * @author yxs
 * @description 队伍国家控制类
 * @create 2025/7/7 13:50
 */
@Tag(name = " 竞赛管理后台 - 队伍国家")
@RestController
@RequestMapping("/race/country")
@Validated
public class RaceCountryController {
    @Resource
    private RaceCountryService countryService;

    @GetMapping("/list")
    @Operation(summary = "获取所有国家信息")
    @PermitAll
    public CommonResult<List<RaceCountryRespVO>> getCountryList() {
        List<RaceCountryDO> countryList = countryService.getCountryList();
        List<RaceCountryRespVO> countryRespVOList = BeanUtils.toBean(countryList, RaceCountryRespVO.class);
        return success(countryRespVOList);
    }
}
