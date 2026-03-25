package com.srwasu.module.b2b.service.rfqmaketprice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.srwasu.module.b2b.dal.dataobject.businessopportunity.BusinessOpportunityDO;
import com.srwasu.module.b2b.dal.dataobject.inquiry.InquiryDO;
import com.srwasu.module.b2b.dal.mysql.businessopportunity.BusinessOpportunityMapper;
import com.srwasu.module.b2b.dal.mysql.inquiry.InquiryMapper;
import com.srwasu.module.b2b.service.businessopportunity.BusinessOpportunityService;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import com.srwasu.module.b2b.controller.admin.rfqmaketprice.vo.*;
import com.srwasu.module.b2b.dal.dataobject.rfqmaketprice.RfqMaketPriceDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.b2b.dal.mysql.rfqmaketprice.RfqMaketPriceMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.b2b.enums.ErrorCodeConstants.*;

/**
 * b2b-rfq市场报价价格信息 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class RfqMaketPriceServiceImpl implements RfqMaketPriceService {

    @Resource
    private RfqMaketPriceMapper rfqMaketPriceMapper;

    @Resource
    private InquiryMapper inquiryMapper;

    @Resource
    private BusinessOpportunityMapper businessOpportunityMapper;

    @Override
    public String createRfqMaketPrice(List<RfqMaketPriceSaveReqVO> createReqVO) {
        // 插入
        if (!Objects.isNull(createReqVO)){
            List<RfqMaketPriceDO> list=new ArrayList();
            createReqVO.forEach(f->{
                list.add( BeanUtils.toBean(f, RfqMaketPriceDO.class));
            });
            StringBuffer buffer=new StringBuffer();
            Boolean aBoolean =   rfqMaketPriceMapper.insertBatch(list);;
            if (aBoolean){
                list.forEach(d->{
                    buffer.append(d.getId()+",");
                });
            }

            InquiryDO inquiryDO=new InquiryDO();
            inquiryDO.setCountryName("中国");
            inquiryDO.setFlags(0);
            String[] split = buffer.toString().split(",");
            inquiryDO.setInquiryNum(Long.valueOf(split[0]));
            inquiryDO.setSellMessage("[{\"user\":\"other\",\"text\":\"你好\",\"time\":\"2024-02-23 18:08:53\"}]");
            inquiryDO.setStatus(2);
            inquiryDO.setCreator(createReqVO.get(0).getCreator()+"");
            inquiryDO.setGroupId(1L);
            inquiryDO.setProductImgUrl(createReqVO.get(0).getProductImgUrl());
            inquiryMapper.insert(inquiryDO);
            //商机-1 目前只有一条商机
            List<BusinessOpportunityDO> opportunityDOS = businessOpportunityMapper.selectList();
            businessOpportunityMapper.update(new UpdateWrapper<BusinessOpportunityDO>().eq("id",opportunityDOS.get(0).getId()).set("surplus_quotation_seat",opportunityDOS.get(0).getSurplusQuotationSeat()-1));
            return buffer.substring(0,buffer.length()-1);



        }
         return  null;
    }

    @Override
    public void updateRfqMaketPrice(List<RfqMaketPriceSaveReqVO> updateReqVO) {
        // 校验存在
        if (!Objects.isNull(updateReqVO)){
           List<RfqMaketPriceDO>  list=new ArrayList<>();
            updateReqVO.forEach(f->{
                list.add(BeanUtils.toBean(f, RfqMaketPriceDO.class));
            });
            rfqMaketPriceMapper.updateBatch(list);
        }

    }

    @Override
    public void deleteRfqMaketPrice(Long id) {
        // 校验存在
        validateRfqMaketPriceExists(id);
        // 删除
        rfqMaketPriceMapper.deleteById(id);
    }

    private void validateRfqMaketPriceExists(Long id) {
        if (rfqMaketPriceMapper.selectById(id) == null) {
            throw exception(B2B_RFQ_MAKET_PRICE_NOT_EXISTS);
        }
    }

    @Override
    public List<RfqMaketPriceDO> getRfqMaketPrice(String id) {

        return rfqMaketPriceMapper.selectBatchIds(Arrays.asList(id.split(",")));
    }

    @Override
    public PageResult<RfqMaketPriceDO> getRfqMaketPricePage(RfqMaketPricePageReqVO pageReqVO) {
        return rfqMaketPriceMapper.selectPage(pageReqVO);
    }

}