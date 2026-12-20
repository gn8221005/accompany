package com.accompany.business.hospital.service.impl;

import com.accompany.business.hospital.domain.dto.HospitalDTO;
import com.accompany.business.hospital.domain.dto.HospitalQuery;
import com.accompany.business.hospital.domain.entity.Hospital;
import com.accompany.business.hospital.domain.vo.HospitalVO;
import com.accompany.business.hospital.mapper.HospitalMapper;
import com.accompany.business.hospital.service.HospitalService;
import com.accompany.business.region.domain.dto.RegionCityQuery;
import com.accompany.business.region.domain.vo.RegionCityVO;
import com.accompany.business.region.domain.vo.RegionVO;
import com.accompany.business.region.service.RegionService;
import com.accompany.common.annotation.DataScope;
import com.accompany.common.exception.ServiceException;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 医院管理服务实现
 *
 * @author accompany
 */
@Service
@RequiredArgsConstructor
public class HospitalServiceImpl extends ServiceImpl<HospitalMapper, Hospital>
        implements HospitalService {

    private final HospitalMapper hospitalMapper;

    private final RegionService regionService;

    @Override
    @DataScope(deptAlias = "h")
    public IPage<HospitalVO> page(HospitalQuery query) {
        Page<Hospital> page = new Page<>(query.getPageNum(), query.getPageSize());
        return hospitalMapper.selectHospitalPage(page, query).convert(HospitalVO::from);
    }

    @Override
    public HospitalVO get(Long id) {
        Hospital hospital = getById(id);
        return hospital == null ? null : HospitalVO.from(hospital);
    }

    @Override
    public List<RegionCityVO> cityOptions() {
        return regionService.cityOptions(new RegionCityQuery());
    }

    @Override
    public void insert(HospitalDTO dto) {
        RegionVO city = getCity(dto.getCityId());
        LocalDateTime now = LocalDateTime.now();
        Hospital hospital = new Hospital()
                .setAvatar(dto.getAvatar())
                .setName(dto.getName().trim())
                .setLevel(dto.getLevel())
                .setType(dto.getType())
                .setIntroduction(dto.getIntroduction())
                .setAddress(dto.getAddress().trim())
                .setLongitude(dto.getLongitude())
                .setLatitude(dto.getLatitude())
                .setCityId(dto.getCityId())
                .setDeptId(city.getDeptId())
                .setCreateTime(now)
                .setUpdateTime(now)
                .setDeleted(0);
        save(hospital);
    }

    @Override
    public void update(Long id, HospitalDTO dto) {
        RegionVO city = getCity(dto.getCityId());
        lambdaUpdate()
                .eq(Hospital::getId, id)
                .set(Hospital::getAvatar, dto.getAvatar())
                .set(Hospital::getName, dto.getName().trim())
                .set(Hospital::getLevel, dto.getLevel())
                .set(Hospital::getType, dto.getType())
                .set(Hospital::getIntroduction, dto.getIntroduction())
                .set(Hospital::getAddress, dto.getAddress().trim())
                .set(Hospital::getLongitude, dto.getLongitude())
                .set(Hospital::getLatitude, dto.getLatitude())
                .set(Hospital::getCityId, dto.getCityId())
                .set(Hospital::getDeptId, city.getDeptId())
                .set(Hospital::getUpdateTime, LocalDateTime.now())
                .update();
    }

    @Override
    public void remove(Long id) {
        removeById(id);
    }

    @Override
    public long count() {
        return lambdaQuery().count();
    }

    private RegionVO getCity(Long cityId) {
        RegionVO city = regionService.get(cityId);
        if (city == null) {
            throw new ServiceException("城市不存在");
        }
        return city;
    }
}
