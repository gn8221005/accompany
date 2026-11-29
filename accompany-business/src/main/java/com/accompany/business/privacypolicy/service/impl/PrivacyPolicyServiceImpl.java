package com.accompany.business.privacypolicy.service.impl;

import com.accompany.business.privacypolicy.domain.dto.PrivacyPolicyDTO;
import com.accompany.business.privacypolicy.domain.dto.PrivacyPolicyQuery;
import com.accompany.business.privacypolicy.domain.entity.PrivacyPolicy;
import com.accompany.business.privacypolicy.domain.vo.PrivacyPolicyVO;
import com.accompany.business.privacypolicy.mapper.PrivacyPolicyMapper;
import com.accompany.business.privacypolicy.service.PrivacyPolicyService;
import com.accompany.common.exception.ServiceException;
import com.accompany.common.utils.StringUtils;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.springframework.stereotype.Service;

/**
 * 隐私政策服务实现
 *
 * @author accompany
 */
@Service
public class PrivacyPolicyServiceImpl extends ServiceImpl<PrivacyPolicyMapper, PrivacyPolicy>
        implements PrivacyPolicyService {

    @Override
    public IPage<PrivacyPolicyVO> page(PrivacyPolicyQuery query) {
        Page<PrivacyPolicy> page = new Page<>(query.getPageNum(), query.getPageSize());
        return lambdaQuery()
                .like(StringUtils.isNotBlank(query.getTitle()), PrivacyPolicy::getTitle,
                        StringUtils.trim(query.getTitle()))
                .eq(query.getBelongTo() != null, PrivacyPolicy::getBelongTo, query.getBelongTo())
                .eq(query.getProtocolType() != null, PrivacyPolicy::getProtocolType, query.getProtocolType())
                .ge(query.getBeginTime() != null, PrivacyPolicy::getCreateTime,
                        query.getBeginTime() == null ? null : query.getBeginTime().atStartOfDay())
                .lt(query.getEndTime() != null, PrivacyPolicy::getCreateTime,
                        query.getEndTime() == null ? null : query.getEndTime().plusDays(1).atStartOfDay())
                .orderByAsc(PrivacyPolicy::getBelongTo)
                .orderByAsc(PrivacyPolicy::getProtocolType)
                .orderByDesc(PrivacyPolicy::getCreateTime)
                .orderByDesc(PrivacyPolicy::getId)
                .page(page)
                .convert(PrivacyPolicyVO::from);
    }

    @Override
    public PrivacyPolicyVO get(Long id) {
        return PrivacyPolicyVO.from(getExisting(id));
    }

    @Override
    public void insert(PrivacyPolicyDTO dto) {
        checkTitle(dto.getTitle().trim(), dto.getBelongTo(), null);
        checkProtocol(dto.getBelongTo(), dto.getProtocolType(), null);
        LocalDateTime now = LocalDateTime.now();
        PrivacyPolicy policy = new PrivacyPolicy()
                .setTitle(dto.getTitle().trim())
                .setContent(dto.getContent())
                .setBelongTo(dto.getBelongTo())
                .setProtocolType(dto.getProtocolType())
                .setCreateTime(now)
                .setUpdateTime(now)
                .setDeleted(0);
        save(policy);
    }

    @Override
    public void update(Long id, PrivacyPolicyDTO dto) {
        getExisting(id);
        checkTitle(dto.getTitle().trim(), dto.getBelongTo(), id);
        checkProtocol(dto.getBelongTo(), dto.getProtocolType(), id);
        lambdaUpdate()
                .eq(PrivacyPolicy::getId, id)
                .set(PrivacyPolicy::getTitle, dto.getTitle().trim())
                .set(PrivacyPolicy::getContent, dto.getContent())
                .set(PrivacyPolicy::getBelongTo, dto.getBelongTo())
                .set(PrivacyPolicy::getProtocolType, dto.getProtocolType())
                .set(PrivacyPolicy::getUpdateTime, LocalDateTime.now())
                .update();
    }

    @Override
    public void remove(List<Long> ids) {
        Set<Long> uniqueIds = new LinkedHashSet<>(ids);
        List<PrivacyPolicy> policies = lambdaQuery().in(PrivacyPolicy::getId, uniqueIds).list();
        if (policies.size() != uniqueIds.size()) {
            throw new ServiceException("隐私政策不存在，无法删除");
        }
        removeByIds(uniqueIds);
    }

    private PrivacyPolicy getExisting(Long id) {
        PrivacyPolicy policy = getById(id);
        if (policy == null) {
            throw new ServiceException("隐私政策不存在");
        }
        return policy;
    }

    private void checkTitle(String title, Integer belongTo, Long excludeId) {
        boolean exists = lambdaQuery()
                .eq(PrivacyPolicy::getTitle, title)
                .eq(PrivacyPolicy::getBelongTo, belongTo)
                .ne(excludeId != null, PrivacyPolicy::getId, excludeId)
                .exists();
        if (exists) {
            throw new ServiceException("该标题在所属端中已存在");
        }
    }

    private void checkProtocol(Integer belongTo, Integer protocolType, Long excludeId) {
        boolean exists = lambdaQuery()
                .eq(PrivacyPolicy::getBelongTo, belongTo)
                .eq(PrivacyPolicy::getProtocolType, protocolType)
                .ne(excludeId != null, PrivacyPolicy::getId, excludeId)
                .exists();
        if (exists) {
            throw new ServiceException("该协议在所属端中已存在");
        }
    }
}
