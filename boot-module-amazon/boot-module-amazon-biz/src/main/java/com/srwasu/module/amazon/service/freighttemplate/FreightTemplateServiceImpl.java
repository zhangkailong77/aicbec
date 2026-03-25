package com.srwasu.module.amazon.service.freighttemplate;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.amazon.controller.admin.freighttemplate.vo.FreightTemplatePageReqVO;
import com.srwasu.module.amazon.controller.admin.freighttemplate.vo.FreightTemplateRespVO;
import com.srwasu.module.amazon.controller.admin.freighttemplate.vo.FreightTemplateSaveReqVO;
import com.srwasu.module.amazon.controller.admin.freighttemplatecarrier.vo.FreightTemplateCarrierRespVO;
import com.srwasu.module.amazon.dal.dataobject.freighttemplate.FreightTemplateDO;
import com.srwasu.module.amazon.dal.dataobject.freighttemplatecarrier.FreightTemplateCarrierDO;
import com.srwasu.module.amazon.dal.mysql.freighttemplate.FreightTemplateMapper;
import com.srwasu.module.amazon.dal.mysql.freighttemplatecarrier.FreightTemplateCarrierMapper;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.amazon.enums.ErrorCodeConstants.FREIGHT_TEMPLATE_EXISTS;
import static com.srwasu.module.amazon.enums.ErrorCodeConstants.FREIGHT_TEMPLATE_NOT_EXISTS;

