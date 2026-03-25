package com.srwasu.module.amazon.service.notices;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.module.amazon.controller.admin.notices.vo.NoticesPageReqVO;
import com.srwasu.module.amazon.controller.admin.notices.vo.NoticesSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.notices.NoticesDO;
import com.srwasu.module.amazon.dal.mysql.notices.NoticesMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.amazon.enums.ErrorCodeConstants.NOTICES_NOT_EXISTS;

/**
 * 公告 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class NoticesServiceImpl implements NoticesService {

    @Resource
    private NoticesMapper noticesMapper;

    @Override
    public Integer createNotices(NoticesSaveReqVO createReqVO) {
        // 插入
        NoticesDO notices = BeanUtils.toBean(createReqVO, NoticesDO.class);
        noticesMapper.insert(notices);
        // 返回
        return notices.getId();
    }

    @Override
    public void updateNotices(NoticesSaveReqVO updateReqVO) {
        // 校验存在
        validateNoticesExists(updateReqVO.getId());
        // 更新
        NoticesDO updateObj = BeanUtils.toBean(updateReqVO, NoticesDO.class);
        noticesMapper.updateById(updateObj);
    }

    @Override
    public void deleteNotices(Integer id) {
        // 校验存在
        validateNoticesExists(id);
        // 删除
        noticesMapper.deleteById(id);
    }

    private void validateNoticesExists(Integer id) {
        if (noticesMapper.selectById(id) == null) {
            throw exception(NOTICES_NOT_EXISTS);
        }
    }

    @Override
    public NoticesDO getNotices(Integer id) {
        // 校验存在
        validateNoticesExists(id);
        return noticesMapper.selectById(id);
    }

    @Override
    public PageResult<NoticesDO> getNoticesPage(NoticesPageReqVO pageReqVO) {
        return noticesMapper.selectPage(pageReqVO);
    }

}
