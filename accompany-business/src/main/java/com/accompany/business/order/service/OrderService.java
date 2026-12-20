package com.accompany.business.order.service;

import com.accompany.business.order.domain.dto.OrderQuery;
import com.accompany.business.order.domain.entity.OrderRecord;
import com.accompany.business.order.domain.vo.OrderDetailVO;
import com.accompany.business.order.domain.vo.OrderVO;
import com.accompany.common.core.domain.ScopedIdQuery;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 订单服务
 *
 * @author accompany
 */
public interface OrderService extends IService<OrderRecord> {

    /**
     * 管理端订单分页
     */
    IPage<OrderVO> page(OrderQuery query);

    /**
     * 管理端订单详情
     */
    OrderDetailVO getDetail(ScopedIdQuery query);

    /**
     * 查询用户最近订单
     */
    List<OrderVO> listRecentByUserId(Long userId, int limit);

    /**
     * 按订单编号查询订单ID
     */
    List<Long> listIdsByOrderNo(String orderNo);

    /**
     * 按预约单ID查询订单ID
     */
    List<Long> listIdsByAppointmentIds(Collection<Long> appointmentIds);

    /**
     * 批量查询订单，key 为订单ID。
     */
    Map<Long, OrderRecord> mapByIds(Collection<Long> ids);
}
