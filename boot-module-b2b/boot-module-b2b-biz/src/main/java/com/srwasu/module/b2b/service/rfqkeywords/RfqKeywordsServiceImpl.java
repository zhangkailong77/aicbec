package com.srwasu.module.b2b.service.rfqkeywords;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.json.JsonUtils;
import com.srwasu.module.b2b.dal.mysql.industryinfo.IndustryInfoMapper;
import com.srwasu.module.b2b.dal.mysql.productcategory.ProductCategoryMapper;
import com.xingyuv.captcha.util.JsonUtil;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import com.srwasu.module.b2b.controller.admin.rfqkeywords.vo.*;
import com.srwasu.module.b2b.dal.dataobject.rfqkeywords.RfqKeywordsDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.b2b.dal.mysql.rfqkeywords.RfqKeywordsMapper;

import javax.annotation.Resource;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.b2b.enums.ErrorCodeConstants.*;

/**
 * RFQ-个人定制关键词和商机订阅 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class RfqKeywordsServiceImpl implements RfqKeywordsService {

    @Resource
    private RfqKeywordsMapper rfqKeywordsMapper;

    @Resource
    private IndustryInfoMapper industryInfoMapper;

    @Override
    public Long createRfqKeywords(RfqKeywordsSaveReqVO createReqVO) {
        // 插入
        RfqKeywordsDO rfqKeywords = BeanUtils.toBean(createReqVO, RfqKeywordsDO.class);
        rfqKeywordsMapper.insert(rfqKeywords);
        // 返回
        return rfqKeywords.getId();
    }

    @Override
    public void updateRfqKeywords(RfqKeywordsSaveReqVO updateReqVO) {
        // 校验存在
        validateRfqKeywordsExists(updateReqVO.getId());
        // 更新
        RfqKeywordsDO updateObj = BeanUtils.toBean(updateReqVO, RfqKeywordsDO.class);
        rfqKeywordsMapper.updateById(updateObj);
    }

    @Override
    public void deleteRfqKeywords(Long id) {
        // 校验存在
        validateRfqKeywordsExists(id);
        // 删除
        rfqKeywordsMapper.deleteById(id);
    }

    private void validateRfqKeywordsExists(Long id) {
        if (rfqKeywordsMapper.selectById(id) == null) {
            throw exception(B2B_RFQ_KEYWORDS_NOT_EXISTS);
        }
    }

    @Override
    public RfqKeywordsDO getRfqKeywords(Long id) {
        return rfqKeywordsMapper.selectById(id);
    }

    @Override
    public PageResult<RfqKeywordsDO> getRfqKeywordsPage(RfqKeywordsPageReqVO pageReqVO) {
        return rfqKeywordsMapper.selectPage(pageReqVO);
    }

    @Override
    public PageResult getRecommend(Long userId) {
        PageParam param=new PageParam();
        param.setPageSize(10);
        int min=1;
        int max=20;
        Random random=new Random();
        int value= random.nextInt(max+min)+min;
        param.setPageNo(value);
        QueryWrapper queryWrapper=new QueryWrapper();
        PageResult pageResult = industryInfoMapper.selectPage(param, queryWrapper);
        return pageResult;
    }

}