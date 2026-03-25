package com.srwasu.module.amazon.service.spuimages;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.module.amazon.controller.admin.spuimages.vo.SpuImagesPageReqVO;
import com.srwasu.module.amazon.controller.admin.spuimages.vo.SpuImagesSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.spuimages.SpuImagesDO;
import com.srwasu.module.amazon.dal.mysql.spuimages.SpuImagesMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.amazon.enums.ErrorCodeConstants.SPU_IMAGES_NOT_EXISTS;

/**
 * 商品图片 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class SpuImagesServiceImpl implements SpuImagesService {

    @Resource
    private SpuImagesMapper spuImagesMapper;

    @Override
    public Integer createSpuImages(SpuImagesSaveReqVO createReqVO) {
        // 插入
        SpuImagesDO spuImages = BeanUtils.toBean(createReqVO, SpuImagesDO.class);
        spuImagesMapper.insert(spuImages);
        // 返回
        return spuImages.getId();
    }

    @Override
    public void updateSpuImages(SpuImagesSaveReqVO updateReqVO) {
        // 校验存在
        validateSpuImagesExists(updateReqVO.getId());
        // 更新
        SpuImagesDO updateObj = BeanUtils.toBean(updateReqVO, SpuImagesDO.class);
        spuImagesMapper.updateById(updateObj);
    }

    @Override
    public void deleteSpuImages(Integer id) {
        // 校验存在
        validateSpuImagesExists(id);
        // 删除
        spuImagesMapper.deleteById(id);
    }

    private void validateSpuImagesExists(Integer id) {
        if (spuImagesMapper.selectById(id) == null) {
            throw exception(SPU_IMAGES_NOT_EXISTS);
        }
    }

    @Override
    public SpuImagesDO getSpuImages(Integer id) {
        // 校验存在
        validateSpuImagesExists(id);
        return spuImagesMapper.selectById(id);
    }

    @Override
    public PageResult<SpuImagesDO> getSpuImagesPage(SpuImagesPageReqVO pageReqVO) {
        return spuImagesMapper.selectPage(pageReqVO);
    }

}
