package com.accompany.business.home.service;

import com.accompany.business.home.domain.vo.DashboardStatisticsVO;

/**
 * 管理端首页统计服务
 *
 * @author accompany
 */
public interface HomeService {

    /**
     * 统计各类业务数量
     */
    DashboardStatisticsVO getTypeNumber();

    /**
     * 近 N 天每日订单数
     */
    DashboardStatisticsVO getOrderCount(Integer dateRange);

    /**
     * 近 N 天每日订单支付金额
     */
    DashboardStatisticsVO getOrderAmount(Integer dateRange);

    /**
     * 各订单状态数量
     */
    DashboardStatisticsVO getOrderStatusCount();
}
