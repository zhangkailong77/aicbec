package com.srwasu.module.shopee.service.bank;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;
import com.srwasu.module.shopee.utils.ShopeeUserUtil;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import com.srwasu.module.shopee.controller.admin.bank.vo.*;
import com.srwasu.module.shopee.dal.dataobject.bank.BankDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.shopee.dal.mysql.bank.BankMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;


/**
 * shopee-银行账户 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class BankServiceImpl implements BankService {

    @Resource
    private BankMapper bankMapper;

    @Resource
    private ShopeeUserUtil userUtil;

    @Override
    public Long createBank(BankSaveReqVO createReqVO) {
        // 插入
        BankDO bank = BeanUtils.toBean(createReqVO, BankDO.class);
        bankMapper.insert(bank);
        //判断是否有首要的设置 1
        List<BankDO> bankDOList = bankMapper.selectList(new QueryWrapper<BankDO>().eq("s_id",createReqVO.getSId()).eq("flag","1").eq("deleted","0"));

        if (!ObjectUtils.isEmpty(bankDOList)){
            BankDO bankDO=bankDOList.get(0);
            bankDO.setFlag(0);
            bankMapper.updateById(bankDO);
        }
        // 返回
        return bank.getId();
    }

    @Override
    public void updateBank(BankSaveReqVO updateReqVO) {
        // 校验存在
        validateBankExists(updateReqVO.getId());
        // 更新
        BankDO updateObj = BeanUtils.toBean(updateReqVO, BankDO.class);
        List<BankDO> bankDOList = bankMapper.selectList(new QueryWrapper<BankDO>().eq("s_id",updateReqVO.getSId()).eq("flag","1").eq("deleted","0"));

        if (!ObjectUtils.isEmpty(bankDOList)){
            BankDO bankDO=bankDOList.get(0);
            bankDO.setFlag(0);
            bankMapper.updateById(bankDO);
        }
        bankMapper.updateById(updateObj);
    }

    @Override
    public void deleteBank(Long id) {
        // 校验存在
        validateBankExists(id);
        // 删除
        bankMapper.deleteById(id);
    }

    private void validateBankExists(Long id) {
//        if (bankMapper.selectById(id) == null) {
//            throw exception(BANK_NOT_EXISTS);
//        }
    }

    @Override
    public BankDO getBank(Long id) {
        return bankMapper.selectById(id);
    }

    @Override
    public PageResult<BankDO> getBankPage(BankPageReqVO pageReqVO) {
        return bankMapper.selectPage(pageReqVO);
    }

    @Override
    public List<BankDO> getBankData(long sid) {
        return bankMapper.selectList(BankDO::getSId,sid, BaseDO::getDeleted,0);
    }

}