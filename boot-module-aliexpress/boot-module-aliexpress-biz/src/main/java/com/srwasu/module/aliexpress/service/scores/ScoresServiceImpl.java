package com.srwasu.module.aliexpress.service.scores;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.aliexpress.controller.admin.scores.vo.ScoresPageReqVO;
import com.srwasu.module.aliexpress.controller.admin.scores.vo.ScoresSaveReqVO;
import com.srwasu.module.aliexpress.dal.dataobject.scores.ScoresDO;
import com.srwasu.module.aliexpress.dal.mysql.scores.ScoresMapper;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.aliexpress.enums.ErrorCodeConstants.PRODUCT_SPEC_VALUE_IN_VAIN111;

/**
 * 速卖通发货退货计分 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class ScoresServiceImpl implements ScoresService {

    @Resource
    private ScoresMapper scoresMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer createScores(ScoresSaveReqVO createReqVO) {
        // 插入

        ScoresDO scores = BeanUtils.toBean(createReqVO, ScoresDO.class);
        Long id1 = SecurityFrameworkUtils.getLoginUser().getId();
        ScoresDO scoresDO = scoresMapper.selectOne(new LambdaQueryWrapperX<ScoresDO>().eq(ScoresDO::getCreator,id1));
        if(scoresDO!=null){
            //已存在，进行修改
            scoresDO.setFScore(scores.getFScore());
            scoresDO.setTScore(scores.getTScore());
            scoresDO.setTScore1(scores.getTScore1());
            scoresDO.setTScore2(scores.getTScore2());
            scoresMapper.updateById(scoresDO);
        }else {

            scores.setCreator(String.valueOf(id1));

            try {
                scoresMapper.insert(scores);
            } catch (DuplicateKeyException e) {
                throw new RuntimeException("该用户的分数已存在，无法重复创建");
            }
        }
        // 返回
        return scores.getId();
    }

    @Override
    public void updateScores(ScoresSaveReqVO updateReqVO) {
        // 校验存在
        validateScoresExists(updateReqVO.getId());
        // 更新
        ScoresDO updateObj = BeanUtils.toBean(updateReqVO, ScoresDO.class);
        scoresMapper.updateById(updateObj);
    }

    @Override
    public void deleteScores(Integer id) {
        // 校验存在
        validateScoresExists(id);
        // 删除
        scoresMapper.deleteById(id);
    }

    private void validateScoresExists(Integer id) {
        if (scoresMapper.selectById(id) == null) {
            throw exception(PRODUCT_SPEC_VALUE_IN_VAIN111);
        }
    }

    @Override
    public ScoresDO getScores(Integer id) {
        return scoresMapper.selectById(id);
    }

    @Override
    public PageResult<ScoresDO> getScoresPage(ScoresPageReqVO pageReqVO) {
        return scoresMapper.selectPage(pageReqVO);
    }

}