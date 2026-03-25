package com.srwasu.module.amazon.service.skus;

import com.github.yulichang.wrapper.DeleteJoinWrapper;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.amazon.controller.admin.skus.vo.SkusPageReqVO;
import com.srwasu.module.amazon.controller.admin.skus.vo.SkusSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.skus.SkusDO;
import com.srwasu.module.amazon.dal.mysql.skus.SkusMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import java.util.List;
import java.util.stream.Collectors;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.amazon.enums.ErrorCodeConstants.SKUS_NOT_EXISTS;

/**
 * 商品规格 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class SkusServiceImpl implements SkusService {

    @Resource
    private SkusMapper skusMapper;

    @Override
    public Integer createSkus(SkusSaveReqVO createReqVO) {
        // 插入
        SkusDO skus = BeanUtils.toBean(createReqVO, SkusDO.class);
        skusMapper.insert(skus);
        // 返回
        return skus.getId();
    }

    @Override
    public Boolean createSkusList(List<SkusSaveReqVO> skusSaveReqVOS) {
        List<SkusDO> skusDOList = skusSaveReqVOS.stream()
                .map(skusSaveReqVO -> BeanUtils.toBean(skusSaveReqVO,SkusDO.class))
                .collect(Collectors.toList());
        return skusMapper.insertBatch(skusDOList);
    }

    @Override
    public Boolean deleteSkusList(Integer goodsId) {
        //插入规格之前覆盖原有规格列表
        int delete = skusMapper.delete(new LambdaQueryWrapperX<SkusDO>().eq(SkusDO::getGoodsId, goodsId));
        return delete == 1;
    }

    @Override
    public void updateSkus(SkusSaveReqVO updateReqVO) {
        // 校验存在
        validateSkusExists(updateReqVO.getId());
        // 更新
        SkusDO updateObj = BeanUtils.toBean(updateReqVO, SkusDO.class);
        skusMapper.updateById(updateObj);
    }

    @Override
    public void deleteSkus(Integer id) {
        // 校验存在
        validateSkusExists(id);
        // 删除
        skusMapper.deleteById(id);
    }

    private void validateSkusExists(Integer id) {
        if (skusMapper.selectById(id) == null) {
            throw exception(SKUS_NOT_EXISTS);
        }
    }

    @Override
    public SkusDO getSkus(Integer id) {
        // 校验存在
        validateSkusExists(id);
        return skusMapper.selectById(id);
    }

    @Override
    public PageResult<SkusDO> getSkusPage(SkusPageReqVO pageReqVO) {
        return skusMapper.selectPage(pageReqVO);
    }

}
