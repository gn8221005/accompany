package com.accompany.business.order.service.impl;

import com.accompany.business.appointment.domain.entity.Appointment;
import com.accompany.business.appointment.service.AppointmentService;
import com.accompany.business.order.domain.dto.OrderQuery;
import com.accompany.business.order.domain.entity.OrderRecord;
import com.accompany.business.order.domain.vo.OrderDetailVO;
import com.accompany.business.order.domain.vo.OrderVO;
import com.accompany.business.order.mapper.OrderRecordMapper;
import com.accompany.business.order.service.OrderService;
import com.accompany.common.annotation.DataScope;
import com.accompany.common.core.domain.ScopedIdQuery;
import com.accompany.common.exception.ServiceException;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 订单服务实现
 *
 * @author accompany
 */
@Service
@RequiredArgsConstructor
public class OrderServiceImpl extends ServiceImpl<OrderRecordMapper, OrderRecord>
        implements OrderService {

    private final OrderRecordMapper orderRecordMapper;

    private final AppointmentService appointmentService;

    @Override
    @DataScope(deptAlias = "o")
    public IPage<OrderVO> page(OrderQuery query) {
        List<Long> appointmentIds = null;
        if (StringUtils.hasText(query.getItemHospitalName()) || StringUtils.hasText(query.getItemPatientName())) {
            appointmentIds = appointmentService.listIdsByNames(query.getItemHospitalName(), query.getItemPatientName());
            if (appointmentIds.isEmpty()) {
                return new Page<>(query.getPageNum(), query.getPageSize());
            }
        }
        Page<OrderRecord> page = new Page<>(query.getPageNum(), query.getPageSize());
        IPage<OrderRecord> recordPage = orderRecordMapper.selectOrderPage(page, query, appointmentIds);
        Map<Long, Appointment> appointmentMap = appointmentService.mapByIds(
                recordPage.getRecords().stream().map(OrderRecord::getAppointmentId).toList());
        Page<OrderVO> voPage = new Page<>(recordPage.getCurrent(), recordPage.getSize(), recordPage.getTotal());
        voPage.setRecords(recordPage.getRecords().stream()
                .map(order -> toVO(order, appointmentMap.get(order.getAppointmentId())))
                .toList());
        return voPage;
    }

    @Override
    @DataScope(deptAlias = "o")
    public OrderDetailVO getDetail(ScopedIdQuery query) {
        OrderRecord order = orderRecordMapper.selectOrderById(query);
        if (order == null) {
            throw new ServiceException("订单不存在");
        }
        Appointment appointment = appointmentService.getById(order.getAppointmentId());
        return toDetailVO(order, appointment);
    }

    @Override
    public List<OrderVO> listRecentByUserId(Long userId, int limit) {
        List<OrderRecord> orders = page(new Page<>(1, limit), lambdaQuery()
                .eq(OrderRecord::getUserId, userId)
                .orderByDesc(OrderRecord::getCreateTime)
                .getWrapper()).getRecords();
        Map<Long, Appointment> appointmentMap = appointmentService.mapByIds(
                orders.stream().map(OrderRecord::getAppointmentId).toList());
        return orders.stream()
                .map(order -> toVO(order, appointmentMap.get(order.getAppointmentId())))
                .toList();
    }

    @Override
    public List<Long> listIdsByOrderNo(String orderNo) {
        if (!StringUtils.hasText(orderNo)) {
            return Collections.emptyList();
        }
        return lambdaQuery()
                .select(OrderRecord::getId)
                .like(OrderRecord::getOrderNo, orderNo)
                .list()
                .stream()
                .map(OrderRecord::getId)
                .toList();
    }

    @Override
    public List<Long> listIdsByAppointmentIds(Collection<Long> appointmentIds) {
        if (appointmentIds == null || appointmentIds.isEmpty()) {
            return Collections.emptyList();
        }
        return lambdaQuery()
                .select(OrderRecord::getId)
                .in(OrderRecord::getAppointmentId, appointmentIds)
                .list()
                .stream()
                .map(OrderRecord::getId)
                .toList();
    }

    @Override
    public Map<Long, OrderRecord> mapByIds(Collection<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return Collections.emptyMap();
        }
        return listByIds(ids).stream()
                .collect(Collectors.toMap(OrderRecord::getId, Function.identity()));
    }

    private OrderVO toVO(OrderRecord order, Appointment appointment) {
        OrderVO vo = OrderVO.from(order);
        if (appointment != null) {
            vo.setItemHospitalName(appointment.getItemHospitalName());
            vo.setItemName(appointment.getItemName());
            vo.setItemPatientName(appointment.getItemPatientName());
            vo.setItemRelation(appointment.getItemRelation());
        }
        return vo;
    }

    private OrderDetailVO toDetailVO(OrderRecord order, Appointment appointment) {
        OrderDetailVO vo = new OrderDetailVO();
        vo.setOrderNo(order.getOrderNo());
        vo.setOrderStatus(order.getOrderStatus());
        vo.setCreateTime(order.getCreateTime());
        vo.setExpectedIncome(order.getExpectedIncome());
        vo.setRemark(order.getRemark());
        vo.setProductPrice(order.getProductPrice());
        vo.setProductQuantity(order.getProductQuantity());
        vo.setTotalAmount(order.getTotalAmount());
        vo.setPayAmount(order.getPayAmount());
        vo.setPayTime(order.getPayTime());
        vo.setRefundTime(order.getRefundTime());
        vo.setRefundAmount(order.getRefundAmount());
        if (appointment != null) {
            vo.setServiceTime(appointment.getServiceTime());
            vo.setConcatPhone(appointment.getPhone());
            vo.setItemName(appointment.getItemName());
            vo.setItemDescription(appointment.getItemDescription());
            vo.setItemServiceContent(appointment.getItemServiceContent());
            vo.setItemHospitalName(appointment.getItemHospitalName());
            vo.setDepartmentName(appointment.getDepartmentName());
            vo.setItemPatientName(appointment.getItemPatientName());
            vo.setItemPatientPhone(appointment.getItemPatientPhone());
            vo.setDemand(appointment.getDemand());
        }
        return vo;
    }
}
