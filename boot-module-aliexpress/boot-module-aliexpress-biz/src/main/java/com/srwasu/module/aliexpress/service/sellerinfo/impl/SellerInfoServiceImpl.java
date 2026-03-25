package com.srwasu.module.aliexpress.service.sellerinfo.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.aliexpress.enums.DictTypeConstants;
import com.srwasu.module.aliexpress.service.sellerinfo.SellerInfoService;
import com.srwasu.module.system.api.user.AdminUserApi;
import com.srwasu.module.system.api.user.dto.AdminUserRespDTO;
import org.springframework.security.web.context.support.SecurityWebApplicationContextUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

import com.srwasu.module.aliexpress.controller.admin.sellerinfo.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.sellerinfo.SellerInfoDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.aliexpress.dal.mysql.sellerinfo.SellerInfoMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.aliexpress.enums.ErrorCodeConstants.*;

/**
 * 速卖通-卖家信息 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class SellerInfoServiceImpl implements SellerInfoService {

    @Resource
    private SellerInfoMapper sellerInfoMapper;
    @Resource
    private AdminUserApi adminUserApi;


    @Override
    public Long createSellerInfo(SellerInfoSaveReqVO createReqVO) {
        AdminUserRespDTO user = adminUserApi.getUser(SecurityFrameworkUtils.getLoginUserId());
        // 插入
        SellerInfoDO sellerInfo = BeanUtils.toBean(createReqVO, SellerInfoDO.class);
        sellerInfo.setCreator(user.getId().toString());
        sellerInfo.setCreateName(user.getNickname());
        // 用当前登录人查询是否已经保存卖家信息 如果已经保存卖家信息 修改，反之 新增。 TODO 这里使用创建时间倒序再limit 1 是为了防止测试数据引起的selectOnt to many 报错。
        SellerInfoDO sellerInfoDO = sellerInfoMapper.selectOne(new QueryWrapper<SellerInfoDO>().eq("creator", user.getId()).eq("deleted", DictTypeConstants.ZERO).orderByDesc("create_time").last(" limit 1"));

        if (user.getDeptId()!=101){
            sellerInfo.setTeamId(sellerInfoMapper.selectTeamId(user.getId()));
        }
        keyWordHandle(createReqVO, sellerInfo);
        if(Objects.isNull(sellerInfoDO)){
            sellerInfoMapper.insert(sellerInfo);
        }else{
            sellerInfo.setId(sellerInfoDO.getId());
            sellerInfoMapper.updateById(sellerInfo);
        }
        // 返回
        return sellerInfo.getId();
    }

    private static void keyWordHandle(SellerInfoSaveReqVO createReqVO, SellerInfoDO sellerInfo) {
        List<String> storeBuyKeywords = createReqVO.getStoreBuyKeywords();
        String storeBuyKeyword = Optional.ofNullable(storeBuyKeywords.stream().collect(Collectors.joining(","))).orElse("");
        List<String> storeSellKeywords = createReqVO.getStoreSellKeywords();
        String storeSellKeyword = Optional.ofNullable(storeSellKeywords.stream().collect(Collectors.joining(","))).orElse("");
        sellerInfo.setStoreSellKeyword(storeSellKeyword);
        sellerInfo.setStoreBuyKeyword(storeBuyKeyword);
    }

    @Override
    public void updateSellerInfo(SellerInfoSaveReqVO updateReqVO) {
        // 校验存在
        validateSellerInfoExists(updateReqVO.getId());
        AdminUserRespDTO user = adminUserApi.getUser(SecurityFrameworkUtils.getLoginUserId());
        // 更新
        SellerInfoDO updateObj = BeanUtils.toBean(updateReqVO, SellerInfoDO.class);
        updateObj.setUpdater(user.getId().toString());
        keyWordHandle(updateReqVO, updateObj);
        sellerInfoMapper.updateById(updateObj);
    }

    @Override
    public void deleteSellerInfo(Long id) {
        // 校验存在
        validateSellerInfoExists(id);
        // 删除
        sellerInfoMapper.deleteById(id);
    }

    private void validateSellerInfoExists(Long id) {
        if (sellerInfoMapper.selectById(id) == null) {
            throw exception(SELLER_INFO_NOT_EXISTS);
        }
    }

    @Override
    public SellerInfoRespVO storeInfo() {
        AdminUserRespDTO user = adminUserApi.getUser(SecurityFrameworkUtils.getLoginUserId());
        if (user.getDeptId()==101) {
            SellerInfoDO sellerInfoDO = sellerInfoMapper.selectOne(new QueryWrapper<SellerInfoDO>().eq("creator", user.getId()).eq("deleted", DictTypeConstants.ZERO).orderByDesc("create_time").last(" limit 1"));
            if (Objects.isNull(sellerInfoDO)) {
                return null;
            }
            SellerInfoRespVO sellerInfoRespVO = BeanUtils.toBean(sellerInfoDO, SellerInfoRespVO.class);
            String storeBuyKeyword = Optional.ofNullable(sellerInfoRespVO.getStoreBuyKeyword()).orElse("");
            String storeSellKeyword = Optional.ofNullable(sellerInfoRespVO.getStoreSellKeyword()).orElse("");
            sellerInfoRespVO.setStoreBuyKeywords(Arrays.asList(storeBuyKeyword.split(",")));
            sellerInfoRespVO.setStoreSellKeywords(Arrays.asList(storeSellKeyword.split(",")));
            return sellerInfoRespVO;
        }else{
            Long teamId = sellerInfoMapper.selectTeamId(user.getId());
            Date startTime = sellerInfoMapper.getStartTimeByUid(user.getId());
            SellerInfoDO sellerInfoDO = sellerInfoMapper.selectOne(new QueryWrapper<SellerInfoDO>().eq("team_id", teamId).eq("deleted", DictTypeConstants.ZERO).ge(startTime != null, "create_time", startTime).orderByDesc("create_time").last(" limit 1"));
            if (Objects.isNull(sellerInfoDO)) {
                return null;
            }
            SellerInfoRespVO sellerInfoRespVO = BeanUtils.toBean(sellerInfoDO, SellerInfoRespVO.class);
            String storeBuyKeyword = Optional.ofNullable(sellerInfoRespVO.getStoreBuyKeyword()).orElse("");
            String storeSellKeyword = Optional.ofNullable(sellerInfoRespVO.getStoreSellKeyword()).orElse("");
            sellerInfoRespVO.setStoreBuyKeywords(Arrays.asList(storeBuyKeyword.split(",")));
            sellerInfoRespVO.setStoreSellKeywords(Arrays.asList(storeSellKeyword.split(",")));
            return sellerInfoRespVO;
        }
    }

    @Override
    public SellerInfoDO getSellerInfo(Long id) {
        return sellerInfoMapper.selectById(id);
    }

    @Override
    public PageResult<SellerInfoDO> getSellerInfoPage(SellerInfoPageReqVO pageReqVO) {
        return sellerInfoMapper.selectPage(pageReqVO);
    }

}