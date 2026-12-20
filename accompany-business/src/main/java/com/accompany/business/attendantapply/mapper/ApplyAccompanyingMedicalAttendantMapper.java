package com.accompany.business.attendantapply.mapper;

import com.accompany.business.attendantapply.domain.dto.ApplicationQuery;
import com.accompany.business.attendantapply.domain.entity.ApplyAccompanyingMedicalAttendant;
import com.accompany.common.core.domain.ScopedIdQuery;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Param;

/**
 * 陪诊师申请 Mapper 接口
 *
 * @author accompany
 */
public interface ApplyAccompanyingMedicalAttendantMapper
        extends BaseMapper<ApplyAccompanyingMedicalAttendant> {

    IPage<ApplyAccompanyingMedicalAttendant> selectApplicationPage(
            IPage<ApplyAccompanyingMedicalAttendant> page,
            @Param("query") ApplicationQuery query);

    ApplyAccompanyingMedicalAttendant selectApplicationById(@Param("query") ScopedIdQuery query);
}
