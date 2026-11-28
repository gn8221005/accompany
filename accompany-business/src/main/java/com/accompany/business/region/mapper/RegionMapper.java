package com.accompany.business.region.mapper;

import com.accompany.business.region.domain.dto.RegionCityQuery;
import com.accompany.business.region.domain.dto.RegionQuery;
import com.accompany.business.region.domain.entity.Region;
import com.accompany.business.region.domain.vo.RegionCityVO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;

/**
 * 行政区域 Mapper
 *
 * @author gn
 * @since 2026-08-16
 */
public interface RegionMapper extends BaseMapper<Region> {

    List<Region> selectRegionList(RegionQuery query);

    List<RegionCityVO> selectCityOptions(RegionCityQuery query);
}
