package com.srwasu.module.lazada.service.sellerinfo;

import com.srwasu.framework.security.core.LoginUser;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.lazada.utils.LazadaUserUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import com.srwasu.module.lazada.controller.admin.sellerinfo.vo.*;
import com.srwasu.module.lazada.dal.dataobject.sellerinfo.LazadaSellerInfoDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.lazada.dal.mysql.sellerinfo.LazadaSellerInfoMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;


/**
 * lazada注册信息 Service 实现类
 *
 * @author 管理员账号
 */
@Service("LAZADASELLERINFO")
@Validated
public class LazadaSellerInfoServiceImpl implements LazadaSellerInfoService {

    @Resource
    private LazadaSellerInfoMapper lazadaSellerInfoMapper;

    @Autowired
    private LazadaUserUtil userUtil;

    @Override
    public Long createSellerInfo(SellerInfoSaveReqVO createReqVO) {
        // 插入
        LazadaSellerInfoDO sellerInfo = BeanUtils.toBean(createReqVO, LazadaSellerInfoDO.class);
        sellerInfo.setUid(userUtil.getSid());
        lazadaSellerInfoMapper.insert(sellerInfo);
        // 返回
        return sellerInfo.getId();
    }

    @Override
    public void updateSellerInfo(SellerInfoSaveReqVO updateReqVO) {
        // 校验存在
        validateSellerInfoExists(updateReqVO.getId());
        // 更新
        LazadaSellerInfoDO updateObj = BeanUtils.toBean(updateReqVO, LazadaSellerInfoDO.class);
        lazadaSellerInfoMapper.updateById(updateObj);
    }

    @Override
    public void deleteSellerInfo(Long id) {
        // 校验存在
        validateSellerInfoExists(id);
        // 删除
        lazadaSellerInfoMapper.deleteById(id);
    }

    private void validateSellerInfoExists(Long id) {
//        if (sellerInfoMapper.selectById(id) == null) {
//            throw exception(SELLER_INFO_NOT_EXISTS);
//        }
    }

    @Override
    public LazadaSellerInfoDO getSellerInfo(Long id) {
        return lazadaSellerInfoMapper.selectById(id);
    }

    @Override
    public PageResult<LazadaSellerInfoDO> getSellerInfoPage(SellerInfoPageReqVO pageReqVO) {
        pageReqVO.setUid(userUtil.getSid());
        return lazadaSellerInfoMapper.selectPage(pageReqVO);
    }

}