/**
 * 运费模板 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class FreightTemplateServiceImpl implements FreightTemplateService {

    @Resource
    private FreightTemplateMapper freightTemplateMapper;
    @Resource
    private FreightTemplateCarrierMapper freightTemplateCarrierMapper;

    public static final String TITLE_ZHONG_MEI_XIAO_BAO = "中美小包";
    public static final String DELIVERY_CODE_361000 = "361000";
    public static final int LOGISTICS_MODE_3 = 3;
    public static final int SOLUTION_5 = 5;
    public static final String CARRIER_QUANQIU_PUHUO_XIAOBAO = "全球普货小包";
    public static final String AREA_ONE = "地区一";
    public static final String COUNTRY_MEIGUO = "美国";
    public static final int DELIVERY_TIME_MIN_THRESHOLD = 15;
    public static final int DELIVERY_TIME_MAX_THRESHOLD = 20;
    public static final String FAHUO = "fahuo";
    public static final String FAHUOEMAIL = "fahuoEmail";

    @Override public Integer getFreS(Integer sellerId, LocalDateTime startTime, LocalDateTime endTime) { int s = 0; FreightTemplateDO freightTemplateDO = freightTemplateMapper.selectOne(new LambdaQueryWrapperX<FreightTemplateDO>() .eq(FreightTemplateDO::getSellerId, sellerId) .between(FreightTemplateDO::getCreateTime, startTime, endTime) .orderByDesc(FreightTemplateDO::getCreateTime) .last(" limit 1"));

        if (freightTemplateDO == null) {
            return 0;
        } else {
            if (!ObjectUtils.isEmpty(freightTemplateDO.getTitle())&&TITLE_ZHONG_MEI_XIAO_BAO.equals(freightTemplateDO.getTitle())) {
                s += 1;
            }
            if (!ObjectUtils.isEmpty(freightTemplateDO.getPlaceOfDeliveryCode())&&DELIVERY_CODE_361000.equals(freightTemplateDO.getPlaceOfDeliveryCode())) {
                s += 1;
            }
            if (!ObjectUtils.isEmpty(freightTemplateDO.getSupportLogisticsMode())&&freightTemplateDO.getSupportLogisticsMode() == LOGISTICS_MODE_3) {
                s += 1;
            }
            if (!ObjectUtils.isEmpty(freightTemplateDO.getSolution())&&freightTemplateDO.getSolution() == SOLUTION_5) {
                s += 1;
            }
            if (!ObjectUtils.isEmpty(freightTemplateDO.getLight())&&freightTemplateDO.getLight() == 2) {
                s += 1;
            }
            if (freightTemplateDO.getSmallBagDedicatedLine() != null) {
                if (CARRIER_QUANQIU_PUHUO_XIAOBAO.equals(freightTemplateDO.getSmallBagDedicatedLine())) {
                    s += 1;
                }
                FreightTemplateCarrierDO freightTemplateCarrierDO = freightTemplateCarrierMapper.selectOne(
                        new LambdaQueryWrapperX<FreightTemplateCarrierDO>()
                                .eq(FreightTemplateCarrierDO::getFreightTemplateId, freightTemplateDO.getId())
                                .eq(FreightTemplateCarrierDO::getCarrier, CARRIER_QUANQIU_PUHUO_XIAOBAO)
                                .last("LIMIT 1") //
                );


                if (!ObjectUtils.isEmpty(freightTemplateCarrierDO)){
                    String detailConfig = freightTemplateCarrierDO.getDetailConfig();
                    ObjectMapper objectMapper = new ObjectMapper();
                    try {
                        JsonNode jsonNode = objectMapper.readTree(detailConfig);
                        Map<String, String> detailConfigMap = objectMapper.convertValue(jsonNode, new TypeReference<Map<String, String>>() {
                        });
                        if (detailConfigMap.get(FAHUO) != null && AREA_ONE.equals(detailConfigMap.get(FAHUO))) {
                            s += 1;
                        }
                        if (detailConfigMap.get(FAHUOEMAIL) != null && DELIVERY_CODE_361000.equals(detailConfigMap.get(FAHUOEMAIL))) {
                            s += 1;
                        }
                        if (freightTemplateCarrierDO.getCountry() != null && COUNTRY_MEIGUO.equals(freightTemplateCarrierDO.getCountry())) {
                            s += 1;
                        }
                        if (freightTemplateCarrierDO.getChargingRulesProportion() != null && freightTemplateCarrierDO.getChargingRulesProportion().compareTo(BigDecimal.ZERO) == 0) {
                            s += 1;
                        }
                        if (freightTemplateCarrierDO.getDeliveryTimeMin() != null && freightTemplateCarrierDO.getDeliveryTimeMax() != null
                                && freightTemplateCarrierDO.getDeliveryTimeMin() >= DELIVERY_TIME_MIN_THRESHOLD && freightTemplateCarrierDO.getDeliveryTimeMax() <= DELIVERY_TIME_MAX_THRESHOLD) {
                            s += 1;
                        }
                    } catch (JsonProcessingException e) {
                        e.printStackTrace();
                    }
                }

            }
            return s;
        }
    }

    @Override
    public FreightTemplateRespVO createFreightTemplate(FreightTemplateSaveReqVO createReqVO) {
        //首先判断名字是否以及存在
        FreightTemplateDO freightTemplateDO = freightTemplateMapper.selectOne(new LambdaQueryWrapperX<FreightTemplateDO>().eq(FreightTemplateDO::getTitle, createReqVO.getTitle()).eq(FreightTemplateDO::getSellerId,createReqVO.getSellerId()));
        if (freightTemplateDO!=null){
            throw exception(FREIGHT_TEMPLATE_EXISTS);
        }
        // 插入
        FreightTemplateDO freightTemplate = BeanUtils.toBean(createReqVO, FreightTemplateDO.class);
        int insert = freightTemplateMapper.insert(freightTemplate);
        if (insert!=0 && createReqVO.getSolution()==5){
            //插入承运商
            List<FreightTemplateCarrierDO> collect = createReqVO.getFreightTemplateCarrierList().stream()
                    .map(freightTemplateCarrierSaveReqVO -> {
                        FreightTemplateCarrierDO freightTemplateCarrierDO = BeanUtils.toBean(freightTemplateCarrierSaveReqVO, FreightTemplateCarrierDO.class);
                        freightTemplateCarrierDO.setFreightTemplateId(freightTemplate.getId());
                        return freightTemplateCarrierDO;
                    })
                    .collect(Collectors.toList());
            freightTemplateCarrierMapper.insertBatch(collect);
        }
        // 返回
        return getFreightTemplate(freightTemplate.getId());
    }

    @Override
    public void updateFreightTemplate(FreightTemplateSaveReqVO updateReqVO) {
        // 校验存在
        validateFreightTemplateExists(updateReqVO.getId());
        // 更新
        FreightTemplateDO updateObj = BeanUtils.toBean(updateReqVO, FreightTemplateDO.class);
        updateObj.setUpdateTime(new Date());
        //修改之前的处理类型
        Integer fSolution = freightTemplateMapper.selectById(updateReqVO.getId()).getSolution();
        freightTemplateMapper.updateById(updateObj);
            //处理承运商

            //配套变成自定义--》添加承运商
            if (fSolution!=5 && updateReqVO.getSolution()==5){
                if (updateReqVO.getFreightTemplateCarrierList()!=null){
                    List<FreightTemplateCarrierDO> fDO = updateReqVO.getFreightTemplateCarrierList().stream()
                            .map(freightTemplateCarrierSaveReqVO -> BeanUtils.toBean(freightTemplateCarrierSaveReqVO, FreightTemplateCarrierDO.class))
                            .collect(Collectors.toList());
                    freightTemplateCarrierMapper.insertBatch(fDO);
                }
            }
            //自定义变成配套--》删除承运商
            else if (fSolution==5 && updateReqVO.getSolution()!=5){
                freightTemplateCarrierMapper.delete(new LambdaQueryWrapperX<FreightTemplateCarrierDO>()
                        .eq(FreightTemplateCarrierDO::getFreightTemplateId,updateReqVO.getId()));
            }
            //自定义增加或者减少承运商
            else if(fSolution==5 && updateReqVO.getSolution()==5){
                //先删除，后添加
                freightTemplateCarrierMapper.delete(new LambdaQueryWrapperX<FreightTemplateCarrierDO>()
                        .eq(FreightTemplateCarrierDO::getFreightTemplateId,updateReqVO.getId()));
                List<FreightTemplateCarrierDO> fDO = updateReqVO.getFreightTemplateCarrierList().stream()
                        .map(freightTemplateCarrierSaveReqVO -> BeanUtils.toBean(freightTemplateCarrierSaveReqVO, FreightTemplateCarrierDO.class))
                        .collect(Collectors.toList());
                freightTemplateCarrierMapper.insertBatch(fDO);
            }



    }

    @Override
    public void deleteFreightTemplate(Integer id) {
        // 校验存在
        validateFreightTemplateExists(id);
        // 删除
        freightTemplateMapper.deleteById(id);
        freightTemplateCarrierMapper.delete(new LambdaQueryWrapperX<FreightTemplateCarrierDO>().eq(FreightTemplateCarrierDO::getFreightTemplateId,id));
    }

    private void validateFreightTemplateExists(Integer id) {
        if (freightTemplateMapper.selectById(id) == null) {
            throw exception(FREIGHT_TEMPLATE_NOT_EXISTS);
        }
    }

    @Override
    public FreightTemplateRespVO getFreightTemplate(Integer id) {
        // 校验存在
        validateFreightTemplateExists(id);
        FreightTemplateDO freightTemplateDO = freightTemplateMapper.selectById(id);
        FreightTemplateRespVO freightTemplateRespVO = BeanUtils.toBean(freightTemplateDO, FreightTemplateRespVO.class);
        if (freightTemplateRespVO.getSolution()==5){
            //添加模板承运商
            List<FreightTemplateCarrierDO> fDO = freightTemplateCarrierMapper.selectList(new LambdaQueryWrapperX<FreightTemplateCarrierDO>()
                    .eq(FreightTemplateCarrierDO::getFreightTemplateId, freightTemplateRespVO.getId()));
            List<FreightTemplateCarrierRespVO> fVo = fDO.stream()
                    .map(freightTemplateCarrierDO -> BeanUtils.toBean(freightTemplateCarrierDO, FreightTemplateCarrierRespVO.class))
                    .collect(Collectors.toList());
            freightTemplateRespVO.setFreightTemplateCarrierList(fVo);
        }
        return freightTemplateRespVO;
    }

    @Override
    public PageResult<FreightTemplateDO> getFreightTemplatePage(FreightTemplatePageReqVO pageReqVO) {
        return freightTemplateMapper.selectPage(pageReqVO);
    }

}
