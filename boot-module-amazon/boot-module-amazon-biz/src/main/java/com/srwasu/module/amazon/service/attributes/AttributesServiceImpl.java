package com.srwasu.module.amazon.service.attributes;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.module.amazon.controller.admin.attributes.vo.AttributesPageReqVO;
import com.srwasu.module.amazon.controller.admin.attributes.vo.AttributesSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.attributes.AttributesDO;
import com.srwasu.module.amazon.dal.mysql.attributes.AttributesMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.amazon.enums.ErrorCodeConstants.ATTRIBUTES_NOT_EXISTS;

/**
 * 商品自定义属性 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class AttributesServiceImpl implements AttributesService {

    @Resource
    private AttributesMapper attributesMapper;

    @Override
    public Integer createAttributes(AttributesSaveReqVO createReqVO) {
        // 插入
        AttributesDO attributes = BeanUtils.toBean(createReqVO, AttributesDO.class);
        attributesMapper.insert(attributes);
        // 返回
        return attributes.getId();
    }

    @Override
    public void updateAttributes(AttributesSaveReqVO updateReqVO) {
        // 校验存在
        validateAttributesExists(updateReqVO.getId());
        // 更新
        AttributesDO updateObj = BeanUtils.toBean(updateReqVO, AttributesDO.class);
        attributesMapper.updateById(updateObj);
    }

    @Override
    public void deleteAttributes(Integer id) {
        // 校验存在
        validateAttributesExists(id);
        // 删除
        attributesMapper.deleteById(id);
    }

    private void validateAttributesExists(Integer id) {
        if (attributesMapper.selectById(id) == null) {
            throw exception(ATTRIBUTES_NOT_EXISTS);
        }
    }

    @Override
    public AttributesDO getAttributes(Integer id) {
        // 校验存在
        validateAttributesExists(id);
        return attributesMapper.selectById(id);
    }

    @Override
    public PageResult<AttributesDO> getAttributesPage(AttributesPageReqVO pageReqVO) {
        return attributesMapper.selectPage(pageReqVO);
    }

}
