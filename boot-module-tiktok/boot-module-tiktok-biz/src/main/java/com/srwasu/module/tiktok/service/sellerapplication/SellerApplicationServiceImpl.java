package com.srwasu.module.tiktok.service.sellerapplication;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.module.tiktok.controller.admin.sellerapplication.vo.SellerApplicationPageReqVO;
import com.srwasu.module.tiktok.controller.admin.sellerapplication.vo.SellerApplicationSaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.sellerapplication.SellerApplicationDO;
import com.srwasu.module.tiktok.dal.mysql.sellerapplication.SellerApplicationMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.tiktok.enums.ErrorCodeConstants.SELLER_APPLICATION_NOT_EXISTS;

/**
 * tiktok卖家资质 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class SellerApplicationServiceImpl implements SellerApplicationService {

    @Resource
    private SellerApplicationMapper sellerApplicationMapper;

    @Override
    public Integer createSellerApplication(SellerApplicationSaveReqVO createReqVO) {
        // 插入
        SellerApplicationDO sellerApplication = BeanUtils.toBean(createReqVO, SellerApplicationDO.class);
        sellerApplicationMapper.insert(sellerApplication);
        // 返回
        return sellerApplication.getId();
    }

    @Override
    public void updateSellerApplication(SellerApplicationSaveReqVO updateReqVO) {
        // 校验存在
        validateSellerApplicationExists(updateReqVO.getId());
        // 更新
        SellerApplicationDO updateObj = BeanUtils.toBean(updateReqVO, SellerApplicationDO.class);
        sellerApplicationMapper.updateById(updateObj);
    }

    @Override
    public void deleteSellerApplication(Integer id) {
        // 校验存在
        validateSellerApplicationExists(id);
        // 删除
        sellerApplicationMapper.deleteById(id);
    }

    private void validateSellerApplicationExists(Integer id) {
        if (sellerApplicationMapper.selectById(id) == null) {
            throw exception(SELLER_APPLICATION_NOT_EXISTS);
        }
    }

    @Override
    public SellerApplicationDO getSellerApplication(Integer id) {
        return sellerApplicationMapper.selectById(id);
    }

    @Override
    public PageResult<SellerApplicationDO> getSellerApplicationPage(SellerApplicationPageReqVO pageReqVO) {
        return sellerApplicationMapper.selectPage(pageReqVO);
    }

}