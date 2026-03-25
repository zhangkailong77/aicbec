package com.srwasu.module.aliexpress.service.activity.impl.handler;

import org.apache.commons.lang3.StringUtils;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * @author Star
 * @date 2024年01月23日 14:53
 */
public class ActivityHandlerFactory {
    private static Map<String, ActivityTemplate> map = new HashMap<>();

    public static void register(String key, ActivityTemplate calHandler) {
        if (StringUtils.isEmpty(key) && null == calHandler) {
            return;
        }
        map.put(key, calHandler);
    }

    public static ActivityTemplate getInvokeHandler(String key) {
        return Objects.isNull(map.get(key))?map.get("default"):map.get(key);
    }
}
