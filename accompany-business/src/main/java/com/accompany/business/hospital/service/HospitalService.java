package com.accompany.business.hospital.service;

import com.accompany.business.hospital.domain.dto.HospitalDTO;
import com.accompany.business.hospital.domain.dto.HospitalQuery;
import com.accompany.business.hospital.domain.vo.HospitalVO;
import com.accompany.business.region.domain.vo.RegionCityVO;
import com.baomidou.mybatisplus.core.metadata.IPage;
import java.util.List;

/**
 * 医院管理服务
 *
 * @author accompany
 */
public interface HospitalService {

    IPage<HospitalVO> page(HospitalQuery query);

    HospitalVO get(Long id);

    List<RegionCityVO> cityOptions();

    void insert(HospitalDTO dto);

    void update(Long id, HospitalDTO dto);

    void remove(Long id);

    /**
     * 统计医院数量
     */
    long count();
}
