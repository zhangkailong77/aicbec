package com.srwasu.module.b2b.service.promotionkeywords;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import java.util.*;
import com.srwasu.module.b2b.controller.admin.promotionkeywords.vo.*;
import com.srwasu.module.b2b.dal.dataobject.promotionkeywords.PromotionKeywordsDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.b2b.dal.mysql.promotionkeywords.PromotionKeywordsMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * b2b-外贸直通车-关键字 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class PromotionKeywordsServiceImpl implements PromotionKeywordsService {

    @Resource
    private PromotionKeywordsMapper promotionKeywordsMapper;

    @Override
    public Integer createPromotionKeywords(List<PromotionKeywordsSaveReqVO> createReqVO) {
        // 插入
        if (!ObjectUtils.isEmpty(createReqVO)){
            List<PromotionKeywordsDO> list=new ArrayList<>();
            createReqVO.forEach(f->{
                list.add(BeanUtils.toBean(f, PromotionKeywordsDO.class));
            });
            promotionKeywordsMapper.insertBatch(list);
        }


        // 返回
        return 1;
    }

    @Override
    public void updatePromotionKeywords(List<PromotionKeywordsSaveReqVO> updateReqVO) {
        // 校验存在
       if (!ObjectUtils.isEmpty(updateReqVO)){
           List<PromotionKeywordsDO> list=new ArrayList<>();
           updateReqVO.stream().forEach(f->{
               list.add(BeanUtils.toBean(f, PromotionKeywordsDO.class));
           });
           promotionKeywordsMapper.updateBatch(list);
       }

    }

    @Override
    public void deletePromotionKeywords(String id) {
        // 校验存在

        // 删除
        promotionKeywordsMapper.deleteBatchIds(Arrays.asList(id.split(",")));
    }

    private void validatePromotionKeywordsExists(Integer id) {
        if (promotionKeywordsMapper.selectById(id) == null) {
//            throw exception(PROMOTION_KEYWORDS_NOT_EXISTS);
        }
    }

    @Override
    public List<PromotionKeywordsDO> getPromotionKeywords(Integer id, String status, String keyword, String flag) {
        QueryWrapper queryWrapper=new QueryWrapper();
        queryWrapper.eq("promote_id",id);
        if (!ObjectUtils.isEmpty(status)){
            queryWrapper.eq("state",status);
        }
        if ("0".equals(flag) && !ObjectUtils.isEmpty(keyword)){
            queryWrapper.like("keyword",keyword);
        }
       else if ("1".equals(flag) && !ObjectUtils.isEmpty(keyword)){
            queryWrapper.eq("keyword",keyword);
        }
        return promotionKeywordsMapper.selectList(queryWrapper);
    }

    @Override
    public PageResult<PromotionKeywordsDO> getPromotionKeywordsPage(PromotionKeywordsPageReqVO pageReqVO) {
        PageParam pageParam =new PageParam();
        pageParam.setPageNo(pageReqVO.getPageNo());
        pageParam.setPageSize(pageReqVO.getPageSize());

        QueryWrapper<PromotionKeywordsDO> queryWrapper =new QueryWrapper<>();
        if (!Objects.isNull(pageReqVO.getId())){
            queryWrapper.in("id",pageReqVO.getId());
        }


        return  promotionKeywordsMapper.selectPage(pageParam,queryWrapper);
    }



}