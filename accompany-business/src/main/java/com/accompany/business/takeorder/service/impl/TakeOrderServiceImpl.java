package com.accompany.business.takeorder.service.impl;

import com.accompany.business.appointment.domain.entity.Appointment;
import com.accompany.business.appointment.service.AppointmentService;
import com.accompany.business.attendant.domain.entity.AccompanyingMedicalAttendant;
import com.accompany.business.attendant.service.AttendantService;
import com.accompany.business.order.domain.entity.OrderRecord;
import com.accompany.business.order.service.OrderService;
import com.accompany.business.takeorder.domain.dto.TakeOrderQuery;
import com.accompany.business.takeorder.domain.entity.TakeOrder;
import com.accompany.business.takeorder.domain.vo.TakeOrderDetailVO;
import com.accompany.business.takeorder.domain.vo.TakeOrderVO;
import com.accompany.business.takeorder.mapper.TakeOrderMapper;
import com.accompany.business.takeorder.service.TakeOrderService;
import com.accompany.common.annotation.DataScope;
import com.accompany.common.core.domain.ScopedIdQuery;
import com.accompany.common.exception.ServiceException;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 接单服务实现
 *
 * @author accompany
 */
@Service
@RequiredArgsConstructor
public class TakeOrderServiceImpl extends ServiceImpl<TakeOrderMapper, TakeOrder>
        implements TakeOrderService {

    private final TakeOrderMapper takeOrderMapper;

    private final OrderService orderService;

    private final AppointmentService appointmentService;

    private final AttendantService attendantService;

    @Override
    @DataScope(deptAlias = "t")
    public IPage<TakeOrderVO> page(TakeOrderQuery query) {
        boolean hasNameFilter = StringUtils.hasText(query.getOrderNo())
                || StringUtils.hasText(query.getItemHospitalName())
                || StringUtils.hasText(query.getItemPatientName());
        List<Long> orderIds = null;
        if (hasNameFilter) {
            Set<Long> candidate = null;
            if (StringUtils.hasText(query.getOrderNo())) {
                candidate = new HashSet<>(orderService.listIdsByOrderNo(query.getOrderNo()));
            }
            if (StringUtils.hasText(query.getItemHospitalName()) || StringUtils.hasText(query.getItemPatientName())) {
                List<Long> appointmentIds = appointmentService.listIdsByNames(
                        query.getItemHospitalName(), query.getItemPatientName());
                if (appointmentIds.isEmpty()) {
                    return emptyPage(query);
                }
                List<Long> appointmentOrderIds = orderService.listIdsByAppointmentIds(appointmentIds);
                if (appointmentOrderIds.isEmpty()) {
                    return emptyPage(query);
                }
                if (candidate == null) {
                    candidate = new HashSet<>(appointmentOrderIds);
                } else {
                    candidate.retainAll(appointmentOrderIds);
                }
            }
            if (candidate == null || candidate.isEmpty()) {
                return emptyPage(query);
            }
            orderIds = new ArrayList<>(candidate);
        }

        List<Long> attendantIds = null;
        if (StringUtils.hasText(query.getAttendantName())) {
            attendantIds = attendantService.listIdsByRealName(query.getAttendantName());
            if (attendantIds.isEmpty()) {
                return emptyPage(query);
            }
        }

        Page<TakeOrder> page = new Page<>(query.getPageNum(), query.getPageSize());
        IPage<TakeOrder> recordPage = takeOrderMapper.selectTakeOrderPage(page, query, orderIds, attendantIds);
        List<TakeOrder> records = recordPage.getRecords();
        Map<Long, OrderRecord> orderMap = orderService.mapByIds(
                records.stream().map(TakeOrder::getOrderId).toList());
        Map<Long, Appointment> appointmentMap = appointmentService.mapByIds(
                orderMap.values().stream().map(OrderRecord::getAppointmentId).toList());
        Map<Long, AccompanyingMedicalAttendant> attendantMap = mapAttendants(
                records.stream().map(TakeOrder::getAccompanyingMedicalAttendantId).toList());
        Page<TakeOrderVO> voPage = new Page<>(recordPage.getCurrent(), recordPage.getSize(), recordPage.getTotal());
        voPage.setRecords(records.stream()
                .map(takeOrder -> toVO(takeOrder,
                        orderMap.get(takeOrder.getOrderId()),
                        appointmentMap.get(orderIdOf(orderMap, takeOrder)),
                        attendantMap.get(takeOrder.getAccompanyingMedicalAttendantId())))
                .toList());
        return voPage;
    }

    @Override
    @DataScope(deptAlias = "t")
    public TakeOrderDetailVO getDetail(ScopedIdQuery query) {
        TakeOrder takeOrder = takeOrderMapper.selectTakeOrderById(query);
        if (takeOrder == null) {
            throw new ServiceException("接单记录不存在");
        }
        OrderRecord order = orderService.getById(takeOrder.getOrderId());
        Appointment appointment = order == null ? null : appointmentService.getById(order.getAppointmentId());
        return toDetailVO(takeOrder, order, appointment);
    }

    @Override
    public List<TakeOrderVO> listRecentByAttendantId(Long attendantId, int limit) {
        List<TakeOrder> records = lambdaQuery()
                .eq(TakeOrder::getAccompanyingMedicalAttendantId, attendantId)
                .orderByDesc(TakeOrder::getCreateTime)
                .page(new Page<>(1, limit))
                .getRecords();
        Map<Long, OrderRecord> orderMap = orderService.mapByIds(
                records.stream().map(TakeOrder::getOrderId).toList());
        Map<Long, Appointment> appointmentMap = appointmentService.mapByIds(
                orderMap.values().stream().map(OrderRecord::getAppointmentId).toList());
        Map<Long, AccompanyingMedicalAttendant> attendantMap = mapAttendants(
                records.stream().map(TakeOrder::getAccompanyingMedicalAttendantId).toList());
        return records.stream()
                .map(takeOrder -> toVO(takeOrder,
                        orderMap.get(takeOrder.getOrderId()),
                        appointmentMap.get(orderIdOf(orderMap, takeOrder)),
                        attendantMap.get(takeOrder.getAccompanyingMedicalAttendantId())))
                .toList();
    }

    private Page<TakeOrderVO> emptyPage(TakeOrderQuery query) {
        return new Page<>(query.getPageNum(), query.getPageSize());
    }

    private Map<Long, AccompanyingMedicalAttendant> mapAttendants(Collection<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return Collections.emptyMap();
        }
        return attendantService.listByIds(ids).stream()
                .collect(Collectors.toMap(AccompanyingMedicalAttendant::getId, Function.identity()));
    }

    private Long orderIdOf(Map<Long, OrderRecord> orderMap, TakeOrder takeOrder) {
        OrderRecord order = orderMap.get(takeOrder.getOrderId());
        return order == null ? null : order.getAppointmentId();
    }

    private TakeOrderVO toVO(TakeOrder takeOrder, OrderRecord order, Appointment appointment,
                             AccompanyingMedicalAttendant attendant) {
        TakeOrderVO vo = TakeOrderVO.from(takeOrder);
        if (order != null) {
            vo.setOrderNo(order.getOrderNo());
        }
        if (appointment != null) {
            vo.setItemHospitalName(appointment.getItemHospitalName());
            vo.setItemName(appointment.getItemName());
            vo.setItemPatientName(appointment.getItemPatientName());
        }
        if (attendant != null) {
            vo.setAttendantName(attendant.getRealName());
        }
        return vo;
    }

    private TakeOrderDetailVO toDetailVO(TakeOrder takeOrder, OrderRecord order, Appointment appointment) {
        TakeOrderDetailVO vo = new TakeOrderDetailVO();
        vo.setStatus(takeOrder.getStatus());
        vo.setStartTime(takeOrder.getStartTime());
        vo.setEndTime(takeOrder.getEndTime());
        vo.setExpectedIncome(takeOrder.getExpectedIncome());
        if (order != null) {
            vo.setOrderNo(order.getOrderNo());
            vo.setCreateTime(order.getCreateTime());
            vo.setRemark(order.getRemark());
            vo.setTotalAmount(order.getTotalAmount());
            vo.setPayAmount(order.getPayAmount());
            vo.setPayTime(order.getPayTime());
        }
        if (appointment != null) {
            vo.setConcatPhone(appointment.getPhone());
            vo.setItemName(appointment.getItemName());
            vo.setItemHospitalName(appointment.getItemHospitalName());
            vo.setServiceTime(appointment.getServiceTime());
            vo.setItemPatientName(appointment.getItemPatientName());
            vo.setItemPatientPhone(appointment.getItemPatientPhone());
            vo.setDemand(appointment.getDemand());
        }
        return vo;
    }
}
