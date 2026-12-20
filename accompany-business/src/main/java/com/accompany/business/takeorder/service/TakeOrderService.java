package com.accompany.business.takeorder.service;

import com.accompany.business.takeorder.domain.dto.TakeOrderQuery;
import com.accompany.business.takeorder.domain.entity.TakeOrder;
import com.accompany.business.takeorder.domain.vo.TakeOrderDetailVO;
import com.accompany.business.takeorder.domain.vo.TakeOrderVO;
import com.accompany.common.core.domain.ScopedIdQuery;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * 接单服务
 *
 * @author accompany
 */
public interface TakeOrderService extends IService<TakeOrder> {

    /**
     * 管理端接单分页
     */
    IPage<TakeOrderVO> page(TakeOrderQuery query);

    /**
     * 管理端接单详情
     */
    TakeOrderDetailVO getDetail(ScopedIdQuery query);

    /**
     * 查询陪诊师最近接单
     */
    List<TakeOrderVO> listRecentByAttendantId(Long attendantId, int limit);
}
