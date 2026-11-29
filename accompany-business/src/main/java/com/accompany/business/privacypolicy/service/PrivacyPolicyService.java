package com.accompany.business.privacypolicy.service;

import com.accompany.business.privacypolicy.domain.dto.PrivacyPolicyDTO;
import com.accompany.business.privacypolicy.domain.dto.PrivacyPolicyQuery;
import com.accompany.business.privacypolicy.domain.entity.PrivacyPolicy;
import com.accompany.business.privacypolicy.domain.vo.PrivacyPolicyVO;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * 隐私政策服务
 *
 * @author accompany
 */
public interface PrivacyPolicyService extends IService<PrivacyPolicy> {

    IPage<PrivacyPolicyVO> page(PrivacyPolicyQuery query);

    PrivacyPolicyVO get(Long id);

    void insert(PrivacyPolicyDTO dto);

    void update(Long id, PrivacyPolicyDTO dto);

    void remove(List<Long> ids);
}
