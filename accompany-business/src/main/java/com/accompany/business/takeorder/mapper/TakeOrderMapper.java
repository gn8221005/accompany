package com.accompany.business.takeorder.mapper;

import com.accompany.business.takeorder.domain.dto.TakeOrderQuery;
import com.accompany.business.takeorder.domain.entity.TakeOrder;
import com.accompany.common.core.domain.ScopedIdQuery;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import java.util.List;
import org.apache.ibatis.annotations.Param;

/**
 * 接单 Mapper 接口
 *
 * @author accompany
 */
public interface TakeOrderMapper extends BaseMapper<TakeOrder> {

    IPage<TakeOrder> selectTakeOrderPage(IPage<TakeOrder> page,
                                         @Param("query") TakeOrderQuery query,
                                         @Param("orderIds") List<Long> orderIds,
                                         @Param("attendantIds") List<Long> attendantIds);

    TakeOrder selectTakeOrderById(@Param("query") ScopedIdQuery query);
}
