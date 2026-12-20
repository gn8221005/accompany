package com.accompany.business.withdraw.service.impl;

import com.accompany.business.attendant.domain.entity.AccompanyingMedicalAttendant;
import com.accompany.business.attendant.service.AttendantService;
import com.accompany.business.withdraw.domain.dto.WithdrawQuery;
import com.accompany.business.withdraw.domain.dto.WithdrawReviewDTO;
import com.accompany.business.withdraw.domain.entity.WithdrawApply;
import com.accompany.business.withdraw.domain.enums.WithdrawStatusEnum;
import com.accompany.business.withdraw.domain.vo.WithdrawVO;
import com.accompany.business.withdraw.mapper.WithdrawApplyMapper;
import com.accompany.business.withdraw.service.WithdrawService;
import com.accompany.common.annotation.DataScope;
import com.accompany.common.core.domain.ScopedIdQuery;
import com.accompany.common.exception.ServiceException;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.time.LocalDateTime;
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
 * 提现服务实现
 *
 * @author accompany
 */
@Service
@RequiredArgsConstructor
public class WithdrawServiceImpl extends ServiceImpl<WithdrawApplyMapper, WithdrawApply>
        implements WithdrawService {

    private final WithdrawApplyMapper withdrawApplyMapper;

    private final AttendantService attendantService;

    @Override
    @DataScope(deptAlias = "w")
    public IPage<WithdrawVO> page(WithdrawQuery query) {
        List<Long> attendantIds = null;
        if (StringUtils.hasText(query.getAttendantName())) {
            attendantIds = attendantService.listIdsByRealName(query.getAttendantName());
            if (attendantIds.isEmpty()) {
                return new Page<>(query.getPageNum(), query.getPageSize());
            }
        }
        Page<WithdrawApply> page = new Page<>(query.getPageNum(), query.getPageSize());
        IPage<WithdrawApply> recordPage = withdrawApplyMapper.selectWithdrawPage(page, query, attendantIds);
        Map<Long, AccompanyingMedicalAttendant> attendantMap = mapAttendants(
                recordPage.getRecords().stream().map(WithdrawApply::getAccompanyingMedicalAttendantId).toList());
        Page<WithdrawVO> voPage = new Page<>(recordPage.getCurrent(), recordPage.getSize(), recordPage.getTotal());
        voPage.setRecords(recordPage.getRecords().stream()
                .map(withdraw -> toVO(withdraw, attendantMap.get(withdraw.getAccompanyingMedicalAttendantId())))
                .toList());
        return voPage;
    }

    @Override
    @DataScope(deptAlias = "w")
    public WithdrawVO getDetail(ScopedIdQuery query) {
        WithdrawApply withdraw = withdrawApplyMapper.selectWithdrawById(query);
        if (withdraw == null) {
            throw new ServiceException("提现申请不存在");
        }
        return toVO(withdraw, attendantService.getById(withdraw.getAccompanyingMedicalAttendantId()));
    }

    @Override
    @DataScope(deptAlias = "w")
    public void review(ScopedIdQuery query, WithdrawReviewDTO dto) {
        WithdrawApply withdraw = withdrawApplyMapper.selectWithdrawById(query);
        if (withdraw == null) {
            throw new ServiceException("提现申请不存在");
        }
        if (dto.getStatus() != WithdrawStatusEnum.SUCCESS && dto.getStatus() != WithdrawStatusEnum.FAILED) {
            throw new ServiceException("提现状态不正确");
        }
        lambdaUpdate()
                .eq(WithdrawApply::getId, query.getId())
                .set(WithdrawApply::getStatus, dto.getStatus())
                .set(WithdrawApply::getResult, dto.getResult().trim())
                .set(WithdrawApply::getUpdateTime, LocalDateTime.now())
                .update();
    }

    private Map<Long, AccompanyingMedicalAttendant> mapAttendants(Collection<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return Collections.emptyMap();
        }
        return attendantService.listByIds(ids).stream()
                .collect(Collectors.toMap(AccompanyingMedicalAttendant::getId, Function.identity()));
    }

    private WithdrawVO toVO(WithdrawApply withdraw, AccompanyingMedicalAttendant attendant) {
        WithdrawVO vo = new WithdrawVO();
        vo.setId(withdraw.getId());
        vo.setAmount(withdraw.getAmount());
        vo.setWithdrawFee(withdraw.getWithdrawFee());
        vo.setStatus(withdraw.getStatus());
        vo.setResult(withdraw.getResult());
        vo.setCreateTime(withdraw.getCreateTime());
        if (attendant != null) {
            vo.setAttendantName(attendant.getRealName());
            vo.setAttendantAvatar(attendant.getAvatar());
        }
        return vo;
    }
}
