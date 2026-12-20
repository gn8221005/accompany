package com.accompany.business.accountinfo.service;

import com.accompany.business.accountinfo.domain.entity.AccountInfo;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 陪诊师账户服务
 *
 * @author accompany
 */
public interface AccountInfoService extends IService<AccountInfo> {

    /**
     * 陪诊师账户是否存在
     */
    boolean existsByAttendantId(Long attendantId);

    /**
     * 创建默认陪诊师账户
     */
    void insertDefault(Long attendantId);
}
