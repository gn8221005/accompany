package com.accompany.business.attendantapply.service.impl;

import com.accompany.business.accountinfo.service.AccountInfoService;
import com.accompany.business.attendant.domain.entity.AccompanyingMedicalAttendant;
import com.accompany.business.attendant.domain.enums.CertificationStatusEnum;
import com.accompany.business.attendant.service.AttendantService;
import com.accompany.business.attendantapply.domain.dto.ApplicationQuery;
import com.accompany.business.attendantapply.domain.dto.ApplicationReviewDTO;
import com.accompany.business.attendantapply.domain.entity.ApplyAccompanyingMedicalAttendant;
import com.accompany.business.attendantapply.domain.enums.ApplyStatusEnum;
import com.accompany.business.attendantapply.domain.vo.ApplicationDetailVO;
import com.accompany.business.attendantapply.domain.vo.ApplicationVO;
import com.accompany.business.attendantapply.mapper.ApplyAccompanyingMedicalAttendantMapper;
import com.accompany.business.attendantapply.service.ApplicationService;
import com.accompany.common.annotation.DataScope;
import com.accompany.common.core.domain.ScopedIdQuery;
import com.accompany.common.exception.ServiceException;
import com.accompany.common.utils.MaskUtils;
import com.accompany.common.utils.SecurityUtils;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 陪诊师申请服务实现
 *
 * @author accompany
 */
@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl
        extends ServiceImpl<ApplyAccompanyingMedicalAttendantMapper, ApplyAccompanyingMedicalAttendant>
        implements ApplicationService {

    private final ApplyAccompanyingMedicalAttendantMapper applicationMapper;

    private final AttendantService attendantService;

    private final AccountInfoService accountInfoService;

    @Override
    @DataScope(deptAlias = "ap")
    public IPage<ApplicationVO> page(ApplicationQuery query) {
        Page<ApplyAccompanyingMedicalAttendant> page = new Page<>(query.getPageNum(), query.getPageSize());
        return applicationMapper.selectApplicationPage(page, query).convert(application -> {
            ApplicationVO vo = ApplicationVO.from(application);
            vo.setPhone(MaskUtils.phone(application.getPhone()));
            vo.setIdCard(MaskUtils.idCard(application.getIdCard()));
            return vo;
        });
    }

    @Override
    @DataScope(deptAlias = "ap")
    public ApplicationDetailVO getDetail(ScopedIdQuery query) {
        return ApplicationDetailVO.from(getScopedApplication(query));
    }

    @Override
    @DataScope(deptAlias = "ap")
    @Transactional(rollbackFor = Exception.class)
    public void review(ScopedIdQuery query, ApplicationReviewDTO dto) {
        ApplyAccompanyingMedicalAttendant application = getScopedApplication(query);
        if (dto.getStatus() != ApplyStatusEnum.APPROVED && dto.getStatus() != ApplyStatusEnum.REJECTED) {
            throw new ServiceException("审核状态不正确");
        }
        lambdaUpdate()
                .eq(ApplyAccompanyingMedicalAttendant::getId, query.getId())
                .set(ApplyAccompanyingMedicalAttendant::getStatus, dto.getStatus())
                .set(ApplyAccompanyingMedicalAttendant::getCheckOpinion, dto.getCheckOpinion().trim())
                .set(ApplyAccompanyingMedicalAttendant::getCheckUser, SecurityUtils.getUsername())
                .set(ApplyAccompanyingMedicalAttendant::getCheckTime, LocalDateTime.now())
                .set(ApplyAccompanyingMedicalAttendant::getUpdateTime, LocalDateTime.now())
                .update();

        Long attendantId = application.getAccompanyingMedicalAttendantId();
        if (dto.getStatus() == ApplyStatusEnum.APPROVED) {
            updateAttendantProfile(application);
            if (!accountInfoService.existsByAttendantId(attendantId)) {
                accountInfoService.insertDefault(attendantId);
            }
        } else if (attendantId != null) {
            attendantService.lambdaUpdate()
                    .eq(AccompanyingMedicalAttendant::getId, attendantId)
                    .set(AccompanyingMedicalAttendant::getCertificationStatus, CertificationStatusEnum.REJECTED)
                    .set(AccompanyingMedicalAttendant::getUpdateTime, LocalDateTime.now())
                    .update();
        }
    }

    private void updateAttendantProfile(ApplyAccompanyingMedicalAttendant application) {
        Long attendantId = application.getAccompanyingMedicalAttendantId();
        if (attendantId == null) {
            throw new ServiceException("申请未关联陪诊师");
        }
        attendantService.lambdaUpdate()
                .eq(AccompanyingMedicalAttendant::getId, attendantId)
                .set(AccompanyingMedicalAttendant::getAvatar, application.getAvatar())
                .set(AccompanyingMedicalAttendant::getSex, application.getSex())
                .set(AccompanyingMedicalAttendant::getAge, application.getAge())
                .set(AccompanyingMedicalAttendant::getPhone, application.getPhone())
                .set(AccompanyingMedicalAttendant::getIdCard, application.getIdCard())
                .set(AccompanyingMedicalAttendant::getRealName, application.getRealName())
                .set(application.getExperienceDesc() != null, AccompanyingMedicalAttendant::getExperienceDesc,
                        application.getExperienceDesc())
                .set(application.getHomeCityId() != null, AccompanyingMedicalAttendant::getHomeCityId,
                        application.getHomeCityId())
                .set(application.getHomeDistrictId() != null, AccompanyingMedicalAttendant::getHomeDistrictId,
                        application.getHomeDistrictId())
                .set(application.getHomeAddress() != null, AccompanyingMedicalAttendant::getHomeAddress,
                        application.getHomeAddress())
                .set(application.getHomeLongitude() != null, AccompanyingMedicalAttendant::getHomeLongitude,
                        application.getHomeLongitude())
                .set(application.getHomeLatitude() != null, AccompanyingMedicalAttendant::getHomeLatitude,
                        application.getHomeLatitude())
                .set(AccompanyingMedicalAttendant::getCertificationStatus, CertificationStatusEnum.APPROVED)
                .set(AccompanyingMedicalAttendant::getUpdateTime, LocalDateTime.now())
                .update();
    }

    private ApplyAccompanyingMedicalAttendant getScopedApplication(ScopedIdQuery query) {
        ApplyAccompanyingMedicalAttendant application = applicationMapper.selectApplicationById(query);
        if (application == null) {
            throw new ServiceException("陪诊师申请不存在");
        }
        return application;
    }
}
