package com.accompany.business.region.service;

import com.accompany.business.region.domain.dto.RegionCityQuery;
import com.accompany.business.region.domain.dto.RegionDTO;
import com.accompany.business.region.domain.dto.RegionQuery;
import com.accompany.business.region.domain.dto.RegionSortDTO;
import com.accompany.business.region.domain.vo.RegionCityVO;
import com.accompany.business.region.domain.vo.RegionOptionVO;
import com.accompany.business.region.domain.vo.RegionVO;
import java.util.List;

/**
 * 地区管理服务
 *
 * @author accompany
 */
public interface RegionService {

    List<RegionVO> list(RegionQuery query);

    List<RegionVO> tree(RegionQuery query);

    List<RegionOptionVO> optionTree();

    List<RegionCityVO> cityOptions(RegionCityQuery query);

    RegionVO get(Long id);

    void insert(RegionDTO dto);

    void update(Long id, RegionDTO dto);

    void remove(Long id);

    void updateSort(RegionSortDTO dto);
}
