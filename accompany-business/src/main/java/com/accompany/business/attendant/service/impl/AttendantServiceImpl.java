package com.accompany.business.attendant.service.impl;

import com.accompany.business.attendant.domain.dto.AttendantDTO;
import com.accompany.business.attendant.domain.dto.AttendantQuery;
import com.accompany.business.attendant.domain.entity.AccompanyingMedicalAttendant;
import com.accompany.business.attendant.domain.enums.AttendantStatusEnum;
import com.accompany.business.attendant.domain.vo.AttendantDetailVO;
import com.accompany.business.attendant.domain.vo.AttendantVO;
import com.accompany.business.attendant.mapper.AccompanyingMedicalAttendantMapper;
import com.accompany.business.attendant.service.AttendantService;
import com.accompany.common.annotation.DataScope;
import com.accompany.common.core.domain.ScopedIdQuery;
import com.accompany.common.exception.ServiceException;
import com.accompany.common.utils.MaskUtils;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 陪诊师服务实现
 *
 * @author accompany
 */
@Service
@RequiredArgsConstructor
public class AttendantServiceImpl extends ServiceImpl<AccompanyingMedicalAttendantMapper, AccompanyingMedicalAttendant>
        implements AttendantService {

    private final AccompanyingMedicalAttendantMapper attendantMapper;

    @Override
    @DataScope(deptAlias = "a")
    public IPage<AttendantVO> page(AttendantQuery query) {
        Page<AccompanyingMedicalAttendant> page = new Page<>(query.getPageNum(), query.getPageSize());
        return attendantMapper.selectAttendantPage(page, query).convert(attendant -> {
            AttendantVO vo = AttendantVO.from(attendant);
            vo.setPhone(MaskUtils.phone(attendant.getPhone()));
            return vo;
        });
    }

    @Override
    @DataScope(deptAlias = "a")
    public AttendantDetailVO getDetail(ScopedIdQuery query) {
        return AttendantDetailVO.from(getScopedAttendant(query));
    }

    @Override
    @DataScope(deptAlias = "a")
    public AttendantDTO getUpdateInfo(ScopedIdQuery query) {
        AccompanyingMedicalAttendant attendant = getScopedAttendant(query);
        AttendantDTO dto = new AttendantDTO();
        dto.setAvatar(attendant.getAvatar());
        dto.setUsername(attendant.getUsername());
        return dto;
    }

    @Override
    @DataScope(deptAlias = "a")
    public void update(ScopedIdQuery query, AttendantDTO dto) {
        getScopedAttendant(query);
        if (lambdaQuery()
                .eq(AccompanyingMedicalAttendant::getUsername, dto.getUsername().trim())
                .ne(AccompanyingMedicalAttendant::getId, query.getId())
                .exists()) {
            throw new ServiceException("陪诊师用户名已存在");
        }
        lambdaUpdate()
                .eq(AccompanyingMedicalAttendant::getId, query.getId())
                .set(AccompanyingMedicalAttendant::getAvatar, dto.getAvatar())
                .set(AccompanyingMedicalAttendant::getUsername, dto.getUsername().trim())
                .set(AccompanyingMedicalAttendant::getUpdateTime, LocalDateTime.now())
                .update();
    }

    @Override
    @DataScope(deptAlias = "a")
    public void changeStatus(ScopedIdQuery query, AttendantStatusEnum status) {
        getScopedAttendant(query);
        if (status == null) {
            throw new ServiceException("账号状态不正确");
        }
        lambdaUpdate()
                .eq(AccompanyingMedicalAttendant::getId, query.getId())
                .set(AccompanyingMedicalAttendant::getStatus, status)
                .set(AccompanyingMedicalAttendant::getUpdateTime, LocalDateTime.now())
                .update();
    }

    @Override
    @DataScope(deptAlias = "a")
    public void remove(ScopedIdQuery query) {
        getScopedAttendant(query);
        removeById(query.getId());
    }

    @Override
    public List<Long> listIdsByRealName(String realName) {
        if (!StringUtils.hasText(realName)) {
            return Collections.emptyList();
        }
        return lambdaQuery()
                .select(AccompanyingMedicalAttendant::getId)
                .like(AccompanyingMedicalAttendant::getRealName, realName)
                .list()
                .stream()
                .map(AccompanyingMedicalAttendant::getId)
                .toList();
    }

    private AccompanyingMedicalAttendant getScopedAttendant(ScopedIdQuery query) {
        AccompanyingMedicalAttendant attendant = attendantMapper.selectAttendantById(query);
        if (attendant == null) {
            throw new ServiceException("陪诊师不存在");
        }
        return attendant;
    }
}
