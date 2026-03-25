package com.srwasu.framework.common.util.object;

import com.srwasu.framework.common.pojo.PageParam;

/**
 * {@link com.srwasu.framework.common.pojo.PageParam} 工具类
 *
 * @author BOOT源码
 */
public class PageUtils {

    public static int getStart(PageParam pageParam) {
        return (pageParam.getPageNo() - 1) * pageParam.getPageSize();
    }

}
