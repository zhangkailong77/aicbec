package com.srwasu.module.race.service.banners;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import com.srwasu.module.race.controller.admin.banners.vo.*;
import com.srwasu.module.race.dal.dataobject.banners.BannersDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.race.dal.mysql.banners.BannersMapper;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.race.enums.ErrorCodeConstants.*;

/**
 * banner表	 Service 实现类
 *
 * @author 评委2
 */
@Service
@Validated
public class BannersServiceImpl implements BannersService {

    @Resource
    private BannersMapper bannersMapper;

    @Override
    public Integer createBanners(BannersSaveReqVO createReqVO) {
        // 插入
        BannersDO banners = BeanUtils.toBean(createReqVO, BannersDO.class);
        bannersMapper.insert(banners);
        // 返回
        return banners.getId();
    }

    @Override
    public void updateBanners(BannersSaveReqVO updateReqVO) {
        // 校验存在
        validateBannersExists(updateReqVO.getId());
        // 更新
        BannersDO updateObj = BeanUtils.toBean(updateReqVO, BannersDO.class);
        bannersMapper.updateById(updateObj);
    }

    @Override
    public void deleteBanners(Integer id) {
        // 校验存在
        validateBannersExists(id);
        // 删除
        bannersMapper.deleteById(id);
    }

    private void validateBannersExists(Integer id) {
        if (bannersMapper.selectById(id) == null) {
            throw exception(BANNERS_NOT_EXISTS);
        }
    }

    @Override
    public BannersDO getBanners(Integer id) {
        return bannersMapper.selectById(id);
    }

    @Override
    public PageResult<BannersDO> getBannersPage(BannersPageReqVO pageReqVO) {
        return bannersMapper.selectPage(pageReqVO);
    }

}