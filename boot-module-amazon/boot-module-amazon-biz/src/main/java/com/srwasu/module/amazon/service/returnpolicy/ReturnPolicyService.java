package com.srwasu.module.amazon.service.returnpolicy;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.amazon.controller.admin.returnpolicy.vo.ReturnPolicyPageReqVO;
import com.srwasu.module.amazon.controller.admin.returnpolicy.vo.ReturnPolicySaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.returnpolicy.ReturnPolicyDO;

import javax.validation.Valid;
import java.time.LocalDateTime;

/**
 * 退货信息设置 Service 接口
 *
 * @author BOOT源码
 */
public interface ReturnPolicyService {

    /**
     *  获取退货信息分数
     * @param sellerId
     * @param startTime
     * @param endTime
     * @return {@link Integer}
     */
    Integer getRS(Integer sellerId, LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 创建退货信息设置
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createReturnPolicy(@Valid ReturnPolicySaveReqVO createReqVO);

    /**
     * 更新退货信息设置
     *
     * @param updateReqVO 更新信息
     */
    void updateReturnPolicy(@Valid ReturnPolicySaveReqVO updateReqVO);

    /**
     * 删除退货信息设置
     *
     * @param id 编号
     */
    void deleteReturnPolicy(Integer id);

    /**
     * 获得退货信息设置
     *
     * @param id 编号
     * @return 退货信息设置
     */
    ReturnPolicyDO getReturnPolicy(Integer id);

    /**
     * 获得退货信息设置分页
     *
     * @param pageReqVO 分页查询
     * @return 退货信息设置分页
     */
    PageResult<ReturnPolicyDO> getReturnPolicyPage(ReturnPolicyPageReqVO pageReqVO);

}
