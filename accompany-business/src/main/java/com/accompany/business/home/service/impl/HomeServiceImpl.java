package com.accompany.business.home.service.impl;

import com.accompany.business.attendant.service.AttendantService;
import com.accompany.business.attendantapply.domain.entity.ApplyAccompanyingMedicalAttendant;
import com.accompany.business.attendantapply.domain.enums.ApplyStatusEnum;
import com.accompany.business.attendantapply.service.ApplicationService;
import com.accompany.business.home.domain.vo.DashboardStatisticsVO;
import com.accompany.business.home.service.HomeService;
import com.accompany.business.hospital.service.HospitalService;
import com.accompany.business.item.service.ItemService;
import com.accompany.business.order.domain.entity.OrderRecord;
import com.accompany.business.order.domain.enums.OrderStatusEnum;
import com.accompany.business.order.service.OrderService;
import com.accompany.business.platformuser.service.PlatformUserService;
import com.accompany.business.withdraw.domain.entity.WithdrawApply;
import com.accompany.business.withdraw.domain.enums.WithdrawStatusEnum;
import com.accompany.business.withdraw.service.WithdrawService;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 管理端首页统计服务实现
 *
 * @author accompany
 */
@Service
@RequiredArgsConstructor
public class HomeServiceImpl implements HomeService {

    private final OrderService orderService;

    private final HospitalService hospitalService;

    private final ItemService itemService;

    private final PlatformUserService platformUserService;

    private final ApplicationService applicationService;

    private final AttendantService attendantService;

    private final WithdrawService withdrawService;

    @Override
    public DashboardStatisticsVO getTypeNumber() {
        long pendingApplyCount = applicationService.lambdaQuery()
                .eq(ApplyAccompanyingMedicalAttendant::getStatus, ApplyStatusEnum.PENDING)
                .count();
        long pendingWithdrawCount = withdrawService.lambdaQuery()
                .eq(WithdrawApply::getStatus, WithdrawStatusEnum.PROCESSING)
                .count();
        return DashboardStatisticsVO.builder()
                .totalOrderCount(orderService.count())
                .pendingApplyCount(pendingApplyCount)
                .totalAttendantCount(attendantService.count())
                .totalPlatformUserCount(platformUserService.count())
                .totalHospitalCount(hospitalService.count())
                .totalItemCount(itemService.count())
                .pendingWithdrawCount(pendingWithdrawCount)
                .build();
    }

    @Override
    public DashboardStatisticsVO getOrderCount(Integer dateRange) {
        int days = normalizeRange(dateRange);
        LocalDate today = LocalDate.now();
        LocalDate start = today.minusDays(days - 1L);
        List<OrderRecord> orders = orderService.lambdaQuery()
                .select(OrderRecord::getCreateTime)
                .ge(OrderRecord::getCreateTime, start.atStartOfDay())
                .le(OrderRecord::getCreateTime, today.atTime(LocalTime.MAX))
                .list();
        Map<LocalDate, Long> countMap = orders.stream()
                .filter(order -> order.getCreateTime() != null)
                .collect(Collectors.groupingBy(
                        order -> order.getCreateTime().toLocalDate(),
                        Collectors.counting()));
        List<String> dateList = new ArrayList<>(days);
        List<Long> countList = new ArrayList<>(days);
        for (int i = days - 1; i >= 0; i--) {
            LocalDate date = today.minusDays(i);
            dateList.add(formatLabel(date));
            countList.add(countMap.getOrDefault(date, 0L));
        }
        return DashboardStatisticsVO.builder()
                .dateList(dateList)
                .recentOrderCountList(countList)
                .build();
    }

    @Override
    public DashboardStatisticsVO getOrderAmount(Integer dateRange) {
        int days = normalizeRange(dateRange);
        LocalDate today = LocalDate.now();
        LocalDate start = today.minusDays(days - 1L);
        List<OrderRecord> orders = orderService.lambdaQuery()
                .select(OrderRecord::getCreateTime, OrderRecord::getPayAmount)
                .ge(OrderRecord::getCreateTime, start.atStartOfDay())
                .le(OrderRecord::getCreateTime, today.atTime(LocalTime.MAX))
                .list();
        Map<LocalDate, Long> amountMap = new HashMap<>();
        for (OrderRecord order : orders) {
            if (order.getCreateTime() == null) {
                continue;
            }
            long amount = order.getPayAmount() == null ? 0L : order.getPayAmount();
            amountMap.merge(order.getCreateTime().toLocalDate(), amount, Long::sum);
        }
        List<String> dateList = new ArrayList<>(days);
        List<Long> amountList = new ArrayList<>(days);
        for (int i = days - 1; i >= 0; i--) {
            LocalDate date = today.minusDays(i);
            dateList.add(formatLabel(date));
            amountList.add(amountMap.getOrDefault(date, 0L));
        }
        return DashboardStatisticsVO.builder()
                .dateList(dateList)
                .recentOrderAmountList(amountList)
                .build();
    }

    @Override
    public DashboardStatisticsVO getOrderStatusCount() {
        Map<Integer, Long> statusCountMap = new LinkedHashMap<>();
        for (OrderStatusEnum status : OrderStatusEnum.values()) {
            statusCountMap.put(status.getCode(), 0L);
        }
        List<OrderRecord> orders = orderService.lambdaQuery()
                .select(OrderRecord::getOrderStatus)
                .list();
        for (OrderRecord order : orders) {
            if (order.getOrderStatus() != null) {
                statusCountMap.merge(order.getOrderStatus().getCode(), 1L, Long::sum);
            }
        }
        return DashboardStatisticsVO.builder()
                .orderStatusCountMap(statusCountMap)
                .build();
    }

    private int normalizeRange(Integer dateRange) {
        if (dateRange == null || dateRange <= 0) {
            return 7;
        }
        return Math.min(dateRange, 90);
    }

    private String formatLabel(LocalDate date) {
        return date.getMonthValue() + "-" + date.getDayOfMonth();
    }
}
