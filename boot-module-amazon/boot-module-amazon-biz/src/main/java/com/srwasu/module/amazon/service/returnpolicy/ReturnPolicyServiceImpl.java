package com.srwasu.module.amazon.service.returnpolicy;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.amazon.controller.admin.returnpolicy.vo.ReturnPolicyPageReqVO;
import com.srwasu.module.amazon.controller.admin.returnpolicy.vo.ReturnPolicySaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.returnpolicy.ReturnPolicyDO;
import com.srwasu.module.amazon.dal.mysql.returnpolicy.ReturnPolicyMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import java.time.LocalDateTime;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.amazon.enums.ErrorCodeConstants.RETURN_POLICY_NOT_EXISTS;

/**
 * 退货信息设置 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class ReturnPolicyServiceImpl implements ReturnPolicyService {

    @Resource
    private ReturnPolicyMapper returnPolicyMapper;

    /**
     * @param sellerId 卖家信息
     * @param startTime 决赛开始时间
     * @param endTime 竞赛结束时间
     * @return {@link Integer}
     */
    @Override
    public Integer getRS(Integer sellerId, LocalDateTime startTime, LocalDateTime endTime) {
        int s=0;
        ReturnPolicyDO returnPolicyDO = returnPolicyMapper.selectOne(
                new LambdaQueryWrapperX<ReturnPolicyDO>()
                        .between(ReturnPolicyDO::getCreateTime, startTime, endTime)
                        .eq(ReturnPolicyDO::getSellerId, sellerId)
                        .last("LIMIT 1")
        );
        if (returnPolicyDO!=null){
            if (returnPolicyDO.getRule()!=null && returnPolicyDO.getRule()==1){
                s+=1;
            }
            if (returnPolicyDO.getCustomRma()!=null && returnPolicyDO.getCustomRma()==0){
                s+=1;
            }
            if (returnPolicyDO.getEmailEnable()!=null && returnPolicyDO.getEmailEnable()==1){
                s+=1;
            }
            return s;
        }else {
            return 0;
        }

    }

    @Override
    public Integer createReturnPolicy(ReturnPolicySaveReqVO createReqVO) {
        // 插入
        ReturnPolicyDO returnPolicy = BeanUtils.toBean(createReqVO, ReturnPolicyDO.class);
        returnPolicyMapper.insert(returnPolicy);
        // 返回
        return returnPolicy.getId();
    }

    @Override
    public void updateReturnPolicy(ReturnPolicySaveReqVO updateReqVO) {
        // 校验存在
        validateReturnPolicyExists(updateReqVO.getId());
        // 更新
        ReturnPolicyDO updateObj = BeanUtils.toBean(updateReqVO, ReturnPolicyDO.class);
        returnPolicyMapper.updateById(updateObj);
    }

    @Override
    public void deleteReturnPolicy(Integer id) {
        // 校验存在
        validateReturnPolicyExists(id);
        // 删除
        returnPolicyMapper.deleteById(id);
    }

    private void validateReturnPolicyExists(Integer id) {
        if (returnPolicyMapper.selectById(id) == null) {
            throw exception(RETURN_POLICY_NOT_EXISTS);
        }
    }

    @Override
    public ReturnPolicyDO getReturnPolicy(Integer id) {
        //sellerId
        return returnPolicyMapper.selectOne(new LambdaQueryWrapperX<ReturnPolicyDO>().eq(ReturnPolicyDO::getSellerId,id).last("LIMIT 1"));
    }

    @Override
    public PageResult<ReturnPolicyDO> getReturnPolicyPage(ReturnPolicyPageReqVO pageReqVO) {
        return returnPolicyMapper.selectPage(pageReqVO);
    }

}
