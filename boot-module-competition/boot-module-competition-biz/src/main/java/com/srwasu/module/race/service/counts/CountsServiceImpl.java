package com.srwasu.module.race.service.counts;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.module.race.controller.admin.counts.vo.CountsPageReqVO;
import com.srwasu.module.race.controller.admin.counts.vo.CountsSaveReqVO;
import com.srwasu.module.race.dal.dataobject.counts.CountsDO;
import com.srwasu.module.race.dal.mysql.counts.CountsMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import java.util.List;
import java.util.Map;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.race.enums.ErrorCodeConstants.COUNTS_NOT_EXISTS;

/**
 * 参赛选手练习时间 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class CountsServiceImpl implements CountsService {

    @Resource
    private CountsMapper countsMapper;

    @Override
    public List<Map<String, Long>> get1() {
        //每月参赛人数
        return countsMapper.getRaceCountsByMonth();
    }
    @Override
    public List<Map<String, Long>> get2() {
        //每月参赛人数
        return countsMapper.getRaceCountsByDay();
    }

    @Override
    public Integer createCounts(CountsSaveReqVO createReqVO) {
        // 插入
        CountsDO counts = BeanUtils.toBean(createReqVO, CountsDO.class);
        String acount = counts.getAcount();
//        countsMapper.sele
        countsMapper.insert(counts);
        // 返回
        return counts.getId();
    }

    @Override
    public void updateCounts(CountsSaveReqVO updateReqVO) {
        // 校验存在
        validateCountsExists(updateReqVO.getId());
        // 更新
        CountsDO updateObj = BeanUtils.toBean(updateReqVO, CountsDO.class);
        countsMapper.updateById(updateObj);
    }

    @Override
    public void deleteCounts(Integer id) {
        // 校验存在
        validateCountsExists(id);
        // 删除
        countsMapper.deleteById(id);
    }

    private void validateCountsExists(Integer id) {
        if (countsMapper.selectById(id) == null) {
            throw exception(COUNTS_NOT_EXISTS);
        }
    }

    @Override
    public CountsDO getCounts(Integer id) {
        return countsMapper.selectById(id);
    }

    @Override
    public PageResult<CountsDO> getCountsPage(CountsPageReqVO pageReqVO) {
        return countsMapper.selectPage(pageReqVO);
    }

}