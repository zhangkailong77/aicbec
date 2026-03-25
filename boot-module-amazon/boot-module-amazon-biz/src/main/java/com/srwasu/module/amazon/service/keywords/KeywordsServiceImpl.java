package com.srwasu.module.amazon.service.keywords;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.module.amazon.controller.admin.keywords.vo.KeywordsPageReqVO;
import com.srwasu.module.amazon.controller.admin.keywords.vo.KeywordsSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.keywords.KeywordsDO;
import com.srwasu.module.amazon.dal.mysql.keywords.KeywordsMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.amazon.enums.ErrorCodeConstants.KEYWORDS_NOT_EXISTS;

/**
 * 关键词 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class KeywordsServiceImpl implements KeywordsService {

    @Resource
    private KeywordsMapper keywordsMapper;

    @Override
    public Integer createKeywords(KeywordsSaveReqVO createReqVO) {
        // 插入
        KeywordsDO keywords = BeanUtils.toBean(createReqVO, KeywordsDO.class);
        keywordsMapper.insert(keywords);
        // 返回
        return keywords.getId();
    }

    @Override
    public void updateKeywords(KeywordsSaveReqVO updateReqVO) {
        // 校验存在
        validateKeywordsExists(updateReqVO.getId());
        // 更新
        KeywordsDO updateObj = BeanUtils.toBean(updateReqVO, KeywordsDO.class);
        keywordsMapper.updateById(updateObj);
    }

    @Override
    public void deleteKeywords(Integer id) {
        // 校验存在
        validateKeywordsExists(id);
        // 删除
        keywordsMapper.deleteById(id);
    }

    private void validateKeywordsExists(Integer id) {
        if (keywordsMapper.selectById(id) == null) {
            throw exception(KEYWORDS_NOT_EXISTS);
        }
    }

    @Override
    public KeywordsDO getKeywords(Integer id) {
        // 校验存在
        validateKeywordsExists(id);
        return keywordsMapper.selectById(id);
    }

    @Override
    public PageResult<KeywordsDO> getKeywordsPage(KeywordsPageReqVO pageReqVO) {
        return keywordsMapper.selectPage(pageReqVO);
    }

}
