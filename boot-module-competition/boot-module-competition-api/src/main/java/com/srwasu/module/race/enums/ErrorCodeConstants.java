package com.srwasu.module.race.enums;

import com.srwasu.framework.common.exception.ErrorCode;

/**
 *  错误码枚举类
 * <p>
 *  系统，使用 1-032-000-000 到 1-033-000-000 段
 * 错误码严格来说禁止重复！
 */
public interface ErrorCodeConstants {

    /**
     *  系统中作品评分信息不存在！
     */
    ErrorCode WORKS_GRADE_NOT_EXISTS = new ErrorCode( 2_032_000_000, " 系统中作品评分信息不存在！");
    /**
     * 系统中平台操作得分表不存在
     */
    ErrorCode PLATFORM_SCORE_NOT_EXISTS = new ErrorCode( 2_032_000_001, " 系统中平台操作得分表不存在！");
    /**
     * 系统中评委用户关联信息不存在
     */
    ErrorCode JURY_NOT_EXISTS = new ErrorCode( 2_032_000_002, " 系统中评委用户关联信息不存在！");
    ErrorCode JURY_IS_EXISTS = new ErrorCode( 2_032_000_011, " 系统中评委手机号已存在！");
    ErrorCode TEACHER_IS_EXISTS = new ErrorCode( 2_032_000_012, " 系统中教师手机号已存在！");
    ErrorCode STUDENT_IS_EXISTS = new ErrorCode( 2_032_000_013, " 系统中学生队员手机号已存在！");
    /**
     * 系统中团队信息不存在
     */
    ErrorCode TEAMS_NOT_EXISTS = new ErrorCode( 2_032_000_003, " 系统中团队信息不存在！");
    ErrorCode TEAMS_IS_EXISTS = new ErrorCode( 2_032_000_014, " 系统中团队信息已经存在,请检查团队！");
    ErrorCode PHONE_CAN_NOT = new ErrorCode( 2_032_000_099, " 存在手机号格式不正确，请检查！");
    ErrorCode PHONE_IS_EXISTS = new ErrorCode( 2_032_000_199, " 用户手机号已存在！");
    ErrorCode TAMS_NOT_ONE = new ErrorCode( 2_032_000_088, " 请查看队长是否唯一，一个团队只有一个队长！");
    ErrorCode EMAIL_CAN_NOT = new ErrorCode( 2_032_000_099, " 存在邮箱格式不正确，请检查！");
    /**
     * 系统中指导教师信息不存在
     */
    ErrorCode TEACHERS_NOT_EXISTS = new ErrorCode( 2_032_000_004, " 系统中指导教师信息不存在！");
    /**
     * 系统中赛程信息不存在
     */
    ErrorCode SCHEDULES_NOT_EXISTS = new ErrorCode( 2_032_000_005, " 系统中赛程信息不存在！");
    /**
     * 系统中作品信息不存在
     */
    ErrorCode WORKS_NOT_EXISTS = new ErrorCode( 2_032_000_006, " 系统中作品信息不存在！");
    /**
     * 系统中banner图不存在
     */
    ErrorCode BANNERS_NOT_EXISTS = new ErrorCode( 2_032_000_007, "系统中banner图不存在");
    /**
     * 系统中公告信息不存在
     */
    ErrorCode NOTICES_NOT_EXISTS = new ErrorCode(2_032_000_008, "系统中公告信息不存在！");
    /**
     * 系统中关键字信息不存在
     */
    ErrorCode COUNTS_NOT_EXISTS = new ErrorCode( 2_032_000_009, " 系统中关键字信息不存在！");
    /**
     * 暂无作品评分，没有成绩信息！
     */
    ErrorCode RACE_NOT = new ErrorCode( 2_032_000_010, " 暂无作品评分，没有成绩信息！");
    /**
     * 竞赛时间冲突，请同一时间只有一个赛程！
     */
    ErrorCode SCHEDULES_NOT_CREATE = new ErrorCode( 2_032_000_011, " 竞赛时间冲突，请同一时间同一省份只有一个赛程！");
    /**
     * 赛程中团队无法出现相同队长，请更改队伍！
     */
    ErrorCode SCHEDULES_NOT_CREATE1 = new ErrorCode( 2_032_000_012, " 赛程中团队无法出现相同队长，请更改队伍！");

    /**
     * 相关团队已提交作品，无法进行修改！
     */
    ErrorCode SCHEDULES_NOT_CREATE2 = new ErrorCode( 2_032_000_066, " 相关团队已提交作品，无法进行修改！");
    /**
     * 一个评委同一时间段只能评审一个比赛
     */
    ErrorCode COUPONS_NOT_EXISTS = new ErrorCode( 2_032_000_013, " 一个评委同一时间段只能评审一个比赛");
    /**
     * 系统中运费模板信息不存在
     */
    ErrorCode FREIGHT_TEMPLATE_NOT_EXISTS = new ErrorCode( 2_032_000_014, " 至少有一个指导老师！");
    ErrorCode FREIGHT_TEMPLATE_EXISTS = new ErrorCode( 2_032_000_021, "至少一个队员！");
    /**
     * 有必填字段，请注意字段填写
     */
    ErrorCode FREIGHT_TEMPLATE_CARRIER_NOT_EXISTS = new ErrorCode( 2_032_000_022, " 有必填字段，请注意字段填写！");
    /**
     * 队伍队员信息不完整，请查看
     */
    ErrorCode GOODS_ADVERTISES_NOT_EXISTS = new ErrorCode( 2_032_000_116, " 队伍队员信息不完整，请查看！");
    /**
     * 存在重复手机号信息
     */
    ErrorCode GOODS_NOT_EXISTS = new ErrorCode( 2_032_000_067, " 存在重复手机号信息！");
    /**
     * 不同团队无法共同队长信息
     */
    ErrorCode GOODS_CATEGORY_NOT_EXISTS = new ErrorCode( 2_032_000_118, " 不同团队无法共同队长信息！");
    ErrorCode GOODS_CATEGORY_NOT_EXISTS1 = new ErrorCode( 2_032_000_218, " 存在队员已经是别的团队队长，无法参队！");
    /**
     * 同一团队同一时间段无法在别的竞赛参赛
     */
    ErrorCode GOODS_COUPONS_NOT_EXISTS = new ErrorCode( 2_032_000_619, " 同一团队同一时间段无法在别的竞赛参赛！");
    ErrorCode COUNTRY_NOT_EXISTS = new ErrorCode( 2_032_000_821, " 竞赛期间无法修改竞赛信息！");
    ErrorCode GROUP_NOT_EXISTS = new ErrorCode(1_032_000_111, "不存在分组数据！");
    ErrorCode GROUP_NOT_EXISTS111 = new ErrorCode(1_032_000_221, "分组不当，请检查评委和队伍的数量！");


}
