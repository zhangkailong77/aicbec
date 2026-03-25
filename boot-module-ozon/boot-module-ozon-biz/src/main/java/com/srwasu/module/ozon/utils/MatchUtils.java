package com.srwasu.module.ozon.utils;


/**
 * @Author: lambyang
 * @CreateTime: 2025-02-05
 * @Description: 数值工具类
 * @Version: 1.0
 */
public class MatchUtils {

    /**
     * 生成0-x的随机数
     * @param digit
     * @return
     */
    public static Integer generateRandom(Integer digit){
        return (int) ((Math.random() * digit));
    }
}
