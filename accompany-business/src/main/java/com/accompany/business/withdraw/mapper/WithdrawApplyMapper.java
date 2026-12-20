package com.accompany.business.withdraw.mapper;

import com.accompany.business.withdraw.domain.dto.WithdrawQuery;
import com.accompany.business.withdraw.domain.entity.WithdrawApply;
import com.accompany.common.core.domain.ScopedIdQuery;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import java.util.List;
import org.apache.ibatis.annotations.Param;

/**
 * 提现 Mapper 接口
 *
 * @author accompany
 */
public interface WithdrawApplyMapper extends BaseMapper<WithdrawApply> {

    IPage<WithdrawApply> selectWithdrawPage(IPage<WithdrawApply> page,
                                            @Param("query") WithdrawQuery query,
                                            @Param("attendantIds") List<Long> attendantIds);

    WithdrawApply selectWithdrawById(@Param("query") ScopedIdQuery query);
}
