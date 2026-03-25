package com.srwasu.module.race.service.notices;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.module.race.controller.admin.notices.vo.RaceNoticesPageReqVO;
import com.srwasu.module.race.controller.admin.notices.vo.RaceNoticesSaveReqVO;
import com.srwasu.module.race.dal.dataobject.notices.RaceNoticesDO;
import com.srwasu.module.race.dal.mysql.notices.RaceNoticesMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.race.enums.ErrorCodeConstants.NOTICES_NOT_EXISTS;

/**
 * 通知公告 Service 实现类
 *
 * @author 评委2
 */
@Service
@Validated
public class RaceNoticesServiceImpl implements RaceNoticesService {

    @Resource
    private RaceNoticesMapper rnoticesMapper;

    @Override
    public Integer createNotices(RaceNoticesSaveReqVO createReqVO) {
        // 插入
        RaceNoticesDO notices = BeanUtils.toBean(createReqVO, RaceNoticesDO.class);
        rnoticesMapper.insert(notices);
        // 返回
        return notices.getId();
    }

    @Override
    public void updateNotices(RaceNoticesSaveReqVO updateReqVO) {
        // 校验存在
        validateNoticesExists(updateReqVO.getId());
        // 更新
        RaceNoticesDO updateObj = BeanUtils.toBean(updateReqVO, RaceNoticesDO.class);
        rnoticesMapper.updateById(updateObj);
    }

    @Override
    public void deleteNotices(Integer id) {
        // 校验存在
        validateNoticesExists(id);
        // 删除
        rnoticesMapper.deleteById(id);
    }

    private void validateNoticesExists(Integer id) {
        if (rnoticesMapper.selectById(id) == null) {
            throw exception(NOTICES_NOT_EXISTS);
        }
    }

    @Override
    public RaceNoticesDO getNotices(Integer id) {
        return rnoticesMapper.selectById(id);
    }

    @Override
    public PageResult<RaceNoticesDO> getNoticesPage(RaceNoticesPageReqVO pageReqVO) {
        return rnoticesMapper.selectPage(pageReqVO);
    }

}