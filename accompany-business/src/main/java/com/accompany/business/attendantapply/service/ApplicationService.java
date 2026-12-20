package com.accompany.business.attendantapply.service;

import com.accompany.business.attendantapply.domain.dto.ApplicationQuery;
import com.accompany.business.attendantapply.domain.dto.ApplicationReviewDTO;
import com.accompany.business.attendantapply.domain.entity.ApplyAccompanyingMedicalAttendant;
import com.accompany.business.attendantapply.domain.vo.ApplicationDetailVO;
import com.accompany.business.attendantapply.domain.vo.ApplicationVO;
import com.accompany.common.core.domain.ScopedIdQuery;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 陪诊师申请服务
 *
 * @author accompany
 */
public interface ApplicationService extends IService<ApplyAccompanyingMedicalAttendant> {

    /**
     * 管理端申请分页
     */
    IPage<ApplicationVO> page(ApplicationQuery query);

    /**
     * 管理端申请详情
     */
    ApplicationDetailVO getDetail(ScopedIdQuery query);

    /**
     * 审核申请
     */
    void review(ScopedIdQuery query, ApplicationReviewDTO dto);
}
