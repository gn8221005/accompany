package com.accompany.business.withdraw.service;

import com.accompany.business.withdraw.domain.dto.WithdrawQuery;
import com.accompany.business.withdraw.domain.dto.WithdrawReviewDTO;
import com.accompany.business.withdraw.domain.entity.WithdrawApply;
import com.accompany.business.withdraw.domain.vo.WithdrawVO;
import com.accompany.common.core.domain.ScopedIdQuery;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 提现服务
 *
 * @author accompany
 */
public interface WithdrawService extends IService<WithdrawApply> {

    /**
     * 管理端提现分页
     */
    IPage<WithdrawVO> page(WithdrawQuery query);

    /**
     * 管理端提现详情
     */
    WithdrawVO getDetail(ScopedIdQuery query);

    /**
     * 审核提现申请
     */
    void review(ScopedIdQuery query, WithdrawReviewDTO dto);
}
