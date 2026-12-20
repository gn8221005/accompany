package com.accompany.business.accountinfo.service.impl;

import com.accompany.business.accountinfo.domain.entity.AccountInfo;
import com.accompany.business.accountinfo.mapper.AccountInfoMapper;
import com.accompany.business.accountinfo.service.AccountInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 陪诊师账户服务实现
 *
 * @author accompany
 */
@Service
@RequiredArgsConstructor
public class AccountInfoServiceImpl extends ServiceImpl<AccountInfoMapper, AccountInfo>
        implements AccountInfoService {

    @Override
    public boolean existsByAttendantId(Long attendantId) {
        return lambdaQuery()
                .eq(AccountInfo::getAccompanyingMedicalAttendantId, attendantId)
                .exists();
    }

    @Override
    public void insertDefault(Long attendantId) {
        LocalDateTime now = LocalDateTime.now();
        save(new AccountInfo()
                .setAccompanyingMedicalAttendantId(attendantId)
                .setIncomeTotal(0)
                .setWithdrawableBalance(0)
                .setWithdrawnBalance(0)
                .setWithdrawFee(10)
                .setCreateTime(now)
                .setUpdateTime(now)
                .setDeleted(0));
    }
}
