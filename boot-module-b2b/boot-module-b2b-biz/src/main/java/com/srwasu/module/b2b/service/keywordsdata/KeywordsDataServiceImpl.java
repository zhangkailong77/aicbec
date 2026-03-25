package com.srwasu.module.b2b.service.keywordsdata;

import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import com.srwasu.module.b2b.controller.admin.keywordsdata.vo.*;
import com.srwasu.module.b2b.dal.dataobject.keywordsdata.KeywordsDataDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.b2b.dal.mysql.keywordsdata.KeywordsDataMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.b2b.enums.ErrorCodeConstants.*;

/**
 * b2b-外贸直通车关键字数据 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class KeywordsDataServiceImpl implements KeywordsDataService {

    @Resource
    private KeywordsDataMapper keywordsDataMapper;

    @Override
    public Long createKeywordsData(KeywordsDataSaveReqVO createReqVO) {
        // 插入
        KeywordsDataDO keywordsData = BeanUtils.toBean(createReqVO, KeywordsDataDO.class);
        keywordsDataMapper.insert(keywordsData);
        // 返回
        return keywordsData.getId();
    }

    @Override
    public void updateKeywordsData(KeywordsDataSaveReqVO updateReqVO) {
        // 校验存在
        validateKeywordsDataExists(updateReqVO.getId());
        // 更新
        KeywordsDataDO updateObj = BeanUtils.toBean(updateReqVO, KeywordsDataDO.class);
        keywordsDataMapper.updateById(updateObj);
    }

    @Override
    public void deleteKeywordsData(Long id) {
        // 校验存在
        validateKeywordsDataExists(id);
        // 删除
        keywordsDataMapper.deleteById(id);
    }

    private void validateKeywordsDataExists(Long id) {
//        if (keywordsDataMapper.selectById(id) == null) {
//            throw exception(KEYWORDS_DATA_NOT_EXISTS);
//        }
    }

    @Override
    public KeywordsDataDO getKeywordsData(Long id) {
        return keywordsDataMapper.selectById(id);
    }

    @Override
    public PageResult<KeywordsDataDO> getKeywordsDataPage(KeywordsDataPageReqVO pageReqVO) {
        return keywordsDataMapper.selectPage(pageReqVO);
    }

}