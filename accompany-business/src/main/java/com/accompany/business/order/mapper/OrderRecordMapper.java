package com.accompany.business.order.mapper;

import com.accompany.business.order.domain.dto.OrderQuery;
import com.accompany.business.order.domain.entity.OrderRecord;
import com.accompany.common.core.domain.ScopedIdQuery;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import java.util.List;
import org.apache.ibatis.annotations.Param;

/**
 * 订单 Mapper 接口
 *
 * @author accompany
 */
public interface OrderRecordMapper extends BaseMapper<OrderRecord> {

    IPage<OrderRecord> selectOrderPage(IPage<OrderRecord> page,
                                       @Param("query") OrderQuery query,
                                       @Param("appointmentIds") List<Long> appointmentIds);

    OrderRecord selectOrderById(@Param("query") ScopedIdQuery query);
}
