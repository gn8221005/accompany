package com.accompany.business.attendant.mapper;

import com.accompany.business.attendant.domain.dto.AttendantQuery;
import com.accompany.business.attendant.domain.entity.AccompanyingMedicalAttendant;
import com.accompany.common.core.domain.ScopedIdQuery;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Param;

/**
 * 陪诊师 Mapper 接口
 *
 * @author accompany
 */
public interface AccompanyingMedicalAttendantMapper extends BaseMapper<AccompanyingMedicalAttendant> {

    IPage<AccompanyingMedicalAttendant> selectAttendantPage(IPage<AccompanyingMedicalAttendant> page,
                                                            @Param("query") AttendantQuery query);

    AccompanyingMedicalAttendant selectAttendantById(@Param("query") ScopedIdQuery query);
}
