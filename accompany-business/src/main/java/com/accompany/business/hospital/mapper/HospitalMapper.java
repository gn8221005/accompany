package com.accompany.business.hospital.mapper;

import com.accompany.business.hospital.domain.dto.HospitalQuery;
import com.accompany.business.hospital.domain.entity.Hospital;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Param;

/**
 * 医院 Mapper 接口
 *
 * @author accompany
 */
public interface HospitalMapper extends BaseMapper<Hospital> {

    IPage<Hospital> selectHospitalPage(IPage<Hospital> page, @Param("query") HospitalQuery query);
}
